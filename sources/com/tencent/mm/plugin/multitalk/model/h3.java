package com.tencent.mm.plugin.multitalk.model;

import android.graphics.Bitmap;

/* loaded from: classes5.dex */
public final class h3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f141191a;

    /* renamed from: b, reason: collision with root package name */
    public int f141192b;

    /* renamed from: c, reason: collision with root package name */
    public int f141193c;

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f141194d;

    public h3(String userName, int i16, int i17, Bitmap bitmap, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 2) != 0 ? 0 : i16;
        i17 = (i18 & 4) != 0 ? 0 : i17;
        bitmap = (i18 & 8) != 0 ? null : bitmap;
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f141191a = userName;
        this.f141192b = i16;
        this.f141193c = i17;
        this.f141194d = bitmap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h3)) {
            return false;
        }
        h3 h3Var = (h3) obj;
        return kotlin.jvm.internal.o.b(this.f141191a, h3Var.f141191a) && this.f141192b == h3Var.f141192b && this.f141193c == h3Var.f141193c && kotlin.jvm.internal.o.b(this.f141194d, h3Var.f141194d);
    }

    public int hashCode() {
        int iHashCode = ((((this.f141191a.hashCode() * 31) + Integer.hashCode(this.f141192b)) * 31) + Integer.hashCode(this.f141193c)) * 31;
        Bitmap bitmap = this.f141194d;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public String toString() {
        return "BitmapHolder(userName=" + this.f141191a + ", angle=" + this.f141192b + ", mirror=" + this.f141193c + ", dataBitmap=" + this.f141194d + ')';
    }
}
