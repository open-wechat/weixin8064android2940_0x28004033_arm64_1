package com.tencent.mm.ui;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.repairer.config.global.RepairerConfigLayoutPreload;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes9.dex */
public final class kd {

    /* renamed from: c */
    public static final dd f195872c = new dd(null);

    /* renamed from: d */
    public static final ConcurrentHashMap f195873d = new ConcurrentHashMap(16);

    /* renamed from: e */
    public static Field f195874e;

    /* renamed from: f */
    public static final Executor f195875f;

    /* renamed from: a */
    public final ConcurrentHashMap f195876a = new ConcurrentHashMap(16);

    /* renamed from: b */
    public final Handler f195877b = new Handler(Looper.getMainLooper());

    static {
        boolean z16;
        Executor executorNewSingleThreadExecutor;
        try {
            Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
            f195874e = declaredField;
            z16 = true;
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            Field field = f195874e;
            if (field != null) {
                field.get(null);
            }
        } catch (Throwable th6) {
            z16 = false;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMLayoutPrefetcher", th6, "[-] Fail to init Looper injection, ignore preload requests.", new Object[0]);
            f195874e = null;
        }
        if (!z16) {
            f195875f = null;
            return;
        }
        ((pn.a) ((pn.k) bv4.n0.c(pn.k.class))).getClass();
        pn.o oVar = pn.o.f328977a;
        if (((Boolean) pn.o.f328978b.getValue()).booleanValue()) {
            executorNewSingleThreadExecutor = new pn.n("MicroMsg.MMLayoutPrefetcher");
        } else {
            executorNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new cd());
            kotlin.jvm.internal.o.f(executorNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        }
        f195875f = executorNewSingleThreadExecutor;
    }

    public kd(kotlin.jvm.internal.i iVar) {
        if (qy1.d.g().c(new RepairerConfigLayoutPreload()) == 1 && oj.F()) {
            if (com.tencent.mm.sdk.platformtools.a3.f181960a.getResources() == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMLayoutPrefetcher", "[!] Fail to update configuration for night mode, which may cause white block in preloaded layouts.", null);
                return;
            }
            Configuration configuration = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getConfiguration();
            js4.j.b(configuration, oj.C());
            Resources resources = com.tencent.mm.sdk.platformtools.a3.f181964e;
            if (resources instanceof js4.i) {
                ((js4.i) resources).i(configuration);
            }
        }
    }

    public final View a(LayoutInflater inflater, int i16, ViewGroup viewGroup, boolean z16) {
        ed status;
        kotlin.jvm.internal.o.g(inflater, "inflater");
        fd fdVar = (fd) this.f195876a.remove(Integer.valueOf(i16));
        if (fdVar == null) {
            return b(inflater, i16, viewGroup, z16);
        }
        synchronized (fdVar.f195480a) {
            status = fdVar.f195481b;
            kotlin.jvm.internal.o.g(status, "status");
            fdVar.f195481b = status == ed.f195433d ? ed.f195435f : status;
            fdVar.f195480a.notifyAll();
        }
        if (status == ed.f195433d) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMLayoutPrefetcher", "[+] resource 0x%x is still in queue, inflate it directly.", Integer.valueOf(i16));
            return b(inflater, i16, viewGroup, z16);
        }
        if (status == ed.f195434e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMLayoutPrefetcher", "[+] resource 0x%x is still preloading, wait until finished.", Integer.valueOf(i16));
            ed edVar = ed.f195435f;
            synchronized (fdVar.f195480a) {
                while (fdVar.f195481b != edVar) {
                    fdVar.f195480a.wait();
                }
            }
        } else if (status != ed.f195435f) {
            throw new IllegalStateException("Should not be here.");
        }
        View view = fdVar.f195482c;
        if (view == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMLayoutPrefetcher", "[+] resource 0x%x preloads failed, inflate it directly.", Integer.valueOf(i16));
            return b(inflater, i16, viewGroup, z16);
        }
        if (viewGroup == null || !z16) {
            return view;
        }
        viewGroup.addView(view);
        return view;
    }

    public final View b(LayoutInflater layoutInflater, int i16, ViewGroup viewGroup, boolean z16) throws InterruptedException {
        hd hdVar = new hd(layoutInflater, i16, viewGroup, z16);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        if (Process.myPid() == Process.myTid()) {
            h0Var.f292782d = hdVar.invoke();
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f195877b.post(new gd(h0Var, hdVar, countDownLatch));
            countDownLatch.await();
        }
        return (View) h0Var.f292782d;
    }
}
