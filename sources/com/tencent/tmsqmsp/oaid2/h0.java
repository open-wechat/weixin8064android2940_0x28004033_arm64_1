package com.tencent.tmsqmsp.oaid2;

/* loaded from: classes4.dex */
public class h0 {

    /* renamed from: a, reason: collision with root package name */
    public int f202207a;

    /* renamed from: b, reason: collision with root package name */
    public long f202208b = System.currentTimeMillis() + 86400000;

    /* renamed from: c, reason: collision with root package name */
    public String f202209c;

    public h0(String str, int i16) {
        this.f202209c = str;
        this.f202207a = i16;
    }

    public String toString() {
        return "ValueData{value='" + this.f202209c + "', code=" + this.f202207a + ", expired=" + this.f202208b + '}';
    }
}
