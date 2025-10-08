package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes3.dex */
public final class b7 {

    /* renamed from: a, reason: collision with root package name */
    public final int f181086a;

    /* renamed from: b, reason: collision with root package name */
    public final int f181087b;

    /* renamed from: c, reason: collision with root package name */
    public final int f181088c;

    /* renamed from: d, reason: collision with root package name */
    public final int f181089d;

    /* renamed from: e, reason: collision with root package name */
    public final int f181090e;

    /* renamed from: f, reason: collision with root package name */
    public final int f181091f;

    /* renamed from: g, reason: collision with root package name */
    public final int f181092g;

    /* renamed from: h, reason: collision with root package name */
    public final int f181093h;

    public b7(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        this.f181086a = i16;
        this.f181087b = i17;
        this.f181088c = i18;
        this.f181089d = i19;
        this.f181090e = i26;
        this.f181091f = i27;
        this.f181092g = i28;
        this.f181093h = i29;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b7)) {
            return false;
        }
        b7 b7Var = (b7) obj;
        return this.f181086a == b7Var.f181086a && this.f181087b == b7Var.f181087b && this.f181088c == b7Var.f181088c && this.f181089d == b7Var.f181089d && this.f181090e == b7Var.f181090e && this.f181091f == b7Var.f181091f && this.f181092g == b7Var.f181092g && this.f181093h == b7Var.f181093h;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.f181086a) * 31) + Integer.hashCode(this.f181087b)) * 31) + Integer.hashCode(this.f181088c)) * 31) + Integer.hashCode(this.f181089d)) * 31) + Integer.hashCode(this.f181090e)) * 31) + Integer.hashCode(this.f181091f)) * 31) + Integer.hashCode(this.f181092g)) * 31) + Integer.hashCode(this.f181093h);
    }

    public String toString() {
        return "SeekbarStyle(playBtnColor=" + this.f181086a + ", seekbarThumbColor=" + this.f181087b + ", seekbarProgressColor=" + this.f181088c + ", seekbarProgressSecondaryColor=" + this.f181089d + ", speedRatioTextColor=" + this.f181090e + ", currentTimeTextColor=" + this.f181091f + ", separatorColor=" + this.f181092g + ", totalTimeTextColor=" + this.f181093h + ')';
    }
}
