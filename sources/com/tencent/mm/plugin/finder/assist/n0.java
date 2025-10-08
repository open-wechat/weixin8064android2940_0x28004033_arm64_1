package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes2.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f96926a;

    /* renamed from: b, reason: collision with root package name */
    public final int f96927b;

    /* renamed from: c, reason: collision with root package name */
    public final String f96928c;

    /* renamed from: d, reason: collision with root package name */
    public final FinderContact f96929d;

    public n0(int i16, int i17, String atNickname, FinderContact finderContact) {
        kotlin.jvm.internal.o.g(atNickname, "atNickname");
        kotlin.jvm.internal.o.g(finderContact, "finderContact");
        this.f96926a = i16;
        this.f96927b = i17;
        this.f96928c = atNickname;
        this.f96929d = finderContact;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f96926a == n0Var.f96926a && this.f96927b == n0Var.f96927b && kotlin.jvm.internal.o.b(this.f96928c, n0Var.f96928c) && kotlin.jvm.internal.o.b(this.f96929d, n0Var.f96929d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f96926a) * 31) + Integer.hashCode(this.f96927b)) * 31) + this.f96928c.hashCode()) * 31) + this.f96929d.hashCode();
    }

    public String toString() {
        return "AtStringInfo(start=" + this.f96926a + ", end=" + this.f96927b + ", atNickname=" + this.f96928c + ", finderContact=" + this.f96929d + ')';
    }

    public /* synthetic */ n0(int i16, int i17, String str, FinderContact finderContact, int i18, kotlin.jvm.internal.i iVar) {
        this(i16, i17, str, (i18 & 8) != 0 ? new FinderContact() : finderContact);
    }
}
