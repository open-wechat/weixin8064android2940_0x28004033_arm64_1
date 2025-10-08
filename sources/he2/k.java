package he2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: i */
    public static final d f260835i = new d(null);

    /* renamed from: j */
    public static final u2 f260836j;

    /* renamed from: k */
    public static final u2 f260837k;

    /* renamed from: l */
    public static k f260838l;

    /* renamed from: a */
    public final String f260839a;

    /* renamed from: b */
    public a f260840b;

    /* renamed from: c */
    public b f260841c;

    /* renamed from: d */
    public boolean f260842d;

    /* renamed from: e */
    public final boolean f260843e;

    /* renamed from: f */
    public final h f260844f;

    /* renamed from: g */
    public final j f260845g;

    /* renamed from: h */
    public final e f260846h;

    static {
        m2.j("BulletCommentHelper", "initMemoryTrim", null);
        rh.i.f345935c.c(new c());
        f260836j = new u2(3);
        f260837k = new u2(2);
    }

    public k(String uniqueId, a beginState, b mode, boolean z16, boolean z17, h hParams, j nParams, e extra, int i16, kotlin.jvm.internal.i iVar) {
        beginState = (i16 & 2) != 0 ? a.f260746d : beginState;
        mode = (i16 & 4) != 0 ? b.f260756e : mode;
        z16 = (i16 & 8) != 0 ? false : z16;
        z17 = (i16 & 16) != 0 ? true : z17;
        kotlin.jvm.internal.o.g(uniqueId, "uniqueId");
        kotlin.jvm.internal.o.g(beginState, "beginState");
        kotlin.jvm.internal.o.g(mode, "mode");
        kotlin.jvm.internal.o.g(hParams, "hParams");
        kotlin.jvm.internal.o.g(nParams, "nParams");
        kotlin.jvm.internal.o.g(extra, "extra");
        this.f260839a = uniqueId;
        this.f260840b = beginState;
        this.f260841c = mode;
        this.f260842d = z16;
        this.f260843e = z17;
        this.f260844f = hParams;
        this.f260845g = nParams;
        this.f260846h = extra;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.o.b(this.f260839a, kVar.f260839a) && this.f260840b == kVar.f260840b && this.f260841c == kVar.f260841c && this.f260842d == kVar.f260842d && this.f260843e == kVar.f260843e && kotlin.jvm.internal.o.b(this.f260844f, kVar.f260844f) && kotlin.jvm.internal.o.b(this.f260845g, kVar.f260845g) && kotlin.jvm.internal.o.b(this.f260846h, kVar.f260846h);
    }

    public int hashCode() {
        return (((((((((((((this.f260839a.hashCode() * 31) + this.f260840b.hashCode()) * 31) + this.f260841c.hashCode()) * 31) + Boolean.hashCode(this.f260842d)) * 31) + Boolean.hashCode(this.f260843e)) * 31) + this.f260844f.hashCode()) * 31) + this.f260845g.hashCode()) * 31) + this.f260846h.hashCode();
    }

    public String toString() {
        return "AnimConfig(uniqueId=" + this.f260839a + ", beginState=" + this.f260840b + ", mode=" + this.f260841c + ", working=" + this.f260842d + ", alphaTo1WhenBegin=" + this.f260843e + ", hParams=" + this.f260844f + ", nParams=" + this.f260845g + ", extra=" + this.f260846h + ')';
    }
}
