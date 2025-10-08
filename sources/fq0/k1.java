package fq0;

/* loaded from: classes12.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f232750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f232751e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(s1 s1Var, d1 d1Var) {
        super(0);
        this.f232750d = s1Var;
        this.f232751e = d1Var;
    }

    @Override // di5.a
    public Object invoke() {
        if (((zp0.v0) ((oh5.n) this.f232750d.G).getValue()).R3() && this.f232751e.getSelectedTabPage() == zo0.e.f446465e) {
            s1 s1Var = this.f232750d;
            d05.e.launchUI$default(s1Var, null, null, new j1(s1Var, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
