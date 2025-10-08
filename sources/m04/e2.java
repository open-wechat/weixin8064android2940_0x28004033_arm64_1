package m04;

import com.tencent.mm.plugin.sns.ui.SnsGalleryUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e2 implements com.tencent.mm.plugin.sns.ui.c3 {

    /* renamed from: a, reason: collision with root package name */
    public final SnsGalleryUI f301708a;

    /* renamed from: b, reason: collision with root package name */
    public final ra1.z0 f301709b;

    public e2(SnsGalleryUI snsGalleryUI, ra1.z0 enhanceController) {
        kotlin.jvm.internal.o.g(snsGalleryUI, "snsGalleryUI");
        kotlin.jvm.internal.o.g(enhanceController, "enhanceController");
        this.f301708a = snsGalleryUI;
        this.f301709b = enhanceController;
        snsGalleryUI.g7(this);
    }

    @Override // com.tencent.mm.plugin.sns.ui.c3
    public void a(String str) {
        SnsMethodCalculate.markStartTimeMs("onMediaChange", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIRevokeOpenMaterialsEnableLogic");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_SnsGalleryUI", "onMediaChange, do revoke", null);
        this.f301709b.n(ra1.y0.HIDE);
        this.f301708a.i7(this);
        SnsMethodCalculate.markEndTimeMs("onMediaChange", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIRevokeOpenMaterialsEnableLogic");
    }
}
