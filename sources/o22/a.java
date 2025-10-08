package o22;

import android.widget.FrameLayout;
import com.tencent.mm.ui.component.UIComponentFragment;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f316082a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f316083b;

    /* renamed from: c, reason: collision with root package name */
    public final UIComponentFragment f316084c;

    public a(int i16, FrameLayout container, UIComponentFragment fragment) {
        o.g(container, "container");
        o.g(fragment, "fragment");
        this.f316082a = i16;
        this.f316083b = container;
        this.f316084c = fragment;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f316082a == aVar.f316082a && o.b(this.f316083b, aVar.f316083b) && o.b(this.f316084c, aVar.f316084c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f316082a) * 31) + this.f316083b.hashCode()) * 31) + this.f316084c.hashCode();
    }

    public String toString() {
        return "FragmentInfo(pos=" + this.f316082a + ", container=" + this.f316083b + ", fragment=" + this.f316084c + ')';
    }
}
