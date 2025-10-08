package f2;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.xmlpull.v1.XmlPullParser;
import w3.d;
import w3.r;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final XmlPullParser f225687a;

    /* renamed from: b, reason: collision with root package name */
    public int f225688b;

    public a(XmlPullParser xmlParser, int i16, int i17, i iVar) {
        i16 = (i17 & 2) != 0 ? 0 : i16;
        o.g(xmlParser, "xmlParser");
        this.f225687a = xmlParser;
        this.f225688b = i16;
    }

    public final d a(TypedArray typedArray, Resources.Theme theme, String attrName, int i16, int i17) {
        o.g(typedArray, "typedArray");
        o.g(attrName, "attrName");
        d dVarC = r.c(typedArray, this.f225687a, theme, attrName, i16, i17);
        f(typedArray.getChangingConfigurations());
        return dVarC;
    }

    public final float b(TypedArray typedArray, String attrName, int i16, float f16) {
        o.g(typedArray, "typedArray");
        o.g(attrName, "attrName");
        float fD = r.d(typedArray, this.f225687a, attrName, i16, f16);
        f(typedArray.getChangingConfigurations());
        return fD;
    }

    public final int c(TypedArray typedArray, String attrName, int i16, int i17) {
        o.g(typedArray, "typedArray");
        o.g(attrName, "attrName");
        int iE = r.e(typedArray, this.f225687a, attrName, i16, i17);
        f(typedArray.getChangingConfigurations());
        return iE;
    }

    public final String d(TypedArray typedArray, int i16) {
        o.g(typedArray, "typedArray");
        String string = typedArray.getString(i16);
        f(typedArray.getChangingConfigurations());
        return string;
    }

    public final TypedArray e(Resources res, Resources.Theme theme, AttributeSet set, int[] attrs) {
        o.g(res, "res");
        o.g(set, "set");
        o.g(attrs, "attrs");
        TypedArray typedArrayJ = r.j(res, theme, set, attrs);
        o.f(typedArrayJ, "obtainAttributes(\n      \u2026          attrs\n        )");
        f(typedArrayJ.getChangingConfigurations());
        return typedArrayJ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f225687a, aVar.f225687a) && this.f225688b == aVar.f225688b;
    }

    public final void f(int i16) {
        this.f225688b = i16 | this.f225688b;
    }

    public int hashCode() {
        return (this.f225687a.hashCode() * 31) + Integer.hashCode(this.f225688b);
    }

    public String toString() {
        return "AndroidVectorParser(xmlParser=" + this.f225687a + ", config=" + this.f225688b + ')';
    }
}
