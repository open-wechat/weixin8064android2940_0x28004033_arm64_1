package d83;

import e83.g;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c extends w73.b {

    /* renamed from: b, reason: collision with root package name */
    public final g f209020b;

    /* renamed from: c, reason: collision with root package name */
    public final int f209021c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g renderInfo, int i16) {
        super(false, null, 3, null);
        o.g(renderInfo, "renderInfo");
        this.f209020b = renderInfo;
        this.f209021c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f209020b, cVar.f209020b) && this.f209021c == cVar.f209021c;
    }

    public int hashCode() {
        return (this.f209020b.hashCode() * 31) + Integer.hashCode(this.f209021c);
    }

    public String toString() {
        return "VBRenderMTRTaskOutput(renderInfo=" + this.f209020b + ", texId=" + this.f209021c + ')';
    }
}
