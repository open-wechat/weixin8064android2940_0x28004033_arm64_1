package m04;

import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a */
    public final MaterialModel f301715a;

    /* renamed from: b */
    public final ta1.g f301716b;

    public g(MaterialModel model, ta1.g scene) {
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f301715a = model;
        this.f301716b = scene;
    }

    public final MaterialModel a() {
        SnsMethodCalculate.markStartTimeMs("getModel", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
        SnsMethodCalculate.markEndTimeMs("getModel", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
        return this.f301715a;
    }

    public final ta1.g b() {
        SnsMethodCalculate.markStartTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
        SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
        return this.f301716b;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
            return true;
        }
        if (!(obj instanceof g)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
            return false;
        }
        g gVar = (g) obj;
        if (!kotlin.jvm.internal.o.b(this.f301715a, gVar.f301715a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
            return false;
        }
        ta1.g gVar2 = this.f301716b;
        ta1.g gVar3 = gVar.f301716b;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
        return gVar2 == gVar3;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
        int iHashCode = (this.f301715a.hashCode() * 31) + this.f301716b.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
        String str = "MaterialInfo(model=" + this.f301715a + ", scene=" + this.f301716b + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$MaterialInfo");
        return str;
    }
}
