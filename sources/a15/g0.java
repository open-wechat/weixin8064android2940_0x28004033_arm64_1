package a15;

import android.app.Activity;

/* loaded from: classes6.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p35.h f617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f618e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p35.j f619f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a1 f620g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(p35.h hVar, Activity activity, p35.j jVar, a1 a1Var) {
        super(1);
        this.f617d = hVar;
        this.f618e = activity;
        this.f619f = jVar;
        this.f620g = a1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        String str2 = this.f617d.f324116k2;
        if (str2 != null) {
            ey4.a aVar = new ey4.a();
            aVar.s(str2);
            aVar.t(this.f619f.a());
            f0 f0Var = new f0(str, this.f618e, str2, aVar, this.f617d, this.f620g);
            ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
            ds2.t tVar = new ds2.t();
            tVar.f215825a = f0Var;
            tVar.f215829e.f215830a = 0;
            ((b45.b0) a0Var).aa(this.f618e, aVar, str, tVar);
        }
        return oh5.f0.f319900a;
    }
}
