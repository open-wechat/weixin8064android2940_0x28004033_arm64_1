package sh1;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356368d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f356369e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(com.tencent.mm.ui.widget.dialog.r3 r3Var, di5.l lVar) {
        super(2);
        this.f356368d = r3Var;
        this.f356369e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupRangeManagerUI", "error code of update range info is " + iIntValue, null);
        ah0.v.V(new q(this.f356368d, this.f356369e, iIntValue));
        return oh5.f0.f319900a;
    }
}
