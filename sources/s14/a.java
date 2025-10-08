package s14;

import java.util.HashSet;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f351439a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f351440b;

    /* renamed from: c, reason: collision with root package name */
    public final int f351441c;

    /* renamed from: d, reason: collision with root package name */
    public final int f351442d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f351443e;

    public a(int i16, boolean z16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        i16 = (i19 & 1) != 0 ? 2 : i16;
        z16 = (i19 & 2) != 0 ? true : z16;
        i17 = (i19 & 4) != 0 ? 0 : i17;
        i18 = (i19 & 8) != 0 ? 0 : i18;
        this.f351439a = i16;
        this.f351440b = z16;
        this.f351441c = i17;
        this.f351442d = i18;
        this.f351443e = new HashSet();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f351439a == aVar.f351439a && this.f351440b == aVar.f351440b && this.f351441c == aVar.f351441c && this.f351442d == aVar.f351442d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f351439a) * 31) + Boolean.hashCode(this.f351440b)) * 31) + Integer.hashCode(this.f351441c)) * 31) + Integer.hashCode(this.f351442d);
    }

    public String toString() {
        return "StoryBasicConfig(repeatMD5=" + this.f351439a + ", showMusicIcon=" + this.f351440b + ", albumThumbHeight=" + this.f351441c + ", albumThumbWidth=" + this.f351442d + ')';
    }
}
