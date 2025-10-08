package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.Iterator;
import java.util.Queue;

/* loaded from: classes8.dex */
public class b7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final ICommLibReader f71075d;

    public b7(ICommLibReader iCommLibReader) {
        this.f71075d = iCommLibReader;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        boolean z16;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            ((rd5.t0) rd5.t0.f344539d).b(this, "MicroMsg.AppBrand.WxaCommLibPreloadNotify");
            return;
        }
        ICommLibReader iCommLibReader = this.f71075d;
        ICommLibReader iCommLibReader2 = p7.f71324a;
        synchronized (p7.class) {
            if (p7.f71324a == null || iCommLibReader.compareTo(p7.f71324a) != 0) {
                p7.f71324a = iCommLibReader;
                z16 = true;
            } else {
                z16 = false;
            }
        }
        int iC = com.tencent.mm.plugin.appbrand.l.c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaCommLibPreloadNotify", "IPC_resetAppBrandCommLibReader#invoke() waitForPreloaded entered, process[%s], pkgInfo[%s], globalReaderUpdated[%b], runningRuntimeCount[%d]", com.tencent.mm.app.z.f51272c, this.f71075d, Boolean.valueOf(z16), Integer.valueOf(iC));
        if (!z16 || iC > 0) {
            return;
        }
        com.tencent.mm.plugin.appbrand.service.r5 r5Var = com.tencent.mm.plugin.appbrand.service.r5.P;
        com.tencent.mm.plugin.appbrand.task.z zVar = com.tencent.mm.plugin.appbrand.task.q.f83951a;
        synchronized (com.tencent.mm.plugin.appbrand.task.q.class) {
            for (com.tencent.mm.plugin.appbrand.task.v0 v0Var : com.tencent.mm.plugin.appbrand.task.q.e()) {
                if (com.tencent.mm.plugin.appbrand.task.q.m(v0Var)) {
                    Queue queue = (Queue) com.tencent.mm.plugin.appbrand.task.q.f83954d.get(v0Var);
                    if (queue != null) {
                        Iterator it = queue.iterator();
                        while (it.hasNext()) {
                            ((com.tencent.mm.plugin.appbrand.t8) it.next()).F();
                        }
                    }
                    Queue queue2 = (Queue) com.tencent.mm.plugin.appbrand.task.q.f83953c.get(v0Var);
                    if (queue2 != null) {
                        Iterator it5 = queue2.iterator();
                        while (it5.hasNext()) {
                            ((com.tencent.mm.plugin.appbrand.page.h7) it5.next()).F();
                        }
                    }
                    com.tencent.mm.plugin.appbrand.task.q.j(v0Var, null, true, null, r5Var, 2);
                }
            }
        }
    }
}
