package x3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public abstract class p {
    public p() {
        new ConcurrentHashMap();
    }

    public static Object e(Object[] objArr, int i16, o oVar) {
        int i17 = (i16 & 1) == 0 ? 400 : 700;
        boolean z16 = (i16 & 2) != 0;
        Object obj = null;
        int i18 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int iAbs = (Math.abs(oVar.a(obj2) - i17) * 2) + (oVar.b(obj2) == z16 ? 0 : 1);
            if (obj == null || i18 > iAbs) {
                obj = obj2;
                i18 = iAbs;
            }
        }
        return obj;
    }

    public abstract Typeface a(Context context, w3.g gVar, Resources resources, int i16);

    public abstract Typeface b(Context context, CancellationSignal cancellationSignal, d4.n[] nVarArr, int i16);

    public Typeface c(Context context, InputStream inputStream) {
        File fileD = r.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (r.c(fileD, inputStream)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i16, String str, int i17) {
        File fileD = r.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (r.b(fileD, resources, i16)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    public d4.n f(d4.n[] nVarArr, int i16) {
        return (d4.n) e(nVarArr, i16, new n(this));
    }
}
