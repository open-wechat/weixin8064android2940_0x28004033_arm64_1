package qe1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Collections;
import rd5.t0;

/* loaded from: classes8.dex */
public class v extends y {
    public static Bitmap c(v vVar, String str) {
        vVar.getClass();
        byte[] bArrDecode = Base64.decode(str, 0);
        int length = bArrDecode.length;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(length));
        arrayList.add(0);
        arrayList.add(bArrDecode);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/tabbar/Base64IconLoader", "base64ToBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
        ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/appbrand/widget/tabbar/Base64IconLoader", "base64ToBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        if (bitmapDecodeByteArray == null) {
            vVar.f336067c.a("Failed to load icon via base64 icon", vVar);
        }
        return bitmapDecodeByteArray;
    }

    @Override // qe1.y
    public void b() {
        if (this.f336065a == null) {
            this.f336067c.a("Failed to load icon via base64 icon", this);
            return;
        }
        ((t0) t0.f344539d).g(new u(this));
    }
}
