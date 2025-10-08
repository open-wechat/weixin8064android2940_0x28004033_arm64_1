package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Objects;

/* loaded from: classes4.dex */
public class j3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f71210a;

    /* renamed from: b, reason: collision with root package name */
    public final int f71211b;

    public j3(String str, int i16) {
        this.f71210a = str;
        this.f71211b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j3.class != obj.getClass()) {
            return false;
        }
        j3 j3Var = (j3) obj;
        return this.f71211b == j3Var.f71211b && this.f71210a.equals(j3Var.f71210a);
    }

    public int hashCode() {
        return Objects.hash(this.f71210a, Integer.valueOf(this.f71211b));
    }

    public String toString() {
        return "AppPkg{appId='" + this.f71210a + "', versionType=" + this.f71211b + '}';
    }
}
