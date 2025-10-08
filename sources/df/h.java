package df;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class h implements af.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f210881a;

    public h(b bVar) {
        this.f210881a = bVar;
    }

    @Override // af.s
    public void d(af.m mVar) {
        this.f210881a.x(mVar);
    }

    @Override // af.s
    public Bitmap g() {
        synchronized (this.f210881a) {
            if (!b.f210828x0) {
                return this.f210881a.X;
            }
            Bitmap bitmap = this.f210881a.X;
            if (bitmap == null || bitmap.isRecycled()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bitmap);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/luggage/xweb_ext/extendplugin/component/live/liveplayer/LivePlayerPluginHandler$15", "getSnapshotCached", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/luggage/xweb_ext/extendplugin/component/live/liveplayer/LivePlayerPluginHandler$15", "getSnapshotCached", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;");
            return bitmapCreateBitmap;
        }
    }
}
