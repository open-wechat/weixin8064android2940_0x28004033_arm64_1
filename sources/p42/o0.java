package p42;

import java.util.ArrayList;
import wq4.zj3;

/* loaded from: classes5.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f324320a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f324321b;

    /* renamed from: c, reason: collision with root package name */
    public zj3 f324322c;

    public o0(int i16, ArrayList nodes) {
        kotlin.jvm.internal.o.g(nodes, "nodes");
        this.f324320a = i16;
        this.f324321b = nodes;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f324320a == o0Var.f324320a && kotlin.jvm.internal.o.b(this.f324321b, o0Var.f324321b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f324320a) * 31) + this.f324321b.hashCode();
    }

    public String toString() {
        return "SplitNode(style=" + this.f324320a + ", nodes=" + this.f324321b + ')';
    }
}
