package m04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f301666a;

    /* renamed from: b, reason: collision with root package name */
    public final List f301667b;

    public a(boolean z16, List allNotReadyConditions) {
        kotlin.jvm.internal.o.g(allNotReadyConditions, "allNotReadyConditions");
        this.f301666a = z16;
        this.f301667b = allNotReadyConditions;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$CheckConditionsResult");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$CheckConditionsResult");
            return true;
        }
        if (!(obj instanceof a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$CheckConditionsResult");
            return false;
        }
        a aVar = (a) obj;
        if (this.f301666a != aVar.f301666a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$CheckConditionsResult");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f301667b, aVar.f301667b);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$CheckConditionsResult");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$CheckConditionsResult");
        int iHashCode = (Boolean.hashCode(this.f301666a) * 31) + this.f301667b.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$CheckConditionsResult");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$CheckConditionsResult");
        String str = "CheckConditionsResult(allConditionsGranted=" + this.f301666a + ", allNotReadyConditions=" + this.f301667b + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$CheckConditionsResult");
        return str;
    }
}
