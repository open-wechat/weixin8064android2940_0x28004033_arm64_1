package w3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes11.dex */
public abstract class q {

    /* renamed from: a */
    public static final ThreadLocal f388726a = new ThreadLocal();

    /* renamed from: b */
    public static final WeakHashMap f388727b = new WeakHashMap(0);

    /* renamed from: c */
    public static final Object f388728c = new Object();

    public static void a(Context context, int i16, p pVar, Handler handler) throws Resources.NotFoundException {
        pVar.getClass();
        if (context.isRestricted()) {
            pVar.a(-4, handler);
        } else {
            b(context, i16, new TypedValue(), 0, pVar, handler, false, false);
        }
    }

    public static Typeface b(Context context, int i16, TypedValue typedValue, int i17, p pVar, Handler handler, boolean z16, boolean z17) throws Resources.NotFoundException {
        Typeface typefaceD;
        Resources resources = context.getResources();
        resources.getValue(i16, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i16) + "\" (" + Integer.toHexString(i16) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (string.startsWith("res/")) {
            int i18 = typedValue.assetCookie;
            t0.g gVar = x3.h.f419676b;
            typefaceD = (Typeface) gVar.get(x3.h.b(resources, i16, string, i18, i17));
            if (typefaceD != null) {
                if (pVar != null) {
                    pVar.b(typefaceD, handler);
                }
            } else if (!z17) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        f fVarA = j.a(resources.getXml(i16), resources);
                        if (fVarA != null) {
                            typefaceD = x3.h.a(context, fVarA, resources, i16, string, typedValue.assetCookie, i17, pVar, handler, z16);
                        } else if (pVar != null) {
                            pVar.a(-3, handler);
                        }
                    } else {
                        int i19 = typedValue.assetCookie;
                        typefaceD = x3.h.f419675a.d(context, resources, i16, string, i17);
                        if (typefaceD != null) {
                            gVar.put(x3.h.b(resources, i16, string, i19, i17), typefaceD);
                        }
                        if (pVar != null) {
                            if (typefaceD != null) {
                                pVar.b(typefaceD, handler);
                            } else {
                                pVar.a(-3, handler);
                            }
                        }
                    }
                } catch (IOException | XmlPullParserException unused) {
                    if (pVar != null) {
                        pVar.a(-3, handler);
                    }
                }
            }
            if (typefaceD == null || pVar != null || z17) {
                return typefaceD;
            }
            throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i16) + " could not be retrieved.");
        }
        if (pVar != null) {
            pVar.a(-3, handler);
        }
        typefaceD = null;
        if (typefaceD == null) {
        }
        return typefaceD;
    }
}
