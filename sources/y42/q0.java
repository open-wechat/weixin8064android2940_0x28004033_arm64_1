package y42;

/* loaded from: classes.dex */
public final class q0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final q0 f429674a = new q0();

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if ((fVar != null && fVar.f66520a == 0) && fVar.f66521b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRightBottomSearchComponentJumperViewHandler", "cgi report click, success", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRightBottomSearchComponentJumperViewHandler", "cgi report click, failed, errType = " + fVar.f66520a + ", errCode = " + fVar.f66521b + ", errMsg = " + fVar.f66522c, null);
        }
        return oh5.f0.f319900a;
    }
}
