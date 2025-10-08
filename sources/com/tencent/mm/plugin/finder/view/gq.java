package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class gq {

    /* renamed from: a, reason: collision with root package name */
    public final String f124270a;

    /* renamed from: b, reason: collision with root package name */
    public final String f124271b;

    /* renamed from: c, reason: collision with root package name */
    public final long f124272c;

    /* renamed from: d, reason: collision with root package name */
    public final long f124273d;

    /* renamed from: e, reason: collision with root package name */
    public final int f124274e;

    public gq(String username, String nickname, long j16, long j17, int i16) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(nickname, "nickname");
        this.f124270a = username;
        this.f124271b = nickname;
        this.f124272c = j16;
        this.f124273d = j17;
        this.f124274e = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gq)) {
            return false;
        }
        gq gqVar = (gq) obj;
        return kotlin.jvm.internal.o.b(this.f124270a, gqVar.f124270a) && kotlin.jvm.internal.o.b(this.f124271b, gqVar.f124271b) && this.f124272c == gqVar.f124272c && this.f124273d == gqVar.f124273d && this.f124274e == gqVar.f124274e;
    }

    public int hashCode() {
        return (((((((this.f124270a.hashCode() * 31) + this.f124271b.hashCode()) * 31) + Long.hashCode(this.f124272c)) * 31) + Long.hashCode(this.f124273d)) * 31) + Integer.hashCode(this.f124274e);
    }

    public String toString() {
        return "MentionContact(username='" + this.f124270a + "', nickname='" + this.f124271b + "', start=" + this.f124272c + ", length=" + this.f124273d + ')';
    }
}
