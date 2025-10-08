package i72;

/* loaded from: classes.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f267694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(di5.l lVar) {
        super(1);
        this.f267694d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "anchorReplayCrossRoomBattleAgain modifyBattleInfo rsp: " + zBooleanValue, null);
        di5.l lVar = this.f267694d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        return oh5.f0.f319900a;
    }
}
