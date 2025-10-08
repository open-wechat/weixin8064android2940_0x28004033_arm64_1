package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;

/* loaded from: classes8.dex */
public final class zq {

    /* renamed from: a, reason: collision with root package name */
    public View f128510a;

    /* renamed from: b, reason: collision with root package name */
    public final ek0.b f128511b;

    public zq(View view, ek0.b meta) {
        kotlin.jvm.internal.o.g(meta, "meta");
        this.f128510a = view;
        this.f128511b = meta;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zq)) {
            return false;
        }
        zq zqVar = (zq) obj;
        return kotlin.jvm.internal.o.b(this.f128510a, zqVar.f128510a) && kotlin.jvm.internal.o.b(this.f128511b, zqVar.f128511b);
    }

    public int hashCode() {
        View view = this.f128510a;
        return ((view == null ? 0 : view.hashCode()) * 31) + this.f128511b.hashCode();
    }

    public String toString() {
        return "EmojiView(view=" + this.f128510a + ", meta=" + this.f128511b + ')';
    }
}
