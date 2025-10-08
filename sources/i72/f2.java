package i72;

/* loaded from: classes.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f267733d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(di5.l lVar) {
        super(1);
        this.f267733d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", "anchorReplayVisitorBattleAgain modifyBattleInfo rsp: " + zBooleanValue, null);
        di5.l lVar = this.f267733d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        return oh5.f0.f319900a;
    }
}
