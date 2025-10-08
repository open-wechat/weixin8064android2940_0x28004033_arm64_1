package dq0;

import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f215425a;

    /* renamed from: b, reason: collision with root package name */
    public final zo0.e f215426b;

    /* renamed from: c, reason: collision with root package name */
    public final View f215427c;

    public c(String text, zo0.e page, View view) {
        o.g(text, "text");
        o.g(page, "page");
        o.g(view, "view");
        this.f215425a = text;
        this.f215426b = page;
        this.f215427c = view;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f215425a, cVar.f215425a) && this.f215426b == cVar.f215426b && o.b(this.f215427c, cVar.f215427c);
    }

    public int hashCode() {
        return (((this.f215425a.hashCode() * 31) + this.f215426b.hashCode()) * 31) + this.f215427c.hashCode();
    }

    public String toString() {
        return "TextEditTabItem(text=" + this.f215425a + ", page=" + this.f215426b + ", view=" + this.f215427c + ')';
    }
}
