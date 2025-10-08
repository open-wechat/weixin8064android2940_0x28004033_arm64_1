package cl2;

import com.tencent.mm.plugin.finder.feed.z2;

/* loaded from: classes2.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final z2 f24717a;

    public n(z2 z2Var) {
        this.f24717a = z2Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && kotlin.jvm.internal.o.b(this.f24717a, ((n) obj).f24717a);
    }

    public int hashCode() {
        z2 z2Var = this.f24717a;
        if (z2Var == null) {
            return 0;
        }
        return z2Var.hashCode();
    }

    public String toString() {
        return "GlobalExtra(wording=" + this.f24717a + ')';
    }
}
