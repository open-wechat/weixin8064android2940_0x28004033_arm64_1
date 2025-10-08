package com.tencent.mm.plugin.finder.live.plugin;

import wq4.th1;

/* loaded from: classes3.dex */
public final class dp {

    /* renamed from: a, reason: collision with root package name */
    public final th1 f106431a;

    /* renamed from: b, reason: collision with root package name */
    public final int f106432b;

    /* renamed from: c, reason: collision with root package name */
    public final int f106433c;

    public dp(th1 contact, int i16, int i17) {
        kotlin.jvm.internal.o.g(contact, "contact");
        this.f106431a = contact;
        this.f106432b = i16;
        this.f106433c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp)) {
            return false;
        }
        dp dpVar = (dp) obj;
        return kotlin.jvm.internal.o.b(this.f106431a, dpVar.f106431a) && this.f106432b == dpVar.f106432b && this.f106433c == dpVar.f106433c;
    }

    public int hashCode() {
        return (((this.f106431a.hashCode() * 31) + Integer.hashCode(this.f106432b)) * 31) + Integer.hashCode(this.f106433c);
    }

    public String toString() {
        return "AtWxContact(contact=" + this.f106431a + ", preIndex=" + this.f106432b + ", suffixIndex=" + this.f106433c + ')';
    }
}
