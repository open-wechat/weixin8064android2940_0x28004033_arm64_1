package m04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f0 implements com.tencent.mm.plugin.sns.ui.c3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f301710a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f301711b;

    public f0(String str, kotlin.jvm.internal.h0 h0Var) {
        this.f301710a = str;
        this.f301711b = h0Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.c3
    public final void a(String str) {
        SnsMethodCalculate.markStartTimeMs("onMediaChange", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4$isGranted$2$mediaChangeListener$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_FlipView", "onMediaChange, mediaPath: " + str, null);
        if (!kotlin.jvm.internal.o.b(str, this.f301710a)) {
            ((di5.l) this.f301711b.f292782d).invoke(Boolean.FALSE);
        }
        SnsMethodCalculate.markEndTimeMs("onMediaChange", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4$isGranted$2$mediaChangeListener$1");
    }
}
