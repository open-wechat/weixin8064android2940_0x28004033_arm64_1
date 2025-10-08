package bu0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public final List f17852a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final Map f17853b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Map f17854c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public m6 f17855d = null;

    public String a(String str) {
        if (!rg0.j1.b().m()) {
            return "";
        }
        return ((b1) ((e2) bv4.n0.c(e2.class))).aa() + "/brand_" + rj.k.g(str.getBytes());
    }

    public final void b(String str, Bitmap bitmap) {
        Map map = this.f17854c;
        Bitmap bitmapO0 = ((HashMap) map).containsKey(str) ? (Bitmap) ((WeakReference) ((HashMap) map).get(str)).get() : null;
        if (bitmapO0 == null || bitmapO0.isRecycled()) {
            try {
                bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(Bitmap.createScaledBitmap(bitmap, 128, 128, true), true, r1.getWidth() >> 1);
            } catch (OutOfMemoryError unused) {
                bitmapO0 = bitmap;
            }
            ((HashMap) map).remove(str);
            ((HashMap) map).put(str, new WeakReference(bitmapO0));
        }
        if (bitmapO0 == bitmap) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandLogic", "recycle bitmap:%s", bitmap.toString());
        bitmap.recycle();
    }
}
