package te2;

/* loaded from: classes6.dex */
public final class p1 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f364034a;

    public p1(o2 o2Var) {
        this.f364034a = o2Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        f fVar = this.f364034a.f363997f;
        if (fVar != null) {
            e eVar = ((x0) fVar).f364124y;
            eVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateConfig", "setEnableRepeatLottery enableRepeatLottery:" + z16, null);
            eVar.f363916q = z16;
        }
    }
}
