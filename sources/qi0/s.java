package qi0;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f337226a;

    /* renamed from: b, reason: collision with root package name */
    public final int f337227b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f337228c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f337229d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f337230e;

    /* renamed from: f, reason: collision with root package name */
    public String f337231f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f337232g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f337233h;

    public s(boolean z16, int i16, boolean z17, boolean z18, boolean z19, String str, Bitmap bitmap, boolean z26, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 1) != 0 ? true : z16;
        i16 = (i17 & 2) != 0 ? -1 : i16;
        z17 = (i17 & 4) != 0 ? true : z17;
        z18 = (i17 & 8) != 0 ? true : z18;
        z19 = (i17 & 16) != 0 ? true : z19;
        str = (i17 & 32) != 0 ? null : str;
        bitmap = (i17 & 64) != 0 ? null : bitmap;
        z26 = (i17 & 128) != 0 ? false : z26;
        this.f337226a = z16;
        this.f337227b = i16;
        this.f337228c = z17;
        this.f337229d = z18;
        this.f337230e = z19;
        this.f337231f = str;
        this.f337232g = bitmap;
        this.f337233h = z26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f337226a == sVar.f337226a && this.f337227b == sVar.f337227b && this.f337228c == sVar.f337228c && this.f337229d == sVar.f337229d && this.f337230e == sVar.f337230e && kotlin.jvm.internal.o.b(this.f337231f, sVar.f337231f) && kotlin.jvm.internal.o.b(this.f337232g, sVar.f337232g) && this.f337233h == sVar.f337233h;
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.f337226a) * 31) + Integer.hashCode(this.f337227b)) * 31) + Boolean.hashCode(this.f337228c)) * 31) + Boolean.hashCode(this.f337229d)) * 31) + Boolean.hashCode(this.f337230e)) * 31;
        String str = this.f337231f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Bitmap bitmap = this.f337232g;
        return ((iHashCode2 + (bitmap != null ? bitmap.hashCode() : 0)) * 31) + Boolean.hashCode(this.f337233h);
    }

    public String toString() {
        return "MiniWindowInfo(isPlaying=" + this.f337226a + ", showBtnColor=" + this.f337227b + ", enablePlayButton=" + this.f337228c + ", showPlayButton=" + this.f337229d + ", showDeleteButton=" + this.f337230e + ", coverUrl=" + this.f337231f + ", bitmap=" + this.f337232g + ", isAudioOnlyMode=" + this.f337233h + ')';
    }
}
