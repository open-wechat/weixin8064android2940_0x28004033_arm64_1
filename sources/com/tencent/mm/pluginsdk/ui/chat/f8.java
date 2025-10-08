package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public final class f8 {

    /* renamed from: j, reason: collision with root package name */
    public static final f8 f180002j = new f8("", null, null, -1, -1, false, null);

    /* renamed from: a, reason: collision with root package name */
    public final String f180003a;

    /* renamed from: b, reason: collision with root package name */
    public final Character f180004b;

    /* renamed from: c, reason: collision with root package name */
    public final String f180005c;

    /* renamed from: d, reason: collision with root package name */
    public final int f180006d;

    /* renamed from: e, reason: collision with root package name */
    public final int f180007e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f180008f;

    /* renamed from: g, reason: collision with root package name */
    public final Character f180009g;

    /* renamed from: h, reason: collision with root package name */
    public String f180010h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f180011i;

    public f8(String numStr, Character ch6, String str, int i16, int i17, boolean z16, Character ch7) {
        kotlin.jvm.internal.o.g(numStr, "numStr");
        this.f180003a = numStr;
        this.f180004b = ch6;
        this.f180005c = str;
        this.f180006d = i16;
        this.f180007e = i17;
        this.f180008f = z16;
        this.f180009g = ch7;
        this.f180010h = "";
        this.f180011i = oh5.h.a(new e8(this));
    }

    public final String a() {
        StringBuilder sb6 = new StringBuilder();
        Character ch6 = this.f180004b;
        if (ch6 != null) {
            sb6.append(ch6.charValue());
        }
        String str = this.f180010h;
        if (str == null || wk5.n0.K(str)) {
            sb6.append("1");
        } else {
            sb6.append(this.f180010h);
        }
        String str2 = this.f180005c;
        if (str2 != null) {
            sb6.append(str2);
        }
        if (this.f180008f) {
            sb6.append("b");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8)) {
            return false;
        }
        f8 f8Var = (f8) obj;
        return kotlin.jvm.internal.o.b(this.f180003a, f8Var.f180003a) && kotlin.jvm.internal.o.b(this.f180004b, f8Var.f180004b) && kotlin.jvm.internal.o.b(this.f180005c, f8Var.f180005c) && this.f180006d == f8Var.f180006d && this.f180007e == f8Var.f180007e && this.f180008f == f8Var.f180008f && kotlin.jvm.internal.o.b(this.f180009g, f8Var.f180009g);
    }

    public int hashCode() {
        int iHashCode = this.f180003a.hashCode() * 31;
        Character ch6 = this.f180004b;
        int iHashCode2 = (iHashCode + (ch6 == null ? 0 : ch6.hashCode())) * 31;
        String str = this.f180005c;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f180006d)) * 31) + Integer.hashCode(this.f180007e)) * 31) + Boolean.hashCode(this.f180008f)) * 31;
        Character ch7 = this.f180009g;
        return iHashCode3 + (ch7 != null ? ch7.hashCode() : 0);
    }

    public String toString() {
        return "SeqInfo(numStr=" + this.f180003a + ", leftPattern=" + this.f180004b + ", rightPattern=" + this.f180005c + ", beginIndex=" + this.f180006d + ", endIndex=" + this.f180007e + ", isHasBlank=" + this.f180008f + ", nextChar=" + this.f180009g + ')';
    }
}
