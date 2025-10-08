package dz0;

/* loaded from: classes9.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w6 f217526d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(w6 w6Var) {
        super(0);
        this.f217526d = w6Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "Received a bypass notify which contained BYP_MSG_FINDER_KEY before finder init done.", null);
        ((j12.i) ((oh5.n) this.f217526d.Q).getValue()).b("Received_BYP_MSG_FINDER_KEY.");
        ah0.z.a(np2.b.f313277b, "Received_BYP_MSG_FINDER_KEY", false, null, null, false, false, x3.f217506d, 60, null);
        return oh5.f0.f319900a;
    }
}
