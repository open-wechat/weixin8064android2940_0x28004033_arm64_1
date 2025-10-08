package com.tencent.mm.plugin.webview.ui.tools.floatball;

import android.content.Intent;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import rd5.t0;
import wq4.gx6;

/* loaded from: classes6.dex */
public final class h0 {

    /* renamed from: a */
    public static final h0 f174146a = new h0();

    /* renamed from: b */
    public static final oh5.g f174147b = oh5.h.a(g0.f174144d);

    /* renamed from: c */
    public static final ConcurrentHashMap f174148c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final ConcurrentHashMap f174149d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final AtomicReference f174150e = new AtomicReference(null);

    /* renamed from: f */
    public static final zh1.c0 f174151f = new e0();

    public static final void a(h0 h0Var, Intent intent) {
        h0Var.getClass();
        try {
            String stringExtra = intent.getStringExtra("float_ball_key");
            if (x8.K0(stringExtra)) {
                return;
            }
            kotlin.jvm.internal.o.d(stringExtra);
            c3 c3VarC = h0Var.c(stringExtra);
            if (c3VarC != null) {
                m2.j("MicroMsg.WebViewFloatBallManager", "onBallRemove " + intent.getStringExtra("rawUrl"), null);
                ((t0) t0.f344539d).B(new f0(stringExtra, c3VarC));
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewFloatBallManager", "onRemove is null, " + e16.getMessage(), null);
        }
    }

    public static final boolean d() {
        return ((Boolean) ((oh5.n) f174147b).getValue()).booleanValue();
    }

    public final void b(y yVar) {
        if (yVar != null && Math.abs(System.currentTimeMillis() - yVar.f174187d) >= 1800000) {
            ((t0) t0.f344539d).h(new b0(yVar), "WebViewFloatBallThread");
        }
    }

    public final c3 c(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        SoftReference softReference = (SoftReference) f174148c.get(id6);
        if (softReference != null) {
            return (c3) softReference.get();
        }
        return null;
    }

    public void e(MultiTaskInfo multiTaskInfo) {
        if (multiTaskInfo == null) {
            return;
        }
        gx6 gx6Var = new gx6();
        try {
            gx6Var.parseFrom(multiTaskInfo.field_data);
            String string = gx6Var.getString(1);
            if (string == null) {
                return;
            }
            String string2 = gx6Var.getString(27);
            String str = multiTaskInfo.field_id;
            if (str == null) {
                return;
            }
            b(new y(string, string2, str, multiTaskInfo.field_updateTime));
        } catch (Throwable th6) {
            m2.e("MicroMsg.WebViewFloatBallManager", "WebMultiTaskData parse fail", th6);
        }
    }

    public void f(MultiTaskInfo multiTaskInfo) {
        if (multiTaskInfo == null) {
            return;
        }
        gx6 gx6Var = new gx6();
        try {
            gx6Var.parseFrom(multiTaskInfo.field_data);
            String string = gx6Var.getString(1);
            if (string == null) {
                return;
            }
            String string2 = gx6Var.getString(27);
            String str = multiTaskInfo.field_id;
            if (str == null) {
                return;
            }
            y yVar = new y(string, string2, str, multiTaskInfo.field_updateTime);
            ((t0) t0.f344539d).h(new d0(yVar), "WebViewFloatBallThread");
        } catch (Throwable th6) {
            m2.e("MicroMsg.WebViewFloatBallManager", "WebMultiTaskData parse fail", th6);
        }
    }

    public final void g(String id6, c3 controller) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(controller, "controller");
        f174148c.put(id6, new SoftReference(controller));
    }
}
