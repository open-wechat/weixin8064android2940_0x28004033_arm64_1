package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class e50 {

    /* renamed from: a, reason: collision with root package name */
    public Bitmap f106471a;

    /* renamed from: b, reason: collision with root package name */
    public String f106472b;

    public e50(Bitmap bitmap, String str, int i16, kotlin.jvm.internal.i iVar) {
        bitmap = (i16 & 1) != 0 ? null : bitmap;
        str = (i16 & 2) != 0 ? null : str;
        this.f106471a = bitmap;
        this.f106472b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e50)) {
            return false;
        }
        e50 e50Var = (e50) obj;
        return kotlin.jvm.internal.o.b(this.f106471a, e50Var.f106471a) && kotlin.jvm.internal.o.b(this.f106472b, e50Var.f106472b);
    }

    public int hashCode() {
        Bitmap bitmap = this.f106471a;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        String str = this.f106472b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ItemData(bitmap=" + this.f106471a + ", url=" + this.f106472b + ')';
    }
}
