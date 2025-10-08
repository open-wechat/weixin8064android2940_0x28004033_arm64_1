package m04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f301839a;

    /* renamed from: b, reason: collision with root package name */
    public final String f301840b;

    /* renamed from: c, reason: collision with root package name */
    public final int f301841c;

    public t0(int i16, String name, int i17) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f301839a = i16;
        this.f301840b = name;
        this.f301841c = i17;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
            return true;
        }
        if (!(obj instanceof t0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
            return false;
        }
        t0 t0Var = (t0) obj;
        if (this.f301839a != t0Var.f301839a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f301840b, t0Var.f301840b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
            return false;
        }
        int i16 = this.f301841c;
        int i17 = t0Var.f301841c;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
        int iHashCode = (((Integer.hashCode(this.f301839a) * 31) + this.f301840b.hashCode()) * 31) + Integer.hashCode(this.f301841c);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
        String str = "LabelInfo(id=" + this.f301839a + ", name=" + this.f301840b + ", count=" + this.f301841c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
        return str;
    }
}
