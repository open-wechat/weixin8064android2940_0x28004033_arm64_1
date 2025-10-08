package bu0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* loaded from: classes7.dex */
public abstract class j1 {
    public static String a(String str, String str2) {
        if (str == null || !rg0.j1.b().m()) {
            return null;
        }
        String str3 = x2.Ka().g1(str).field_brandIconURL;
        return str3 != null ? str3 : str2;
    }

    public static Bitmap b(String str, float f16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapA;
        if (x8.K0(str) || !rg0.j1.u().l() || !rg0.j1.b().m()) {
            return null;
        }
        h1 h1VarTa = x2.Ta();
        h1VarTa.getClass();
        String str2 = String.format("%s%f", str, Float.valueOf(f16));
        HashMap map = (HashMap) h1VarTa.f17854c;
        if (map.containsKey(str2)) {
            bitmapA = (Bitmap) ((WeakReference) map.get(str2)).get();
            if (bitmapA == null || bitmapA.isRecycled()) {
                bitmapA = com.tencent.mm.sdk.platformtools.j.a(str, f16);
                map.remove(str2);
                map.put(str2, new WeakReference(bitmapA));
            }
        } else {
            bitmapA = com.tencent.mm.sdk.platformtools.j.a(str, f16);
            map.put(str2, new WeakReference(bitmapA));
        }
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = String.valueOf(bitmapA == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandLogic", "get verify user icon = %s, is null ? %s", objArr);
        return bitmapA;
    }
}
