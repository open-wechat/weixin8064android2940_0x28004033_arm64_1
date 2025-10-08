package fi3;

import kotlin.jvm.internal.i;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f229597a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f229598b;

    /* renamed from: c, reason: collision with root package name */
    public int f229599c;

    /* renamed from: d, reason: collision with root package name */
    public int f229600d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f229601e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f229602f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f229603g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f229604h;

    /* renamed from: i, reason: collision with root package name */
    public int f229605i;

    public a(int i16, boolean z16, int i17, int i18, int i19, i iVar) {
        i16 = (i19 & 1) != 0 ? 2 : i16;
        z16 = (i19 & 2) != 0 ? true : z16;
        i17 = (i19 & 4) != 0 ? 0 : i17;
        i18 = (i19 & 8) != 0 ? 0 : i18;
        this.f229597a = i16;
        this.f229598b = z16;
        this.f229599c = i17;
        this.f229600d = i18;
        this.f229604h = true;
        this.f229605i = 10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f229597a == aVar.f229597a && this.f229598b == aVar.f229598b && this.f229599c == aVar.f229599c && this.f229600d == aVar.f229600d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f229597a) * 31) + Boolean.hashCode(this.f229598b)) * 31) + Integer.hashCode(this.f229599c)) * 31) + Integer.hashCode(this.f229600d);
    }

    public String toString() {
        return "StoryBasicConfig(repeatMD5=" + this.f229597a + ", showMusicIcon=" + this.f229598b + ", albumThumbHeight=" + this.f229599c + ", albumThumbWidth=" + this.f229600d + ')';
    }
}
