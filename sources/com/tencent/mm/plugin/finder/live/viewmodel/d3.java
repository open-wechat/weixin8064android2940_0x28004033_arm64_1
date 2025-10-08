package com.tencent.mm.plugin.finder.live.viewmodel;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.live.plugin.dl0;

/* loaded from: classes3.dex */
public final class d3 {

    /* renamed from: a, reason: collision with root package name */
    public final int f110571a;

    /* renamed from: b, reason: collision with root package name */
    public final dl0 f110572b;

    /* renamed from: c, reason: collision with root package name */
    public Bitmap f110573c;

    public d3(int i16, dl0 plugin, Bitmap bitmap, int i17, kotlin.jvm.internal.i iVar) {
        bitmap = (i17 & 4) != 0 ? null : bitmap;
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f110571a = i16;
        this.f110572b = plugin;
        this.f110573c = bitmap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d3)) {
            return false;
        }
        d3 d3Var = (d3) obj;
        return this.f110571a == d3Var.f110571a && kotlin.jvm.internal.o.b(this.f110572b, d3Var.f110572b) && kotlin.jvm.internal.o.b(this.f110573c, d3Var.f110573c);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f110571a) * 31) + this.f110572b.hashCode()) * 31;
        Bitmap bitmap = this.f110573c;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public String toString() {
        return "FinderLiveEndPageData(pageType=" + this.f110571a + ", plugin=" + this.f110572b + ", phBitmap=" + this.f110573c + ')';
    }
}
