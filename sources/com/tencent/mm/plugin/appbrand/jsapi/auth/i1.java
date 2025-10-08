package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.List;

/* loaded from: classes5.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f75118a;

    /* renamed from: b, reason: collision with root package name */
    public final String f75119b;

    /* renamed from: c, reason: collision with root package name */
    public final List f75120c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f75121d;

    public i1(int i16, String str, List list, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        str = (i17 & 2) != 0 ? null : str;
        list = (i17 & 4) != 0 ? null : list;
        z16 = (i17 & 8) != 0 ? false : z16;
        this.f75118a = i16;
        this.f75119b = str;
        this.f75120c = list;
        this.f75121d = z16;
    }

    public final String a() {
        return this.f75119b;
    }

    public final int b() {
        return this.f75118a;
    }

    public final List c() {
        return this.f75120c;
    }

    public final boolean d() {
        return this.f75121d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return this.f75118a == i1Var.f75118a && kotlin.jvm.internal.o.b(this.f75119b, i1Var.f75119b) && kotlin.jvm.internal.o.b(this.f75120c, i1Var.f75120c) && this.f75121d == i1Var.f75121d;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f75118a) * 31;
        String str = this.f75119b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.f75120c;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.f75121d);
    }

    public String toString() {
        return "UserPromptResult(resultCode=" + this.f75118a + ", errMsg=" + this.f75119b + ", selectedScopes=" + this.f75120c + ", userAgreementChecked=" + this.f75121d + ')';
    }
}
