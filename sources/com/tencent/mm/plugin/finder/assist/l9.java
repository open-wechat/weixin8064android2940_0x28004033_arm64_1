package com.tencent.mm.plugin.finder.assist;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class l9 {

    /* renamed from: a, reason: collision with root package name */
    public final String f96881a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f96882b;

    /* renamed from: c, reason: collision with root package name */
    public final String f96883c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f96884d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f96885e;

    public l9(String description, byte[] bArr, String str, boolean z16, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        bArr = (i16 & 2) != 0 ? null : bArr;
        str = (i16 & 4) != 0 ? null : str;
        z16 = (i16 & 8) != 0 ? true : z16;
        z17 = (i16 & 16) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(description, "description");
        this.f96881a = description;
        this.f96882b = bArr;
        this.f96883c = str;
        this.f96884d = z16;
        this.f96885e = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l9)) {
            return false;
        }
        l9 l9Var = (l9) obj;
        return kotlin.jvm.internal.o.b(this.f96881a, l9Var.f96881a) && kotlin.jvm.internal.o.b(this.f96882b, l9Var.f96882b) && kotlin.jvm.internal.o.b(this.f96883c, l9Var.f96883c) && this.f96884d == l9Var.f96884d && this.f96885e == l9Var.f96885e;
    }

    public int hashCode() {
        int iHashCode = this.f96881a.hashCode() * 31;
        byte[] bArr = this.f96882b;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        String str = this.f96883c;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.f96884d)) * 31) + Boolean.hashCode(this.f96885e);
    }

    public String toString() {
        return "PreCheckInfo(description=" + this.f96881a + ", mediaSdkInfo=" + Arrays.toString(this.f96882b) + ", shortTitle=" + this.f96883c + ", handleErr=" + this.f96884d + ", ignoreErr=" + this.f96885e + ')';
    }
}
