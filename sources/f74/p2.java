package f74;

import android.app.Activity;

/* loaded from: classes9.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f226896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f226897e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v2 f226898f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f226899g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(long j16, long j17, v2 v2Var, di5.l lVar) {
        super(0);
        this.f226896d = j16;
        this.f226897e = j17;
        this.f226898f = v2Var;
        this.f226899g = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        vj.h8 h8Var = (vj.h8) bv4.n0.c(vj.h8.class);
        double d16 = this.f226896d;
        double d17 = this.f226897e;
        ra0.n nVar = (ra0.n) h8Var;
        nVar.f343700f = d16;
        nVar.f343701g = d17;
        ra0.n nVar2 = (ra0.n) ((vj.h8) bv4.n0.c(vj.h8.class));
        nVar2.f343702h = null;
        nVar2.f343703i = null;
        nVar2.f343704m = null;
        vj.h8 h8Var2 = (vj.h8) bv4.n0.c(vj.h8.class);
        v2 v2Var = this.f226898f;
        n2 n2Var = new n2(v2Var);
        ra0.n nVar3 = (ra0.n) h8Var2;
        nVar3.getClass();
        nVar3.f343704m = n2Var;
        vj.h8 h8Var3 = (vj.h8) bv4.n0.c(vj.h8.class);
        o2 o2Var = new o2(this.f226899g);
        ra0.n nVar4 = (ra0.n) h8Var3;
        nVar4.getClass();
        nVar4.f343702h = o2Var;
        vj.h8 h8Var4 = (vj.h8) bv4.n0.c(vj.h8.class);
        Activity activity = v2Var.f227049e;
        kotlin.jvm.internal.o.d(activity);
        ((ra0.n) h8Var4).aa(activity);
        return oh5.f0.f319900a;
    }
}
