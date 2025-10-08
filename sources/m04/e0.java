package m04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e0 implements com.tencent.mm.plugin.sns.ui.b3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f301705a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f301706b;

    public e0(String str, kotlin.jvm.internal.h0 h0Var) {
        this.f301705a = str;
        this.f301706b = h0Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.b3
    public final void q(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onDownloadFinish", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4$isGranted$2$downloadListener$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_FlipView", "onDownloadFinish, mediaPath: " + str + ", success: " + z16, null);
        if (!kotlin.jvm.internal.o.b(str, this.f301705a)) {
            SnsMethodCalculate.markEndTimeMs("onDownloadFinish", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4$isGranted$2$downloadListener$1");
        } else {
            ((di5.l) this.f301706b.f292782d).invoke(Boolean.valueOf(z16));
            SnsMethodCalculate.markEndTimeMs("onDownloadFinish", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4$isGranted$2$downloadListener$1");
        }
    }
}
