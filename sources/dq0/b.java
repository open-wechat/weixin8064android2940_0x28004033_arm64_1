package dq0;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f215420a;

    /* renamed from: b, reason: collision with root package name */
    public final String f215421b;

    /* renamed from: c, reason: collision with root package name */
    public final String f215422c;

    /* renamed from: d, reason: collision with root package name */
    public final String f215423d;

    /* renamed from: e, reason: collision with root package name */
    public final String f215424e;

    public b(String text, String materialID, String colorID, String fontName, String str) {
        o.g(text, "text");
        o.g(materialID, "materialID");
        o.g(colorID, "colorID");
        o.g(fontName, "fontName");
        this.f215420a = text;
        this.f215421b = materialID;
        this.f215422c = colorID;
        this.f215423d = fontName;
        this.f215424e = str;
    }

    public static b a(b bVar, String text, String str, String str2, String str3, String str4, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            text = bVar.f215420a;
        }
        if ((i16 & 2) != 0) {
            str = bVar.f215421b;
        }
        String materialID = str;
        if ((i16 & 4) != 0) {
            str2 = bVar.f215422c;
        }
        String colorID = str2;
        if ((i16 & 8) != 0) {
            str3 = bVar.f215423d;
        }
        String fontName = str3;
        if ((i16 & 16) != 0) {
            str4 = bVar.f215424e;
        }
        bVar.getClass();
        o.g(text, "text");
        o.g(materialID, "materialID");
        o.g(colorID, "colorID");
        o.g(fontName, "fontName");
        return new b(text, materialID, colorID, fontName, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f215420a, bVar.f215420a) && o.b(this.f215421b, bVar.f215421b) && o.b(this.f215422c, bVar.f215422c) && o.b(this.f215423d, bVar.f215423d) && o.b(this.f215424e, bVar.f215424e);
    }

    public int hashCode() {
        int iHashCode = ((((((this.f215420a.hashCode() * 31) + this.f215421b.hashCode()) * 31) + this.f215422c.hashCode()) * 31) + this.f215423d.hashCode()) * 31;
        String str = this.f215424e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TextData(text=" + this.f215420a + ", materialID=" + this.f215421b + ", colorID=" + this.f215422c + ", fontName=" + this.f215423d + ", animID=" + this.f215424e + ')';
    }
}
