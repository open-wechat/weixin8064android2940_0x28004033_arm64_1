package o65;

import com.tencent.mm.xeffect.InputAnimation;
import com.tencent.mm.xeffect.LayoutInfo;

/* loaded from: classes13.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final LayoutInfo f316899a;

    /* renamed from: b, reason: collision with root package name */
    public final LayoutInfo f316900b;

    /* renamed from: c, reason: collision with root package name */
    public final InputAnimation f316901c;

    public b0(LayoutInfo fromLayout, LayoutInfo toLayout, InputAnimation animate) {
        kotlin.jvm.internal.o.g(fromLayout, "fromLayout");
        kotlin.jvm.internal.o.g(toLayout, "toLayout");
        kotlin.jvm.internal.o.g(animate, "animate");
        this.f316899a = fromLayout;
        this.f316900b = toLayout;
        this.f316901c = animate;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return kotlin.jvm.internal.o.b(this.f316899a, b0Var.f316899a) && kotlin.jvm.internal.o.b(this.f316900b, b0Var.f316900b) && kotlin.jvm.internal.o.b(this.f316901c, b0Var.f316901c);
    }

    public int hashCode() {
        return (((this.f316899a.hashCode() * 31) + this.f316900b.hashCode()) * 31) + this.f316901c.hashCode();
    }

    public String toString() {
        return "TextureLayoutAnimation(fromLayout=" + this.f316899a + ", toLayout=" + this.f316900b + ", animate=" + this.f316901c + ')';
    }
}
