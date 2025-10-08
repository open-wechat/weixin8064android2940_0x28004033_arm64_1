package xo0;

import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f425699a;

    /* renamed from: b, reason: collision with root package name */
    public final d f425700b;

    /* renamed from: c, reason: collision with root package name */
    public final View f425701c;

    public e(String text, d page, View view) {
        o.g(text, "text");
        o.g(page, "page");
        o.g(view, "view");
        this.f425699a = text;
        this.f425700b = page;
        this.f425701c = view;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f425699a, eVar.f425699a) && this.f425700b == eVar.f425700b && o.b(this.f425701c, eVar.f425701c);
    }

    public int hashCode() {
        return (((this.f425699a.hashCode() * 31) + this.f425700b.hashCode()) * 31) + this.f425701c.hashCode();
    }

    public String toString() {
        return "ToolbarTabItem(text=" + this.f425699a + ", page=" + this.f425700b + ", view=" + this.f425701c + ')';
    }
}
