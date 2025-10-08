package com.tencent.mm.plugin.finder.profile.uic;

import android.text.SpannableString;

/* loaded from: classes2.dex */
public final class f6 {

    /* renamed from: a, reason: collision with root package name */
    public final String f116751a;

    /* renamed from: b, reason: collision with root package name */
    public final SpannableString f116752b;

    /* renamed from: c, reason: collision with root package name */
    public final StringBuilder f116753c;

    public f6(String signature, SpannableString spannableString, StringBuilder reportNickName) {
        kotlin.jvm.internal.o.g(signature, "signature");
        kotlin.jvm.internal.o.g(reportNickName, "reportNickName");
        this.f116751a = signature;
        this.f116752b = spannableString;
        this.f116753c = reportNickName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f6)) {
            return false;
        }
        f6 f6Var = (f6) obj;
        return kotlin.jvm.internal.o.b(this.f116751a, f6Var.f116751a) && kotlin.jvm.internal.o.b(this.f116752b, f6Var.f116752b) && kotlin.jvm.internal.o.b(this.f116753c, f6Var.f116753c);
    }

    public int hashCode() {
        int iHashCode = this.f116751a.hashCode() * 31;
        SpannableString spannableString = this.f116752b;
        return ((iHashCode + (spannableString == null ? 0 : spannableString.hashCode())) * 31) + this.f116753c.hashCode();
    }

    public String toString() {
        return "DescSpanInfo(signature=" + this.f116751a + ", signatureSpan=" + ((Object) this.f116752b) + ", reportNickName=" + ((Object) this.f116753c) + ')';
    }
}
