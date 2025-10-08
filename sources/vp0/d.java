package vp0;

import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f385295a;

    /* renamed from: b, reason: collision with root package name */
    public final c f385296b;

    /* renamed from: c, reason: collision with root package name */
    public final View f385297c;

    public d(String text, c page, View view) {
        o.g(text, "text");
        o.g(page, "page");
        o.g(view, "view");
        this.f385295a = text;
        this.f385296b = page;
        this.f385297c = view;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f385295a, dVar.f385295a) && this.f385296b == dVar.f385296b && o.b(this.f385297c, dVar.f385297c);
    }

    public int hashCode() {
        return (((this.f385295a.hashCode() * 31) + this.f385296b.hashCode()) * 31) + this.f385297c.hashCode();
    }

    public String toString() {
        return "StickerTabItem(text=" + this.f385295a + ", page=" + this.f385296b + ", view=" + this.f385297c + ')';
    }
}
