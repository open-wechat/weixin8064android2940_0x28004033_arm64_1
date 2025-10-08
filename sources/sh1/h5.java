package sh1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;

/* loaded from: classes7.dex */
public final class h5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f356254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356255e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(com.tencent.wechat.aff.affroam.g gVar, SelectPackageUI selectPackageUI) {
        super(1);
        this.f356254d = gVar;
        this.f356255e = selectPackageUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        com.tencent.wechat.aff.affroam.g gVar = this.f356254d;
        if (iIntValue != gVar.f202446m) {
            long j16 = gVar.f202440d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "Try to change option from " + gVar.f202446m + " to " + iIntValue, null);
            SelectPackageUI selectPackageUI = this.f356255e;
            String string = selectPackageUI.getString(R.string.mvy);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            g5 g5Var = new g5(com.tencent.mm.ui.widget.dialog.r3.g(selectPackageUI, string, false, 3, null), this.f356255e, iIntValue, j16);
            com.tencent.wechat.aff.affroam.g gVar2 = new com.tencent.wechat.aff.affroam.g();
            gVar2.parseFrom(gVar.getData());
            gVar2.f202446m = iIntValue;
            com.tencent.mm.plugin.backup.roambackup.q0.f87256a.s(gVar2, g5Var);
        }
        return oh5.f0.f319900a;
    }
}
