package com.tencent.mm.plugin.webview.model;

import java.util.Arrays;
import wq4.ev3;

/* loaded from: classes6.dex */
public final class r3 {

    /* renamed from: a, reason: collision with root package name */
    public int f173016a;

    /* renamed from: b, reason: collision with root package name */
    public final int f173017b;

    /* renamed from: c, reason: collision with root package name */
    public final int f173018c;

    /* renamed from: d, reason: collision with root package name */
    public final String f173019d;

    /* renamed from: e, reason: collision with root package name */
    public final int f173020e;

    /* renamed from: f, reason: collision with root package name */
    public final String f173021f;

    /* renamed from: g, reason: collision with root package name */
    public final String f173022g;

    /* renamed from: h, reason: collision with root package name */
    public ev3 f173023h;

    /* renamed from: i, reason: collision with root package name */
    public String f173024i;

    public r3(int i16, int i17, int i18, String str, int i19, String str2, String str3, ev3 ev3Var, String str4, int i26, kotlin.jvm.internal.i iVar) {
        i16 = (i26 & 1) != 0 ? -1 : i16;
        str = (i26 & 8) != 0 ? null : str;
        ev3Var = (i26 & 128) != 0 ? null : ev3Var;
        str4 = (i26 & 256) != 0 ? null : str4;
        this.f173016a = i16;
        this.f173017b = i17;
        this.f173018c = i18;
        this.f173019d = str;
        this.f173020e = i19;
        this.f173021f = str2;
        this.f173022g = str3;
        this.f173023h = ev3Var;
        this.f173024i = str4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r3)) {
            return false;
        }
        r3 r3Var = (r3) obj;
        return this.f173016a == r3Var.f173016a && this.f173017b == r3Var.f173017b && this.f173018c == r3Var.f173018c && kotlin.jvm.internal.o.b(this.f173019d, r3Var.f173019d) && this.f173020e == r3Var.f173020e && kotlin.jvm.internal.o.b(this.f173021f, r3Var.f173021f) && kotlin.jvm.internal.o.b(this.f173022g, r3Var.f173022g) && kotlin.jvm.internal.o.b(this.f173023h, r3Var.f173023h) && kotlin.jvm.internal.o.b(this.f173024i, r3Var.f173024i);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f173016a) * 31) + Integer.hashCode(this.f173017b)) * 31) + Integer.hashCode(this.f173018c)) * 31;
        String str = this.f173019d;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f173020e)) * 31;
        String str2 = this.f173021f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f173022g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ev3 ev3Var = this.f173023h;
        int iHashCode5 = (iHashCode4 + (ev3Var == null ? 0 : ev3Var.hashCode())) * 31;
        String str4 = this.f173024i;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("WebViewEventReportInfo{eventType: ");
        sb6.append(this.f173016a);
        sb6.append(", init_request_id: ");
        sb6.append(this.f173017b);
        sb6.append(", request_id: ");
        sb6.append(this.f173018c);
        sb6.append("}, msgId: ");
        sb6.append(this.f173019d);
        sb6.append(", scene: ");
        sb6.append(this.f173020e);
        sb6.append(", fromUsername: ");
        sb6.append(this.f173021f);
        sb6.append(", msgUsername: ");
        sb6.append(this.f173022g);
        sb6.append(", appId: ");
        ev3 ev3Var = this.f173023h;
        sb6.append(ev3Var != null ? ev3Var.f398529d : null);
        sb6.append(", url: %s");
        String str = String.format(sb6.toString(), Arrays.copyOf(new Object[]{this.f173024i}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
