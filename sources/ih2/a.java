package ih2;

import kotlin.jvm.internal.o;
import wq4.i52;
import wq4.j52;
import wq4.m50;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f270039a;

    /* renamed from: b, reason: collision with root package name */
    public final int f270040b;

    /* renamed from: c, reason: collision with root package name */
    public final i52 f270041c;

    /* renamed from: d, reason: collision with root package name */
    public final int f270042d;

    /* renamed from: e, reason: collision with root package name */
    public final int f270043e;

    /* renamed from: f, reason: collision with root package name */
    public final m50 f270044f;

    /* renamed from: g, reason: collision with root package name */
    public final eh2.a f270045g;

    /* renamed from: h, reason: collision with root package name */
    public final j52 f270046h;

    public a(int i16, int i17, i52 tabInfo, int i18, int i19, m50 containerContext, eh2.a outSideHook, j52 j52Var) {
        o.g(tabInfo, "tabInfo");
        o.g(containerContext, "containerContext");
        o.g(outSideHook, "outSideHook");
        this.f270039a = i16;
        this.f270040b = i17;
        this.f270041c = tabInfo;
        this.f270042d = i18;
        this.f270043e = i19;
        this.f270044f = containerContext;
        this.f270045g = outSideHook;
        this.f270046h = j52Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f270039a == aVar.f270039a && this.f270040b == aVar.f270040b && o.b(this.f270041c, aVar.f270041c) && this.f270042d == aVar.f270042d && this.f270043e == aVar.f270043e && o.b(this.f270044f, aVar.f270044f) && o.b(this.f270045g, aVar.f270045g) && o.b(this.f270046h, aVar.f270046h);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Integer.hashCode(this.f270039a) * 31) + Integer.hashCode(this.f270040b)) * 31) + this.f270041c.hashCode()) * 31) + Integer.hashCode(this.f270042d)) * 31) + Integer.hashCode(this.f270043e)) * 31) + this.f270044f.hashCode()) * 31) + this.f270045g.hashCode()) * 31;
        j52 j52Var = this.f270046h;
        return iHashCode + (j52Var == null ? 0 : j52Var.hashCode());
    }

    public String toString() {
        return "LiveStreamTabParams(pos=" + this.f270039a + ", tabId=" + this.f270040b + ", tabInfo=" + this.f270041c + ", containerType=" + this.f270042d + ", containerId=" + this.f270043e + ", containerContext=" + this.f270044f + ", outSideHook=" + this.f270045g + ", tabContainerInfo=" + this.f270046h + ')';
    }
}
