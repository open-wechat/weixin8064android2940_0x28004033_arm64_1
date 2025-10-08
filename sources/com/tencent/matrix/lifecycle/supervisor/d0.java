package com.tencent.matrix.lifecycle.supervisor;

import android.app.Application;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.matrix.lifecycle.IBackgroundStatefulOwner;
import com.tencent.matrix.lifecycle.IForegroundStatefulOwner;
import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;

/* loaded from: classes11.dex */
public final class d0 implements d {

    /* renamed from: b */
    public static final oh5.g f34238b;

    /* renamed from: c */
    public static volatile Application f34239c;

    /* renamed from: d */
    public static j0 f34240d;

    /* renamed from: e */
    public static final oh5.g f34241e;

    /* renamed from: f */
    public static volatile j f34242f;

    /* renamed from: g */
    public static final IForegroundStatefulOwner f34243g;

    /* renamed from: h */
    public static final IBackgroundStatefulOwner f34244h;

    /* renamed from: i */
    public static final IBackgroundStatefulOwner f34245i;

    /* renamed from: j */
    public static final IBackgroundStatefulOwner f34246j;

    /* renamed from: k */
    public static final d0 f34247k;

    /* renamed from: a */
    public final /* synthetic */ d f34248a;

    static {
        d0 d0Var = new d0();
        f34247k = d0Var;
        f34238b = oh5.h.a(c0.f34237d);
        f34241e = oh5.h.a(b0.f34236d);
        int i16 = com.tencent.matrix.lifecycle.u0.f34314a;
        com.tencent.matrix.lifecycle.t0 t0Var = com.tencent.matrix.lifecycle.t0.f34313d;
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        f34243g = new ProcessSupervisor$appUIForegroundOwner$1(d0Var, t0Var, com.tencent.matrix.lifecycle.owners.f0.f34146o, "StartedStateOwner");
        com.tencent.matrix.lifecycle.s0 s0Var = com.tencent.matrix.lifecycle.s0.f34203d;
        f34244h = new ProcessSupervisor$appExplicitBackgroundOwner$1(d0Var, s0Var, ProcessExplicitBackgroundOwner.INSTANCE, "ExplicitBackgroundOwner");
        f34245i = new ProcessSupervisor$appDeepBackgroundOwner$1(d0Var, s0Var, ProcessDeepBackgroundOwner.INSTANCE, "DeepBackgroundOwner");
        f34246j = new ProcessSupervisor$AppStagedBackgroundOwner(null, 1, null);
    }

    public d0() {
        oh5.g gVar = v.f34291a;
        this.f34248a = v.f34295e;
    }

    public String a() {
        ((u) this.f34248a).getClass();
        String str = "";
        boolean z16 = SupervisorService.f34218i;
        String str2 = SupervisorService.f34220n;
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String strB = f34247k.b();
        try {
            j jVar = f34242f;
            if (jVar != null) {
                String strA3 = jVar.a3();
                if (strA3 != null) {
                    str = strA3;
                }
            }
        } catch (Throwable th6) {
            vi.j.d(strB, th6, "", new Object[0]);
        }
        return str;
    }

    public final String b() {
        return (String) ((oh5.n) f34238b).getValue();
    }

    public final boolean c(Application app, j0 j0Var) {
        kotlin.jvm.internal.o.g(app, "app");
        f34240d = j0Var;
        if (j0Var != null) {
            if (true == j0Var.f34257a) {
                f34239c = app;
                if (d()) {
                    SupervisorService.f34223q.a(app);
                    vi.j.c(b(), "initSupervisor", new Object[0]);
                }
                boolean z16 = j0Var.f34258b;
                Intent intent = new Intent(app, (Class<?>) SupervisorService.class);
                vi.j.c(b(), "bind to Supervisor", new Object[0]);
                SupervisorPacemaker.f34217d.a(app);
                app.bindService(intent, new a0(app, intent), z16 ? 1 : 32);
                vi.j.c(b(), "inCharge", new Object[0]);
                return d();
            }
        }
        vi.j.c("Matrix.ProcessSupervisor", "init: Supervisor is disabled", new Object[0]);
        return false;
    }

    public final boolean d() {
        return ((Boolean) ((oh5.n) f34241e).getValue()).booleanValue();
    }
}
