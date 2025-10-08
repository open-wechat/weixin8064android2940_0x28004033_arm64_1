package vo1;

import android.util.Size;
import kotlin.jvm.internal.o;
import xo1.g;

/* loaded from: classes13.dex */
public final class e extends po1.a {

    /* renamed from: a, reason: collision with root package name */
    public final g f385267a;

    /* renamed from: b, reason: collision with root package name */
    public final Size f385268b;

    /* renamed from: c, reason: collision with root package name */
    public final int f385269c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f385270d;

    public e(g renderInfo, Size drawSize, int i16, boolean z16) {
        o.g(renderInfo, "renderInfo");
        o.g(drawSize, "drawSize");
        this.f385267a = renderInfo;
        this.f385268b = drawSize;
        this.f385269c = i16;
        this.f385270d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f385267a, eVar.f385267a) && o.b(this.f385268b, eVar.f385268b) && this.f385269c == eVar.f385269c && this.f385270d == eVar.f385270d;
    }

    public int hashCode() {
        return (((((this.f385267a.hashCode() * 31) + this.f385268b.hashCode()) * 31) + Integer.hashCode(this.f385269c)) * 31) + Boolean.hashCode(this.f385270d);
    }

    public String toString() {
        return "GLTextureRenderMTRTaskInput(renderInfo=" + this.f385267a + ", drawSize=" + this.f385268b + ", texId=" + this.f385269c + ", isOes=" + this.f385270d + ')';
    }
}
