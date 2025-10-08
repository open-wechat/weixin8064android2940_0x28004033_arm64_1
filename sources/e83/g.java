package e83;

import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f219764a;

    /* renamed from: b, reason: collision with root package name */
    public final int f219765b;

    /* renamed from: c, reason: collision with root package name */
    public final int f219766c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f219767d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f219768e;

    public g(int i16, int i17, int i18, boolean z16, boolean z17) {
        this.f219764a = i16;
        this.f219765b = i17;
        this.f219766c = i18;
        this.f219767d = z16;
        this.f219768e = z17;
    }

    public static g a(g gVar, int i16, int i17, int i18, boolean z16, boolean z17, int i19, Object obj) {
        if ((i19 & 1) != 0) {
            i16 = gVar.f219764a;
        }
        if ((i19 & 2) != 0) {
            i17 = gVar.f219765b;
        }
        int i26 = i17;
        if ((i19 & 4) != 0) {
            i18 = gVar.f219766c;
        }
        int i27 = i18;
        if ((i19 & 8) != 0) {
            z16 = gVar.f219767d;
        }
        boolean z18 = z16;
        if ((i19 & 16) != 0) {
            z17 = gVar.f219768e;
        }
        gVar.getClass();
        return new g(i16, i26, i27, z18, z17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f219764a == gVar.f219764a && this.f219765b == gVar.f219765b && this.f219766c == gVar.f219766c && this.f219767d == gVar.f219767d && this.f219768e == gVar.f219768e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f219764a) * 31) + Integer.hashCode(this.f219765b)) * 31) + Integer.hashCode(this.f219766c)) * 31) + Boolean.hashCode(this.f219767d)) * 31) + Boolean.hashCode(this.f219768e);
    }

    public String toString() {
        return "RenderInfo(width=" + this.f219764a + ", height=" + this.f219765b + ", rotate=" + this.f219766c + ", mirror=" + this.f219767d + ", centerCrop=" + this.f219768e + ')';
    }

    public /* synthetic */ g(int i16, int i17, int i18, boolean z16, boolean z17, int i19, i iVar) {
        this(i16, i17, i18, (i19 & 8) != 0 ? false : z16, (i19 & 16) != 0 ? true : z17);
    }
}
