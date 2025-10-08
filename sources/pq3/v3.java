package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Arrays;
import wq4.i24;

/* loaded from: classes4.dex */
public final class v3 {

    /* renamed from: a, reason: collision with root package name */
    public final w3 f330093a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f330094b;

    /* renamed from: c, reason: collision with root package name */
    public String f330095c;

    /* renamed from: d, reason: collision with root package name */
    public final i24 f330096d;

    /* renamed from: e, reason: collision with root package name */
    public final int f330097e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f330098f;

    public v3(w3 type, byte[] bArr, String str, i24 i24Var, int i16, ArrayList arrayList, int i17, kotlin.jvm.internal.i iVar) {
        bArr = (i17 & 2) != 0 ? null : bArr;
        str = (i17 & 4) != 0 ? null : str;
        i24Var = (i17 & 8) != 0 ? null : i24Var;
        i16 = (i17 & 16) != 0 ? -1 : i16;
        arrayList = (i17 & 32) != 0 ? null : arrayList;
        kotlin.jvm.internal.o.g(type, "type");
        this.f330093a = type;
        this.f330094b = bArr;
        this.f330095c = str;
        this.f330096d = i24Var;
        this.f330097e = i16;
        this.f330098f = arrayList;
    }

    public final i24 a() {
        SnsMethodCalculate.markStartTimeMs(com.tencent.mm.plugin.appbrand.jsapi.lbs.e0.NAME, "com.tencent.mm.plugin.sns.SnsPostFinderData");
        SnsMethodCalculate.markEndTimeMs(com.tencent.mm.plugin.appbrand.jsapi.lbs.e0.NAME, "com.tencent.mm.plugin.sns.SnsPostFinderData");
        return this.f330096d;
    }

    public final w3 b() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.SnsPostFinderData");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.SnsPostFinderData");
        return this.f330093a;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.SnsPostFinderData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.SnsPostFinderData");
            return true;
        }
        if (!(obj instanceof v3)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.SnsPostFinderData");
            return false;
        }
        v3 v3Var = (v3) obj;
        if (this.f330093a != v3Var.f330093a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.SnsPostFinderData");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f330094b, v3Var.f330094b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.SnsPostFinderData");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f330095c, v3Var.f330095c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.SnsPostFinderData");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f330096d, v3Var.f330096d)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.SnsPostFinderData");
            return false;
        }
        if (this.f330097e != v3Var.f330097e) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.SnsPostFinderData");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f330098f, v3Var.f330098f);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.SnsPostFinderData");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.SnsPostFinderData");
        int iHashCode = this.f330093a.hashCode() * 31;
        byte[] bArr = this.f330094b;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        String str = this.f330095c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        i24 i24Var = this.f330096d;
        int iHashCode4 = (((iHashCode3 + (i24Var == null ? 0 : i24Var.hashCode())) * 31) + Integer.hashCode(this.f330097e)) * 31;
        ArrayList arrayList = this.f330098f;
        int iHashCode5 = iHashCode4 + (arrayList != null ? arrayList.hashCode() : 0);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.SnsPostFinderData");
        return iHashCode5;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.SnsPostFinderData");
        String str = "SnsPostFinderData(type=" + this.f330093a + ", compositionInfo=" + Arrays.toString(this.f330094b) + ", videoPath=" + this.f330095c + ", location=" + this.f330096d + ", videoSourceScene=" + this.f330097e + ", photos=" + this.f330098f + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.SnsPostFinderData");
        return str;
    }
}
