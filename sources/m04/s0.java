package m04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public int f301832a;

    /* renamed from: b, reason: collision with root package name */
    public final String f301833b;

    /* renamed from: c, reason: collision with root package name */
    public final t0 f301834c;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.storage.d3 f301835d;

    public s0(int i16, String str, t0 t0Var, com.tencent.mm.storage.d3 d3Var, int i17, kotlin.jvm.internal.i iVar) {
        str = (i17 & 2) != 0 ? null : str;
        t0Var = (i17 & 4) != 0 ? null : t0Var;
        d3Var = (i17 & 8) != 0 ? null : d3Var;
        this.f301832a = i16;
        this.f301833b = str;
        this.f301834c = t0Var;
        this.f301835d = d3Var;
    }

    public final t0 a() {
        SnsMethodCalculate.markStartTimeMs("getLabel", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
        SnsMethodCalculate.markEndTimeMs("getLabel", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
        return this.f301834c;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
            return true;
        }
        if (!(obj instanceof s0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
            return false;
        }
        s0 s0Var = (s0) obj;
        if (this.f301832a != s0Var.f301832a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f301833b, s0Var.f301833b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f301834c, s0Var.f301834c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f301835d, s0Var.f301835d);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
        int iHashCode = Integer.hashCode(this.f301832a) * 31;
        String str = this.f301833b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        t0 t0Var = this.f301834c;
        int iHashCode3 = (iHashCode2 + (t0Var == null ? 0 : t0Var.hashCode())) * 31;
        com.tencent.mm.storage.d3 d3Var = this.f301835d;
        int iHashCode4 = iHashCode3 + (d3Var != null ? d3Var.hashCode() : 0);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
        return iHashCode4;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
        String str = "ItemInfo(type=" + this.f301832a + ", title=" + this.f301833b + ", label=" + this.f301834c + ", contact=" + this.f301835d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
        return str;
    }
}
