package v22;

import android.widget.FrameLayout;
import com.tencent.mm.ui.component.UIComponentFragment;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f377915a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f377916b;

    /* renamed from: c, reason: collision with root package name */
    public final UIComponentFragment f377917c;

    public d(int i16, FrameLayout container, UIComponentFragment fragment) {
        o.g(container, "container");
        o.g(fragment, "fragment");
        this.f377915a = i16;
        this.f377916b = container;
        this.f377917c = fragment;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f377915a == dVar.f377915a && o.b(this.f377916b, dVar.f377916b) && o.b(this.f377917c, dVar.f377917c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f377915a) * 31) + this.f377916b.hashCode()) * 31) + this.f377917c.hashCode();
    }

    public String toString() {
        return "FragmentInfo(pos=" + this.f377915a + ", container=" + this.f377916b + ", fragment=" + this.f377917c + ')';
    }
}
