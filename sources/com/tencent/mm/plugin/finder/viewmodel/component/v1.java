package com.tencent.mm.plugin.finder.viewmodel.component;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class v1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f128055a;

    /* renamed from: b, reason: collision with root package name */
    public final String f128056b;

    /* renamed from: c, reason: collision with root package name */
    public final JSONObject f128057c;

    /* renamed from: d, reason: collision with root package name */
    public final long f128058d;

    public v1(long j16, String step, JSONObject extraData, long j17) {
        kotlin.jvm.internal.o.g(step, "step");
        kotlin.jvm.internal.o.g(extraData, "extraData");
        this.f128055a = j16;
        this.f128056b = step;
        this.f128057c = extraData;
        this.f128058d = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) obj;
        return this.f128055a == v1Var.f128055a && kotlin.jvm.internal.o.b(this.f128056b, v1Var.f128056b) && kotlin.jvm.internal.o.b(this.f128057c, v1Var.f128057c) && this.f128058d == v1Var.f128058d;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f128055a) * 31) + this.f128056b.hashCode()) * 31) + this.f128057c.hashCode()) * 31) + Long.hashCode(this.f128058d);
    }

    public String toString() {
        return "Trace(feedId=" + this.f128055a + ", step=" + this.f128056b + ", extraData=" + this.f128057c + ", aid=" + this.f128058d + ')';
    }
}
