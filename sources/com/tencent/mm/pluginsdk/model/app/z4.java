package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class z4 {

    /* renamed from: a, reason: collision with root package name */
    public String f178947a = null;

    /* renamed from: b, reason: collision with root package name */
    public String f178948b = null;

    /* renamed from: c, reason: collision with root package name */
    public String f178949c = null;

    /* renamed from: d, reason: collision with root package name */
    public int f178950d = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f178951e = false;

    public String a(String str) {
        if (this.f178951e && !x8.K0(this.f178948b)) {
            return this.f178948b;
        }
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    public String toString() {
        return "OpenSDKTokenData{packageName=" + this.f178948b + ", openSDKVersion=" + this.f178950d + ", isValid=" + this.f178951e + "}";
    }
}
