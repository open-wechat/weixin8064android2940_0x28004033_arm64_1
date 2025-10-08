package s65;

import android.view.View;

/* loaded from: classes14.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f352350a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f352351b;

    /* renamed from: c, reason: collision with root package name */
    public long f352352c;

    /* renamed from: d, reason: collision with root package name */
    public View.OnAttachStateChangeListener f352353d;

    /* renamed from: e, reason: collision with root package name */
    public n0 f352354e;

    /* renamed from: f, reason: collision with root package name */
    public o0 f352355f;

    /* renamed from: g, reason: collision with root package name */
    public long f352356g;

    /* renamed from: h, reason: collision with root package name */
    public long f352357h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f352358i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f352359j;

    public b1(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f352350a = view;
        this.f352352c = -1L;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b1) && kotlin.jvm.internal.o.b(this.f352350a, ((b1) obj).f352350a);
    }

    public int hashCode() {
        return this.f352350a.hashCode();
    }

    public String toString() {
        return "ExposedData(view=" + this.f352350a + ')';
    }
}
