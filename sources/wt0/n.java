package wt0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;

/* loaded from: classes8.dex */
public final class n implements v {

    /* renamed from: a, reason: collision with root package name */
    public final rj.j f417036a = new m(this, 31457280);

    public Bitmap a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        synchronized (this.f417036a) {
            Reference reference = (Reference) ((u2) this.f417036a).get(str);
            if (reference == null) {
                return null;
            }
            Bitmap bitmap = (Bitmap) reference.get();
            if (bitmap != null && !bitmap.isRecycled()) {
                return bitmap;
            }
            ((u2) this.f417036a).remove(str);
            return null;
        }
    }

    public void b(String str, Bitmap bitmap) {
        if (x8.K0(str) || bitmap == null) {
            return;
        }
        try {
            synchronized (this.f417036a) {
                ((u2) this.f417036a).put(str, new SoftReference(bitmap));
            }
        } catch (IllegalStateException unused) {
        }
    }
}
