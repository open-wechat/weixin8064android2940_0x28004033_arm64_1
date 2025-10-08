package com.tencent.mm.sdk.platformtools;

import android.util.Base64;

/* loaded from: classes9.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public String f182523a = "<unknown ssid>";

    /* renamed from: b, reason: collision with root package name */
    public String f182524b = "02:00:00:00:00:00";

    /* renamed from: c, reason: collision with root package name */
    public int f182525c;

    public final String a() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f182525c);
        sb6.append(',');
        sb6.append(this.f182524b);
        sb6.append(',');
        byte[] bytes = this.f182523a.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(Base64.encodeToString(bytes, 2));
        return sb6.toString();
    }

    public String toString() {
        return "ssid(" + this.f182523a + "), bssid(" + this.f182524b + "), level(" + this.f182525c + ')';
    }
}
