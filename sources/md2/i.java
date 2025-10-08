package md2;

import android.view.View;

/* loaded from: classes6.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final View f304057a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f304058b;

    /* renamed from: c, reason: collision with root package name */
    public final j f304059c;

    /* renamed from: d, reason: collision with root package name */
    public final h f304060d;

    public i(View view, boolean z16, j lpHeight, h alpha, int i16, kotlin.jvm.internal.i iVar) {
        lpHeight = (i16 & 4) != 0 ? new j(0, 0, 0) : lpHeight;
        alpha = (i16 & 8) != 0 ? new h(1.0f, 1.0f, 1.0f) : alpha;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(lpHeight, "lpHeight");
        kotlin.jvm.internal.o.g(alpha, "alpha");
        this.f304057a = view;
        this.f304058b = z16;
        this.f304059c = lpHeight;
        this.f304060d = alpha;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f304057a, iVar.f304057a) && this.f304058b == iVar.f304058b && kotlin.jvm.internal.o.b(this.f304059c, iVar.f304059c) && kotlin.jvm.internal.o.b(this.f304060d, iVar.f304060d);
    }

    public int hashCode() {
        return (((((this.f304057a.hashCode() * 31) + Boolean.hashCode(this.f304058b)) * 31) + this.f304059c.hashCode()) * 31) + this.f304060d.hashCode();
    }

    public String toString() {
        return "InOutConf(view=" + this.f304057a + ", resetAfterFinish=" + this.f304058b + ", lpHeight=" + this.f304059c + ", alpha=" + this.f304060d + ')';
    }
}
