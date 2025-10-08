package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;

/* loaded from: classes7.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356160e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f356161f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(com.tencent.mm.ui.widget.dialog.r3 r3Var, CreatePackageUI createPackageUI, ih1.d dVar) {
        super(2);
        this.f356159d = r3Var;
        this.f356160e = createPackageUI;
        this.f356161f = dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        ((rd5.t0) rd5.t0.f344539d).B(new z0(this.f356159d, this.f356160e, this.f356161f, iIntValue, jLongValue));
        if (iIntValue == 0) {
            com.tencent.wechat.aff.affroam.g gVarK = com.tencent.mm.plugin.backup.roambackup.q0.f87256a.k(jLongValue);
            if (gVarK == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CreatePackageUI", "Fail to get pkg by id=" + jLongValue, null);
            } else {
                jh1.i1.f279987a.g(gVarK);
            }
        }
        return oh5.f0.f319900a;
    }
}
