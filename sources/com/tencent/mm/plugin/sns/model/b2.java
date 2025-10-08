package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f154276a;

    /* renamed from: b, reason: collision with root package name */
    public final int f154277b;

    /* renamed from: c, reason: collision with root package name */
    public final int f154278c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f154279d;

    public b2(String str, int i16, int i17, boolean z16) {
        this.f154276a = str;
        this.f154277b = i16;
        this.f154278c = i17;
        this.f154279d = z16;
    }

    public int a() {
        SnsMethodCalculate.markStartTimeMs("getCode", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$MMPair");
        SnsMethodCalculate.markEndTimeMs("getCode", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$MMPair");
        return this.f154277b;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$MMPair");
        boolean z16 = false;
        if (obj != null && obj.hashCode() == this.f154277b) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$MMPair");
        return z16;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$MMPair");
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$MMPair");
        return this.f154277b;
    }
}
