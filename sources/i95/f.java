package i95;

import android.util.Size;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class f extends b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f268589a;

    /* renamed from: b, reason: collision with root package name */
    public final int f268590b;

    /* renamed from: c, reason: collision with root package name */
    public final e f268591c;

    /* renamed from: d, reason: collision with root package name */
    public final Size f268592d;

    public f(boolean z16, int i16, e renderInfo, Size drawSize) {
        o.g(renderInfo, "renderInfo");
        o.g(drawSize, "drawSize");
        this.f268589a = z16;
        this.f268590b = i16;
        this.f268591c = renderInfo;
        this.f268592d = drawSize;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f268589a == fVar.f268589a && this.f268590b == fVar.f268590b && o.b(this.f268591c, fVar.f268591c) && o.b(this.f268592d, fVar.f268592d);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f268589a) * 31) + Integer.hashCode(this.f268590b)) * 31) + this.f268591c.hashCode()) * 31) + this.f268592d.hashCode();
    }

    public String toString() {
        return "TextureRenderParams(isOes=" + this.f268589a + ", inputTextureId=" + this.f268590b + ", renderInfo=" + this.f268591c + ", drawSize=" + this.f268592d + ')';
    }
}
