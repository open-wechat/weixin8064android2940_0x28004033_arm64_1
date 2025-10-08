package pt2;

import android.graphics.Matrix;
import android.graphics.Rect;

/* loaded from: classes3.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f330684a;

    /* renamed from: b, reason: collision with root package name */
    public final String f330685b;

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f330686c;

    /* renamed from: d, reason: collision with root package name */
    public final Matrix f330687d;

    /* renamed from: e, reason: collision with root package name */
    public final Matrix f330688e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f330689f;

    /* renamed from: g, reason: collision with root package name */
    public final Rect f330690g;

    /* renamed from: h, reason: collision with root package name */
    public final Rect f330691h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f330692i;

    /* renamed from: j, reason: collision with root package name */
    public float f330693j;

    /* renamed from: k, reason: collision with root package name */
    public float f330694k;

    public s0(long j16, String mediaPath) {
        kotlin.jvm.internal.o.g(mediaPath, "mediaPath");
        this.f330684a = j16;
        this.f330685b = mediaPath;
        this.f330686c = new Matrix();
        this.f330687d = new Matrix();
        this.f330688e = new Matrix();
        this.f330689f = new Rect();
        this.f330690g = new Rect();
        this.f330691h = new Rect();
        this.f330692i = new Rect();
        this.f330693j = 1.0f;
        this.f330694k = 1.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f330684a == s0Var.f330684a && kotlin.jvm.internal.o.b(this.f330685b, s0Var.f330685b);
    }

    public int hashCode() {
        return (Long.hashCode(this.f330684a) * 31) + this.f330685b.hashCode();
    }

    public String toString() {
        return "CropInfo(mediaId=" + this.f330684a + ", mediaPath=" + this.f330685b + ')';
    }
}
