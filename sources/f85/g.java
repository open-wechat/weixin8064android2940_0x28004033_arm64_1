package f85;

import android.util.Size;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class g extends b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f227381a;

    /* renamed from: b, reason: collision with root package name */
    public final int f227382b;

    /* renamed from: c, reason: collision with root package name */
    public final f f227383c;

    /* renamed from: d, reason: collision with root package name */
    public final Size f227384d;

    public g(boolean z16, int i16, f renderInfo, Size drawSize) {
        o.g(renderInfo, "renderInfo");
        o.g(drawSize, "drawSize");
        this.f227381a = z16;
        this.f227382b = i16;
        this.f227383c = renderInfo;
        this.f227384d = drawSize;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f227381a == gVar.f227381a && this.f227382b == gVar.f227382b && o.b(this.f227383c, gVar.f227383c) && o.b(this.f227384d, gVar.f227384d);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f227381a) * 31) + Integer.hashCode(this.f227382b)) * 31) + this.f227383c.hashCode()) * 31) + this.f227384d.hashCode();
    }

    public String toString() {
        return "TextureRenderParams(isOes=" + this.f227381a + ", inputTextureId=" + this.f227382b + ", renderInfo=" + this.f227383c + ", drawSize=" + this.f227384d + ')';
    }
}
