package y42;

/* loaded from: classes.dex */
public final class r0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final r0 f429685a = new r0();

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if ((fVar != null && fVar.f66520a == 0) && fVar.f66521b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRightBottomSearchComponentJumperViewHandler", "cgi report expose, success", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRightBottomSearchComponentJumperViewHandler", "cgi report expose, failed, errType = " + fVar.f66520a + ", errCode = " + fVar.f66521b + ", errMsg = " + fVar.f66522c, null);
        }
        return oh5.f0.f319900a;
    }
}
