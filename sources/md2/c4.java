package md2;

/* loaded from: classes3.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c4 f303986d = new c4();

    public c4() {
        super(0);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    @Override // di5.a
    public Object invoke() {
        int i16;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SUPPORT_HEVC_ENC_INT_SYNC;
        Object objM = r2VarD.m(y2Var, -1);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objM).intValue();
        j4 j4Var = j4.f304079a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", "deviceSupportHevcEncForLive supportHevc:" + iIntValue, null);
        if (iIntValue == -1) {
            ?? Aa = ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).aa(5);
            rg0.j1.u().d().x(y2Var, Integer.valueOf((int) Aa));
            i16 = Aa;
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(b4.f303968d);
            i16 = iIntValue;
        }
        return Boolean.valueOf(i16 == 1);
    }
}
