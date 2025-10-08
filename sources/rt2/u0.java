package rt2;

import android.view.View;

/* loaded from: classes3.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f349533a;

    /* renamed from: b, reason: collision with root package name */
    public int f349534b;

    public u0(View view, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? -1 : i16;
        kotlin.jvm.internal.o.g(view, "view");
        this.f349533a = view;
        this.f349534b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return kotlin.jvm.internal.o.b(this.f349533a, u0Var.f349533a) && this.f349534b == u0Var.f349534b;
    }

    public int hashCode() {
        return (this.f349533a.hashCode() * 31) + Integer.hashCode(this.f349534b);
    }

    public String toString() {
        return "ViewVisibilitySnapshot(view=" + this.f349533a + ", visibility=" + this.f349534b + ')';
    }
}
