package pv;

/* loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f330894d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l0 l0Var) {
        super(0);
        this.f330894d = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
            ru0.p.d().k(this.f330894d);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FlutterBizGetPOIHelper", "stop locationGeo failed: " + e16.getMessage(), null);
        }
        return oh5.f0.f319900a;
    }
}
