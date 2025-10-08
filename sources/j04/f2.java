package j04;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class f2 {

    /* renamed from: a */
    public final SnsInfo f275401a;

    /* renamed from: b */
    public final q84 f275402b;

    public f2(SnsInfo info, q84 mediaObj) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        this.f275401a = info;
        this.f275402b = mediaObj;
    }

    public final SnsInfo a() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
        return this.f275401a;
    }

    public final q84 b() {
        SnsMethodCalculate.markStartTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
        SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
        return this.f275402b;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
            return true;
        }
        if (!(obj instanceof f2)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
            return false;
        }
        f2 f2Var = (f2) obj;
        if (!kotlin.jvm.internal.o.b(this.f275401a, f2Var.f275401a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f275402b, f2Var.f275402b);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
        int iHashCode = (this.f275401a.hashCode() * 31) + this.f275402b.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
        String str = "SnsPickerMediaInfo(info=" + this.f275401a + ", mediaObj=" + this.f275402b + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.picker.SnsPickerMediaInfo");
        return str;
    }
}
