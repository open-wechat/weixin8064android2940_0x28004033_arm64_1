package lk0;

import io.flutter.view.TextureRegistry;

/* loaded from: classes8.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final String f298550a;

    /* renamed from: b, reason: collision with root package name */
    public final c43.g f298551b;

    /* renamed from: c, reason: collision with root package name */
    public final TextureRegistry.SurfaceTextureEntry f298552c;

    /* renamed from: d, reason: collision with root package name */
    public long f298553d;

    /* renamed from: e, reason: collision with root package name */
    public long f298554e;

    /* renamed from: f, reason: collision with root package name */
    public long f298555f;

    /* renamed from: g, reason: collision with root package name */
    public long f298556g;

    public k(String viewId, c43.g view, TextureRegistry.SurfaceTextureEntry textureEntry, long j16, long j17, long j18, long j19) {
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(textureEntry, "textureEntry");
        this.f298550a = viewId;
        this.f298551b = view;
        this.f298552c = textureEntry;
        this.f298553d = j16;
        this.f298554e = j17;
        this.f298555f = j18;
        this.f298556g = j19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.o.b(this.f298550a, kVar.f298550a) && kotlin.jvm.internal.o.b(this.f298551b, kVar.f298551b) && kotlin.jvm.internal.o.b(this.f298552c, kVar.f298552c) && this.f298553d == kVar.f298553d && this.f298554e == kVar.f298554e && this.f298555f == kVar.f298555f && this.f298556g == kVar.f298556g;
    }

    public int hashCode() {
        return (((((((((((this.f298550a.hashCode() * 31) + this.f298551b.hashCode()) * 31) + this.f298552c.hashCode()) * 31) + Long.hashCode(this.f298553d)) * 31) + Long.hashCode(this.f298554e)) * 31) + Long.hashCode(this.f298555f)) * 31) + Long.hashCode(this.f298556g);
    }

    public String toString() {
        return "ViewInfo(viewId=" + this.f298550a + ", view=" + this.f298551b + ", textureEntry=" + this.f298552c + ", left=" + this.f298553d + ", top=" + this.f298554e + ", width=" + this.f298555f + ", height=" + this.f298556g + ')';
    }
}
