package f12;

/* loaded from: classes12.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f225523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f225524e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(s1 s1Var, String str) {
        super(0);
        this.f225523d = s1Var;
        this.f225524e = str;
    }

    @Override // di5.a
    public Object invoke() {
        s1 s1Var = this.f225523d;
        long j16 = s1Var.f225589r;
        String str = this.f225524e;
        String strAa = s1.aa(s1Var, str, "getSimpleDns");
        if ((strAa.length() > 0) && j16 == s1Var.f225589r) {
            s1Var.f225581g.put(str, strAa);
            ah0.v.G(s1Var.f225582h, new i1(str));
        }
        return oh5.f0.f319900a;
    }
}
