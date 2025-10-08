package w3;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes12.dex */
public abstract class r {
    public static int a(Context context, int i16, int i17) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i16, typedValue, true);
        return typedValue.resourceId != 0 ? i16 : i17;
    }

    public static boolean b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i16, boolean z16) {
        return !i(xmlPullParser, str) ? z16 : typedArray.getBoolean(i16, z16);
    }

    public static d c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i16, int i17) {
        d dVarA;
        if (i(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i16, typedValue);
            int i18 = typedValue.type;
            if (i18 >= 28 && i18 <= 31) {
                return new d(null, null, typedValue.data);
            }
            try {
                dVarA = d.a(typedArray.getResources(), typedArray.getResourceId(i16, 0), theme);
            } catch (Exception unused) {
                dVarA = null;
            }
            if (dVarA != null) {
                return dVarA;
            }
        }
        return new d(null, null, i17);
    }

    public static float d(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i16, float f16) {
        return !i(xmlPullParser, str) ? f16 : typedArray.getFloat(i16, f16);
    }

    public static int e(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i16, int i17) {
        return !i(xmlPullParser, str) ? i17 : typedArray.getInt(i16, i17);
    }

    public static int f(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i16, int i17) {
        return !i(xmlPullParser, str) ? i17 : typedArray.getResourceId(i16, i17);
    }

    public static String g(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i16) {
        if (i(xmlPullParser, str)) {
            return typedArray.getString(i16);
        }
        return null;
    }

    public static String h(TypedArray typedArray, int i16, int i17) {
        String string = typedArray.getString(i16);
        return string == null ? typedArray.getString(i17) : string;
    }

    public static boolean i(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static TypedArray j(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
