package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes3.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f161515a;

    /* renamed from: b, reason: collision with root package name */
    public final List f161516b;

    /* renamed from: c, reason: collision with root package name */
    public final int f161517c;

    public f1(boolean z16, List requestSnsIdList, int i16) {
        kotlin.jvm.internal.o.g(requestSnsIdList, "requestSnsIdList");
        this.f161515a = z16;
        this.f161516b = requestSnsIdList;
        this.f161517c = i16;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldRequestData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldRequestData");
            return true;
        }
        if (!(obj instanceof f1)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldRequestData");
            return false;
        }
        f1 f1Var = (f1) obj;
        if (this.f161515a != f1Var.f161515a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldRequestData");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f161516b, f1Var.f161516b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldRequestData");
            return false;
        }
        int i16 = this.f161517c;
        int i17 = f1Var.f161517c;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldRequestData");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldRequestData");
        int iHashCode = (((Boolean.hashCode(this.f161515a) * 31) + this.f161516b.hashCode()) * 31) + Integer.hashCode(this.f161517c);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldRequestData");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldRequestData");
        String str = "SnsWsFoldRequestData(continueFlag=" + this.f161515a + ", requestSnsIdList=" + this.f161516b + ", pageIndex=" + this.f161517c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldRequestData");
        return str;
    }
}
