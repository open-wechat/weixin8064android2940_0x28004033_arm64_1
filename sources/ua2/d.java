package ua2;

import android.graphics.Paint;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f371647a;

    /* renamed from: b, reason: collision with root package name */
    public int f371648b;

    /* renamed from: c, reason: collision with root package name */
    public float f371649c;

    /* renamed from: d, reason: collision with root package name */
    public final int f371650d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint.Style f371651e;

    public d(int i16, int i17, float f16, int i18, Paint.Style style) {
        o.g(style, "style");
        this.f371647a = i16;
        this.f371648b = i17;
        this.f371649c = f16;
        this.f371650d = i18;
        this.f371651e = style;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f371647a == dVar.f371647a && this.f371648b == dVar.f371648b && Float.compare(this.f371649c, dVar.f371649c) == 0 && this.f371650d == dVar.f371650d && this.f371651e == dVar.f371651e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f371647a) * 31) + Integer.hashCode(this.f371648b)) * 31) + Float.hashCode(this.f371649c)) * 31) + Integer.hashCode(this.f371650d)) * 31) + this.f371651e.hashCode();
    }

    public String toString() {
        return "AnimateData(strokeWidth=" + this.f371647a + ", circleColor=" + this.f371648b + ", initRadius=" + this.f371649c + ", initAlpha=" + this.f371650d + ", style=" + this.f371651e + ')';
    }
}
