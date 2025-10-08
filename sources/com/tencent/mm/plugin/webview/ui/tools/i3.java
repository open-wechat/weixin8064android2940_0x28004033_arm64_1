package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public final class i3 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f174776a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f174777b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f174778c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f174779d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f174780e;

    public i3(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        z17 = (i16 & 2) != 0 ? false : z17;
        z18 = (i16 & 4) != 0 ? false : z18;
        z19 = (i16 & 8) != 0 ? false : z19;
        z26 = (i16 & 16) != 0 ? false : z26;
        this.f174776a = z16;
        this.f174777b = z17;
        this.f174778c = z18;
        this.f174779d = z19;
        this.f174780e = z26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i3)) {
            return false;
        }
        i3 i3Var = (i3) obj;
        return this.f174776a == i3Var.f174776a && this.f174777b == i3Var.f174777b && this.f174778c == i3Var.f174778c && this.f174779d == i3Var.f174779d && this.f174780e == i3Var.f174780e;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.f174776a) * 31) + Boolean.hashCode(this.f174777b)) * 31) + Boolean.hashCode(this.f174778c)) * 31) + Boolean.hashCode(this.f174779d)) * 31) + Boolean.hashCode(this.f174780e);
    }

    public String toString() {
        return "UrlParams(immersiveStyle=" + this.f174776a + ", immersiveBgDark=" + this.f174777b + ", immersiveVideoStyle=" + this.f174778c + ", hideWebViewTitle=" + this.f174779d + ", fakeImmersiveStyle=" + this.f174780e + ')';
    }
}
