package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import android.content.Context;
import dz0.k6;
import dz0.w6;
import wq4.vi2;

/* loaded from: classes6.dex */
public class b3 implements j11.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f135005a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c3 f135006b;

    public b3(c3 c3Var, boolean z16) {
        this.f135006b = c3Var;
        this.f135005a = z16;
    }

    @Override // j11.z0
    public void a() {
    }

    @Override // j11.z0
    public void b() {
    }

    @Override // j11.z0
    public void c(String str) {
        vi2 vi2Var = (vi2) c3.f135014h.get(str);
        if (vi2Var != null) {
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            w6 w6Var = (w6) f5Var;
            w6Var.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new k6(w6Var, context, vi2Var, "", null), 3, null);
        }
    }

    @Override // j11.z0
    public void d() {
        if (this.f135005a) {
            Context contextC = this.f135006b.c();
            if (contextC instanceof Activity) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                a3 a3Var = new a3(this, contextC);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(a3Var, 100L, false);
            }
        }
    }

    @Override // j11.z0
    public void e(boolean z16) {
    }
}
