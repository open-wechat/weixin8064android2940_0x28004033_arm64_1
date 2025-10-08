package oe2;

/* loaded from: classes4.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g4 f318897d;

    /* renamed from: e */
    public final /* synthetic */ String f318898e;

    /* renamed from: f */
    public final /* synthetic */ long f318899f;

    /* renamed from: g */
    public final /* synthetic */ long f318900g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(g4 g4Var, String str, long j16, long j17) {
        super(0);
        this.f318897d = g4Var;
        this.f318898e = str;
        this.f318899f = j16;
        this.f318900g = j17;
    }

    @Override // di5.a
    public Object invoke() {
        aw0.f0 f0Var = this.f318897d.f318950e;
        if (f0Var != null) {
            f0Var.onDataAvailable(this.f318898e, this.f318899f, this.f318900g);
        }
        return oh5.f0.f319900a;
    }
}
