package d83;

import e83.g;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b extends w73.a {

    /* renamed from: a, reason: collision with root package name */
    public final g f209017a;

    /* renamed from: b, reason: collision with root package name */
    public final lm0.c f209018b;

    /* renamed from: c, reason: collision with root package name */
    public final lm0.c f209019c;

    public b(g renderInfo, lm0.c inputTexture, lm0.c outputTexture) {
        o.g(renderInfo, "renderInfo");
        o.g(inputTexture, "inputTexture");
        o.g(outputTexture, "outputTexture");
        this.f209017a = renderInfo;
        this.f209018b = inputTexture;
        this.f209019c = outputTexture;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f209017a, bVar.f209017a) && o.b(this.f209018b, bVar.f209018b) && o.b(this.f209019c, bVar.f209019c);
    }

    public int hashCode() {
        return (((this.f209017a.hashCode() * 31) + this.f209018b.hashCode()) * 31) + this.f209019c.hashCode();
    }

    public String toString() {
        return "VBRenderMTRTaskInput(renderInfo=" + this.f209017a + ", inputTexture=" + this.f209018b + ", outputTexture=" + this.f209019c + ')';
    }
}
