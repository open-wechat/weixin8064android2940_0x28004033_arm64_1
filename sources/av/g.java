package av;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;
import yt.w2;

@cv4.b
/* loaded from: classes6.dex */
public final class g extends bv4.w implements w2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f9415d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public String f9416e = "";

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f9417f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f9418g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public Set f9419h = new HashSet();

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f9420i = oh5.h.a(e.f9406d);

    public final String aa(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        kotlin.jvm.internal.o.d(bArrDigest);
        return ph5.z.V(bArrDigest, "", null, null, 0, null, d.f9401d, 30, null);
    }

    public final Bitmap da(Drawable drawable, int i16, int i17, int i18) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(drawable, "drawable");
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            kotlin.jvm.internal.o.f(bitmap, "getBitmap(...)");
            return bitmap;
        }
        Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.k(i16, i17, Bitmap.Config.ARGB_8888, false);
        Canvas canvas = new Canvas(bitmapK);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        com.tencent.mm.sdk.platformtools.x.D0(bitmapK);
        Bitmap bitmapL = com.tencent.mm.sdk.platformtools.x.l(bitmapK, i18);
        WeakHashMap weakHashMap = com.tencent.mm.sdk.platformtools.t.f182494a;
        kotlin.jvm.internal.o.f(bitmapL, "trace(...)");
        return bitmapL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03cc  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [double] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap fa(android.content.Context r34, android.graphics.Bitmap r35, bu0.h0 r36, java.lang.String r37) {
        /*
            Method dump skipped, instructions count: 1036
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: av.g.fa(android.content.Context, android.graphics.Bitmap, bu0.h0, java.lang.String):android.graphics.Bitmap");
    }
}
