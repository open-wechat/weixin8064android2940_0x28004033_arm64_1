package xo1;

import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f425712a;

    /* renamed from: b, reason: collision with root package name */
    public final int f425713b;

    /* renamed from: c, reason: collision with root package name */
    public final int f425714c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f425715d;

    /* renamed from: e, reason: collision with root package name */
    public final int f425716e;

    public g(int i16, int i17, int i18, boolean z16, int i19) {
        this.f425712a = i16;
        this.f425713b = i17;
        this.f425714c = i18;
        this.f425715d = z16;
        this.f425716e = i19;
    }

    public static g a(g gVar, int i16, int i17, int i18, boolean z16, int i19, int i26, Object obj) {
        if ((i26 & 1) != 0) {
            i16 = gVar.f425712a;
        }
        if ((i26 & 2) != 0) {
            i17 = gVar.f425713b;
        }
        int i27 = i17;
        if ((i26 & 4) != 0) {
            i18 = gVar.f425714c;
        }
        int i28 = i18;
        if ((i26 & 8) != 0) {
            z16 = gVar.f425715d;
        }
        boolean z17 = z16;
        if ((i26 & 16) != 0) {
            i19 = gVar.f425716e;
        }
        gVar.getClass();
        return new g(i16, i27, i28, z17, i19);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f425712a == gVar.f425712a && this.f425713b == gVar.f425713b && this.f425714c == gVar.f425714c && this.f425715d == gVar.f425715d && this.f425716e == gVar.f425716e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f425712a) * 31) + Integer.hashCode(this.f425713b)) * 31) + Integer.hashCode(this.f425714c)) * 31) + Boolean.hashCode(this.f425715d)) * 31) + Integer.hashCode(this.f425716e);
    }

    public String toString() {
        return "RenderInfo(width=" + this.f425712a + ", height=" + this.f425713b + ", rotate=" + this.f425714c + ", mirror=" + this.f425715d + ", scaleType=" + this.f425716e + ')';
    }

    public /* synthetic */ g(int i16, int i17, int i18, boolean z16, int i19, int i26, i iVar) {
        this(i16, i17, i18, (i26 & 8) != 0 ? false : z16, (i26 & 16) != 0 ? 0 : i19);
    }
}
