package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.graphics.Bitmap;

/* loaded from: classes5.dex */
public final class ab {

    /* renamed from: a, reason: collision with root package name */
    public final String f175874a;

    /* renamed from: b, reason: collision with root package name */
    public final int f175875b;

    /* renamed from: c, reason: collision with root package name */
    public final String f175876c;

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f175877d;

    public ab(String title, int i16, String iconData, Bitmap bitmap, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? 0 : i16;
        bitmap = (i17 & 8) != 0 ? null : bitmap;
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(iconData, "iconData");
        this.f175874a = title;
        this.f175875b = i16;
        this.f175876c = iconData;
        this.f175877d = bitmap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab)) {
            return false;
        }
        ab abVar = (ab) obj;
        return kotlin.jvm.internal.o.b(this.f175874a, abVar.f175874a) && this.f175875b == abVar.f175875b && kotlin.jvm.internal.o.b(this.f175876c, abVar.f175876c) && kotlin.jvm.internal.o.b(this.f175877d, abVar.f175877d);
    }

    public int hashCode() {
        int iHashCode = ((((this.f175874a.hashCode() * 31) + Integer.hashCode(this.f175875b)) * 31) + this.f175876c.hashCode()) * 31;
        Bitmap bitmap = this.f175877d;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public String toString() {
        return "ChildItem(title=" + this.f175874a + ", id=" + this.f175875b + ", iconData=" + this.f175876c + ", iconBm=" + this.f175877d + ')';
    }
}
