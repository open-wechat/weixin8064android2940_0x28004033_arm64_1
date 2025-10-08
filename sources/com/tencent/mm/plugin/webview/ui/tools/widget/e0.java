package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Dialog;
import android.content.Intent;

/* loaded from: classes6.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f177019a;

    /* renamed from: b, reason: collision with root package name */
    public final String f177020b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f177021c;

    /* renamed from: d, reason: collision with root package name */
    public final int f177022d;

    /* renamed from: e, reason: collision with root package name */
    public final Intent f177023e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f177024f;

    /* renamed from: g, reason: collision with root package name */
    public final Dialog f177025g;

    /* renamed from: h, reason: collision with root package name */
    public final f7 f177026h;

    /* renamed from: i, reason: collision with root package name */
    public final p1 f177027i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f177028j;

    public e0(float f16, String str, boolean z16, int i16, Intent intent, boolean z17, Dialog dialog, f7 f7Var, p1 p1Var, boolean z18, int i17, kotlin.jvm.internal.i iVar) {
        f16 = (i17 & 1) != 0 ? 0.75f : f16;
        str = (i17 & 2) != 0 ? null : str;
        z16 = (i17 & 4) != 0 ? true : z16;
        i16 = (i17 & 8) != 0 ? 80 : i16;
        intent = (i17 & 16) != 0 ? null : intent;
        z17 = (i17 & 32) != 0 ? false : z17;
        dialog = (i17 & 64) != 0 ? null : dialog;
        f7Var = (i17 & 128) != 0 ? null : f7Var;
        p1Var = (i17 & 256) != 0 ? null : p1Var;
        z18 = (i17 & 512) != 0 ? true : z18;
        this.f177019a = f16;
        this.f177020b = str;
        this.f177021c = z16;
        this.f177022d = i16;
        this.f177023e = intent;
        this.f177024f = z17;
        this.f177025g = dialog;
        this.f177026h = f7Var;
        this.f177027i = p1Var;
        this.f177028j = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Float.compare(this.f177019a, e0Var.f177019a) == 0 && kotlin.jvm.internal.o.b(this.f177020b, e0Var.f177020b) && this.f177021c == e0Var.f177021c && this.f177022d == e0Var.f177022d && kotlin.jvm.internal.o.b(this.f177023e, e0Var.f177023e) && this.f177024f == e0Var.f177024f && kotlin.jvm.internal.o.b(this.f177025g, e0Var.f177025g) && kotlin.jvm.internal.o.b(this.f177026h, e0Var.f177026h) && kotlin.jvm.internal.o.b(this.f177027i, e0Var.f177027i) && this.f177028j == e0Var.f177028j;
    }

    public int hashCode() {
        int iHashCode = Float.hashCode(this.f177019a) * 31;
        String str = this.f177020b;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f177021c)) * 31) + Integer.hashCode(this.f177022d)) * 31;
        Intent intent = this.f177023e;
        int iHashCode3 = (((iHashCode2 + (intent == null ? 0 : intent.hashCode())) * 31) + Boolean.hashCode(this.f177024f)) * 31;
        Dialog dialog = this.f177025g;
        int iHashCode4 = (iHashCode3 + (dialog == null ? 0 : dialog.hashCode())) * 31;
        f7 f7Var = this.f177026h;
        int iHashCode5 = (iHashCode4 + (f7Var == null ? 0 : f7Var.hashCode())) * 31;
        p1 p1Var = this.f177027i;
        return ((iHashCode5 + (p1Var != null ? p1Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.f177028j);
    }

    public String toString() {
        return "CommWebViewOption(heightPercent=" + this.f177019a + ", extData=" + this.f177020b + ", reuseWebView=" + this.f177021c + ", getA8KeyScene=" + this.f177022d + ", extraIntent=" + this.f177023e + ", readMode=" + this.f177024f + ", uiDialog=" + this.f177025g + ", customWebChromeClientCreator=" + this.f177026h + ", commWebViewDelegate=" + this.f177027i + ", showProgressBar=" + this.f177028j + ')';
    }
}
