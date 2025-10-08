package dq0;

import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f215449a;

    /* renamed from: b, reason: collision with root package name */
    public final f f215450b;

    /* renamed from: c, reason: collision with root package name */
    public final View f215451c;

    public n(String text, f page, View view) {
        o.g(text, "text");
        o.g(page, "page");
        o.g(view, "view");
        this.f215449a = text;
        this.f215450b = page;
        this.f215451c = view;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return o.b(this.f215449a, nVar.f215449a) && this.f215450b == nVar.f215450b && o.b(this.f215451c, nVar.f215451c);
    }

    public int hashCode() {
        return (((this.f215449a.hashCode() * 31) + this.f215450b.hashCode()) * 31) + this.f215451c.hashCode();
    }

    public String toString() {
        return "TextTabItem(text=" + this.f215449a + ", page=" + this.f215450b + ", view=" + this.f215451c + ')';
    }
}
