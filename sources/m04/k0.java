package m04;

import com.tencent.mm.plugin.sns.ui.FlipView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class k0 implements com.tencent.mm.plugin.sns.ui.c3 {

    /* renamed from: a, reason: collision with root package name */
    public final FlipView f301754a;

    /* renamed from: b, reason: collision with root package name */
    public final ra1.z0 f301755b;

    public k0(FlipView flipView, ra1.z0 enhanceController) {
        kotlin.jvm.internal.o.g(flipView, "flipView");
        kotlin.jvm.internal.o.g(enhanceController, "enhanceController");
        this.f301754a = flipView;
        this.f301755b = enhanceController;
        flipView.e(this);
    }

    @Override // com.tencent.mm.plugin.sns.ui.c3
    public void a(String str) {
        SnsMethodCalculate.markStartTimeMs("onMediaChange", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewRevokeOpenMaterialsEnableLogic");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_FlipView", "onMediaChange, do revoke", null);
        this.f301755b.n(ra1.y0.HIDE);
        this.f301754a.v(this);
        SnsMethodCalculate.markEndTimeMs("onMediaChange", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewRevokeOpenMaterialsEnableLogic");
    }
}
