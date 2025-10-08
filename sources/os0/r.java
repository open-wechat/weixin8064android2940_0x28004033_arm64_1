package os0;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f322019d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v vVar) {
        super(1);
        this.f322019d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f322019d.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MJSegmentClipBehaviorHolder", "jumpSecondCutAppWithSegmentInfo: " + zBooleanValue, null);
        if (zBooleanValue) {
            ms0.h hVar = ms0.j.f306504l;
            if (hVar != null) {
                hVar.f306488b = true;
            }
            if ((hVar != null ? hVar.f306489c : null) == null && hVar != null) {
                hVar.f306489c = -1;
            }
        }
        return oh5.f0.f319900a;
    }
}
