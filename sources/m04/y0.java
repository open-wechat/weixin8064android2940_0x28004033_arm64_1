package m04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes7.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f301874a;

    /* renamed from: b, reason: collision with root package name */
    public final int f301875b;

    /* renamed from: c, reason: collision with root package name */
    public final int f301876c;

    /* renamed from: d, reason: collision with root package name */
    public final String f301877d;

    public y0(int i16, int i17, int i18, String rawName) {
        kotlin.jvm.internal.o.g(rawName, "rawName");
        this.f301874a = i16;
        this.f301875b = i17;
        this.f301876c = i18;
        this.f301877d = rawName;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
            return true;
        }
        if (!(obj instanceof y0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
            return false;
        }
        y0 y0Var = (y0) obj;
        if (this.f301874a != y0Var.f301874a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
            return false;
        }
        if (this.f301875b != y0Var.f301875b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
            return false;
        }
        if (this.f301876c != y0Var.f301876c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f301877d, y0Var.f301877d);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
        int iHashCode = (((((Integer.hashCode(this.f301874a) * 31) + Integer.hashCode(this.f301875b)) * 31) + Integer.hashCode(this.f301876c)) * 31) + this.f301877d.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
        String str = "MenuItem(nameResId=" + this.f301874a + ", rawResId=" + this.f301875b + ", colorResId=" + this.f301876c + ", rawName=" + this.f301877d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
        return str;
    }

    public /* synthetic */ y0(int i16, int i17, int i18, String str, int i19, kotlin.jvm.internal.i iVar) {
        this(i16, (i19 & 2) != 0 ? -1 : i17, (i19 & 4) != 0 ? -1 : i18, (i19 & 8) != 0 ? "" : str);
    }
}
