package pr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a0 {
    public a0(kotlin.jvm.internal.i iVar) {
    }

    public final int a(float f16, float f17, int i16, int i17, boolean z16, ct3.b materialSizeData) {
        SnsMethodCalculate.markStartTimeMs("calculateMaterialDataSize", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$Companion");
        kotlin.jvm.internal.o.g(materialSizeData, "materialSizeData");
        if (f16 / f17 >= i16 / i17) {
            SnsMethodCalculate.markStartTimeMs("setMaterialWidth", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            materialSizeData.f205898a = i16;
            SnsMethodCalculate.markEndTimeMs("setMaterialWidth", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            SnsMethodCalculate.markStartTimeMs("setMaterialHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            materialSizeData.f205899b = (int) Math.ceil((materialSizeData.d() * f17) / f16);
            SnsMethodCalculate.markEndTimeMs("setMaterialHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            if (!z16) {
                i17 = materialSizeData.a();
            }
            SnsMethodCalculate.markStartTimeMs("setMaterialLeft", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            materialSizeData.f205900c = 0;
            SnsMethodCalculate.markEndTimeMs("setMaterialLeft", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            int iA = (i17 - materialSizeData.a()) / 2;
            SnsMethodCalculate.markStartTimeMs("setMaterialTop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            materialSizeData.f205901d = iA;
            SnsMethodCalculate.markEndTimeMs("setMaterialTop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        } else {
            SnsMethodCalculate.markStartTimeMs("setMaterialHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            materialSizeData.f205899b = i17;
            SnsMethodCalculate.markEndTimeMs("setMaterialHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            SnsMethodCalculate.markStartTimeMs("setMaterialWidth", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            materialSizeData.f205898a = (int) Math.ceil((materialSizeData.a() * f16) / f17);
            SnsMethodCalculate.markEndTimeMs("setMaterialWidth", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            int iD = (i16 - materialSizeData.d()) / 2;
            SnsMethodCalculate.markStartTimeMs("setMaterialLeft", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            materialSizeData.f205900c = iD;
            SnsMethodCalculate.markEndTimeMs("setMaterialLeft", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            SnsMethodCalculate.markStartTimeMs("setMaterialTop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            materialSizeData.f205901d = 0;
            SnsMethodCalculate.markEndTimeMs("setMaterialTop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        }
        SnsMethodCalculate.markEndTimeMs("calculateMaterialDataSize", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$Companion");
        return i17;
    }
}
