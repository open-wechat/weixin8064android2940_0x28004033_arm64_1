package v22;

import android.widget.FrameLayout;
import com.tencent.mm.ui.component.UIComponentFragment;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f377910a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f377911b;

    /* renamed from: c, reason: collision with root package name */
    public final UIComponentFragment f377912c;

    public a(int i16, FrameLayout container, UIComponentFragment fragment) {
        o.g(container, "container");
        o.g(fragment, "fragment");
        this.f377910a = i16;
        this.f377911b = container;
        this.f377912c = fragment;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f377910a == aVar.f377910a && o.b(this.f377911b, aVar.f377911b) && o.b(this.f377912c, aVar.f377912c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f377910a) * 31) + this.f377911b.hashCode()) * 31) + this.f377912c.hashCode();
    }

    public String toString() {
        return "FragmentInfo(pos=" + this.f377910a + ", container=" + this.f377911b + ", fragment=" + this.f377912c + ')';
    }
}
