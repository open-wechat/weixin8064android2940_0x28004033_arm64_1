package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f339532a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f339533b;

    public b0(int i16, Object value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f339532a = i16;
        this.f339533b = value;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
            return true;
        }
        if (!(obj instanceof b0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
            return false;
        }
        b0 b0Var = (b0) obj;
        if (this.f339532a != b0Var.f339532a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f339533b, b0Var.f339533b);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
        int iHashCode = (Integer.hashCode(this.f339532a) * 31) + this.f339533b.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
        String str = "VangoghDowngradeData(type=" + this.f339532a + ", value=" + this.f339533b + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
        return str;
    }
}
