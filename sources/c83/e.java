package c83;

import android.util.Size;
import e83.g;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e extends w73.a {

    /* renamed from: a, reason: collision with root package name */
    public final g f20850a;

    /* renamed from: b, reason: collision with root package name */
    public final Size f20851b;

    /* renamed from: c, reason: collision with root package name */
    public final int f20852c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f20853d;

    public e(g renderInfo, Size drawSize, int i16, boolean z16) {
        o.g(renderInfo, "renderInfo");
        o.g(drawSize, "drawSize");
        this.f20850a = renderInfo;
        this.f20851b = drawSize;
        this.f20852c = i16;
        this.f20853d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f20850a, eVar.f20850a) && o.b(this.f20851b, eVar.f20851b) && this.f20852c == eVar.f20852c && this.f20853d == eVar.f20853d;
    }

    public int hashCode() {
        return (((((this.f20850a.hashCode() * 31) + this.f20851b.hashCode()) * 31) + Integer.hashCode(this.f20852c)) * 31) + Boolean.hashCode(this.f20853d);
    }

    public String toString() {
        return "GLTextureRenderMTRTaskInput(renderInfo=" + this.f20850a + ", drawSize=" + this.f20851b + ", texId=" + this.f20852c + ", isOes=" + this.f20853d + ')';
    }
}
