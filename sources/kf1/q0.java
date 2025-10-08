package kf1;

import android.app.Activity;
import vj.h8;

/* loaded from: classes9.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ long f289066d;

    /* renamed from: e */
    public final /* synthetic */ long f289067e;

    /* renamed from: f */
    public final /* synthetic */ u0 f289068f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f289069g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(long j16, long j17, u0 u0Var, di5.l lVar) {
        super(0);
        this.f289066d = j16;
        this.f289067e = j17;
        this.f289068f = u0Var;
        this.f289069g = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        h8 h8Var = (h8) bv4.n0.c(h8.class);
        double d16 = this.f289066d;
        double d17 = this.f289067e;
        ra0.n nVar = (ra0.n) h8Var;
        nVar.f343700f = d16;
        nVar.f343701g = d17;
        ra0.n nVar2 = (ra0.n) ((h8) bv4.n0.c(h8.class));
        nVar2.f343702h = null;
        nVar2.f343703i = null;
        nVar2.f343704m = null;
        h8 h8Var2 = (h8) bv4.n0.c(h8.class);
        u0 u0Var = this.f289068f;
        o0 o0Var = new o0(u0Var);
        ra0.n nVar3 = (ra0.n) h8Var2;
        nVar3.getClass();
        nVar3.f343704m = o0Var;
        h8 h8Var3 = (h8) bv4.n0.c(h8.class);
        p0 p0Var = new p0(this.f289069g);
        ra0.n nVar4 = (ra0.n) h8Var3;
        nVar4.getClass();
        nVar4.f343702h = p0Var;
        h8 h8Var4 = (h8) bv4.n0.c(h8.class);
        Activity activity = u0Var.f289082e;
        kotlin.jvm.internal.o.d(activity);
        ((ra0.n) h8Var4).aa(activity);
        return oh5.f0.f319900a;
    }
}
