package p04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes7.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f323580a;

    /* renamed from: b, reason: collision with root package name */
    public final int f323581b;

    /* renamed from: c, reason: collision with root package name */
    public final int f323582c;

    /* renamed from: d, reason: collision with root package name */
    public final int f323583d;

    public q(int i16, int i17, int i18, int i19) {
        this.f323580a = i16;
        this.f323581b = i17;
        this.f323582c = i18;
        this.f323583d = i19;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
            return true;
        }
        if (!(obj instanceof q)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
            return false;
        }
        q qVar = (q) obj;
        if (this.f323580a != qVar.f323580a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
            return false;
        }
        if (this.f323581b != qVar.f323581b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
            return false;
        }
        if (this.f323582c != qVar.f323582c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
            return false;
        }
        int i16 = this.f323583d;
        int i17 = qVar.f323583d;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
        int iHashCode = (((((Integer.hashCode(this.f323580a) * 31) + Integer.hashCode(this.f323581b)) * 31) + Integer.hashCode(this.f323582c)) * 31) + Integer.hashCode(this.f323583d);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
        String str = "SelectVisibleGroupChildConfigItem(visibleState=" + this.f323580a + ", childKey=" + this.f323581b + ", titleResId=" + this.f323582c + ", subTitleResId=" + this.f323583d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
        return str;
    }
}
