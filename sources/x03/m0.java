package x03;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

@cv4.b
/* loaded from: classes9.dex */
public class m0 extends bv4.w implements zq4.f {

    /* renamed from: d, reason: collision with root package name */
    public final rj.j f419255d = new mn0.h(20, m0.class);

    public synchronized void aa(String str) {
        for (String str2 : ((mn0.h) this.f419255d).l().keySet()) {
            if (str2.startsWith(str)) {
                ((mn0.h) this.f419255d).remove(str2);
            }
        }
    }

    public synchronized Bitmap da(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) ((mn0.h) this.f419255d).get(str);
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                return bitmap;
            }
        }
        return null;
    }

    public synchronized void fa(String str, Bitmap bitmap) {
        if (((mn0.h) this.f419255d).get(str) != null) {
            Bitmap bitmap2 = (Bitmap) ((mn0.h) this.f419255d).get(str);
            if (!bitmap2.isRecycled()) {
                m2.j("MicroMsg.TrackAvatarCacheService", "bitmap recycle %s", bitmap2.toString());
                bitmap2.recycle();
            }
            ((mn0.h) this.f419255d).remove(str);
        }
        ((mn0.h) this.f419255d).put(str, bitmap);
        ((on0.f) this.f419255d).size();
    }
}
