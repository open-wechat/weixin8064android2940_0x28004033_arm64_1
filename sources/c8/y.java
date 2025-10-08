package c8;

import com.tencent.mm.plugin.appbrand.jsapi.u5;

/* loaded from: classes15.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final y f20619d = new y(1.0f, 1.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f20620a;

    /* renamed from: b, reason: collision with root package name */
    public final float f20621b;

    /* renamed from: c, reason: collision with root package name */
    public final int f20622c;

    public y(float f16, float f17) {
        this.f20620a = f16;
        this.f20621b = f17;
        this.f20622c = Math.round(f16 * 1000.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y.class != obj.getClass()) {
            return false;
        }
        y yVar = (y) obj;
        return this.f20620a == yVar.f20620a && this.f20621b == yVar.f20621b;
    }

    public int hashCode() {
        return ((u5.CTRL_INDEX + Float.floatToRawIntBits(this.f20620a)) * 31) + Float.floatToRawIntBits(this.f20621b);
    }
}
