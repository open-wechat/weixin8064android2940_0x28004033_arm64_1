package m04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class u1 implements com.tencent.mm.plugin.sns.ui.c3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f301851a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f301852b;

    public u1(String str, kotlin.jvm.internal.h0 h0Var) {
        this.f301851a = str;
        this.f301852b = h0Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.c3
    public final void a(String str) {
        SnsMethodCalculate.markStartTimeMs("onMediaChange", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3$isGranted$2$mediaChangeListener$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_SnsGalleryUI", "onMediaChange, mediaPath: " + str, null);
        if (!kotlin.jvm.internal.o.b(str, this.f301851a)) {
            ((di5.l) this.f301852b.f292782d).invoke(Boolean.FALSE);
        }
        SnsMethodCalculate.markEndTimeMs("onMediaChange", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3$isGranted$2$mediaChangeListener$1");
    }
}
