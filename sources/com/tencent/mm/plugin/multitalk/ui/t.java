package com.tencent.mm.plugin.multitalk.ui;

/* loaded from: classes12.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final int f141487a;

    /* renamed from: b, reason: collision with root package name */
    public final String f141488b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f141489c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f141490d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f141491e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f141492f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f141493g;

    /* renamed from: h, reason: collision with root package name */
    public final int f141494h;

    public t(int i16, String userName, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, int i17) {
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f141487a = i16;
        this.f141488b = userName;
        this.f141489c = z16;
        this.f141490d = z17;
        this.f141491e = z18;
        this.f141492f = z19;
        this.f141493g = z26;
        this.f141494h = i17;
    }

    public final boolean a() {
        int i16 = this.f141494h;
        return i16 == 101 || i16 == 102;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f141487a == tVar.f141487a && kotlin.jvm.internal.o.b(this.f141488b, tVar.f141488b) && this.f141489c == tVar.f141489c && this.f141490d == tVar.f141490d && this.f141491e == tVar.f141491e && this.f141492f == tVar.f141492f && this.f141493g == tVar.f141493g && this.f141494h == tVar.f141494h;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.f141487a) * 31) + this.f141488b.hashCode()) * 31) + Boolean.hashCode(this.f141489c)) * 31) + Boolean.hashCode(this.f141490d)) * 31) + Boolean.hashCode(this.f141491e)) * 31) + Boolean.hashCode(this.f141492f)) * 31) + Boolean.hashCode(this.f141493g)) * 31) + Integer.hashCode(this.f141494h);
    }

    public String toString() {
        return "MultiTalkMemberInfo(memberId=" + this.f141487a + ", userName=" + this.f141488b + ", waiting=" + this.f141489c + ", isVideoOn=" + this.f141490d + ", isTalking=" + this.f141491e + ", isNetworkWeak=" + this.f141492f + ", isMicOff=" + this.f141493g + ", screenCastingState=" + this.f141494h + ')';
    }
}
