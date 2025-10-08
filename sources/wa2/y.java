package wa2;

import android.view.View;

/* loaded from: classes3.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final View f390196a;

    /* renamed from: b, reason: collision with root package name */
    public final z f390197b;

    public y(View attachView, z orientation) {
        kotlin.jvm.internal.o.g(attachView, "attachView");
        kotlin.jvm.internal.o.g(orientation, "orientation");
        this.f390196a = attachView;
        this.f390197b = orientation;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.o.b(this.f390196a, yVar.f390196a) && this.f390197b == yVar.f390197b;
    }

    public int hashCode() {
        return (this.f390196a.hashCode() * 31) + this.f390197b.hashCode();
    }

    public String toString() {
        return "AttachData(attachView=" + this.f390196a + ", orientation=" + this.f390197b + ')';
    }
}
