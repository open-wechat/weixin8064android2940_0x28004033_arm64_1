package m04;

import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q implements d {

    /* renamed from: a */
    public final /* synthetic */ String f301815a;

    public q(String str) {
        this.f301815a = str;
    }

    public boolean c(m4 openMaterialService, h params) {
        SnsMethodCalculate.markStartTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$conditionAfterLongTimesWork$1");
        kotlin.jvm.internal.o.g(openMaterialService, "openMaterialService");
        kotlin.jvm.internal.o.g(params, "params");
        com.tencent.mm.ui.widget.dialog.i1 i1VarProvide = params.a().provide();
        String str = this.f301815a;
        if (i1VarProvide == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "tryEnable, bottomSheet is null", null);
            SnsMethodCalculate.markEndTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$conditionAfterLongTimesWork$1");
            return false;
        }
        String str2 = params.b().a().f81229f;
        SnsMethodCalculate.markStartTimeMs("getCurMaterialPathProvider", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$Params");
        SnsMethodCalculate.markEndTimeMs("getCurMaterialPathProvider", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$Params");
        if (kotlin.jvm.internal.o.b(str2, params.f301727e.provide())) {
            SnsMethodCalculate.markEndTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$conditionAfterLongTimesWork$1");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "tryEnable, materialPath changed", null);
        SnsMethodCalculate.markEndTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$conditionAfterLongTimesWork$1");
        return false;
    }

    @Override // m04.e
    public String getName() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$conditionAfterLongTimesWork$1");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$conditionAfterLongTimesWork$1");
        return "OpenMaterials$Check";
    }
}
