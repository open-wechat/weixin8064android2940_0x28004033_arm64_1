package df;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;

/* loaded from: classes8.dex */
public class f implements TXLivePlayer.ITXSnapshotListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f210878a;

    public f(b bVar) {
        this.f210878a = bVar;
    }

    @Override // com.tencent.rtmp.TXLivePlayer.ITXSnapshotListener
    public void onSnapshot(Bitmap bitmap) {
        m2.j(this.f210878a.w(), "getSnapshotAsync, onSnapshot", null);
        af.m mVar = this.f210878a.W;
        if (mVar == null) {
            m2.s(this.f210878a.w(), "getSnapshotAsync, getSnapshotCallback is null", null);
            return;
        }
        if (b.f210828x0) {
            synchronized (this.f210878a) {
                if (this.f210878a.X != null && !this.f210878a.X.isRecycled()) {
                    this.f210878a.X.recycle();
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Matrix matrix = new Matrix();
                    matrix.setScale(0.5f, 0.5f);
                    b bVar = this.f210878a;
                    je0.a aVar = new je0.a();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    aVar.c(Boolean.FALSE);
                    aVar.c(matrix);
                    aVar.c(Integer.valueOf(height));
                    aVar.c(Integer.valueOf(width));
                    aVar.c(0);
                    aVar.c(0);
                    aVar.c(bitmap);
                    Object obj = new Object();
                    ie0.a.d(obj, aVar.b(), "com/tencent/luggage/xweb_ext/extendplugin/component/live/liveplayer/LivePlayerPluginHandler$13", "onSnapshot", "(Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/luggage/xweb_ext/extendplugin/component/live/liveplayer/LivePlayerPluginHandler$13", "onSnapshot", "(Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                    bVar.X = bitmapCreateBitmap;
                }
            }
            mVar.a(bitmap);
        } else {
            mVar.a(bitmap);
            if (this.f210878a.X != null && !this.f210878a.X.isRecycled()) {
                this.f210878a.X.recycle();
            }
            if (bitmap != null && !bitmap.isRecycled()) {
                int width2 = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                Matrix matrix2 = new Matrix();
                matrix2.setScale(0.5f, 0.5f);
                b bVar2 = this.f210878a;
                je0.a aVar2 = new je0.a();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                aVar2.c(Boolean.FALSE);
                aVar2.c(matrix2);
                aVar2.c(Integer.valueOf(height2));
                aVar2.c(Integer.valueOf(width2));
                aVar2.c(0);
                aVar2.c(0);
                aVar2.c(bitmap);
                Object obj2 = new Object();
                ie0.a.d(obj2, aVar2.b(), "com/tencent/luggage/xweb_ext/extendplugin/component/live/liveplayer/LivePlayerPluginHandler$13", "onSnapshot", "(Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) aVar2.a(0), ((Integer) aVar2.a(1)).intValue(), ((Integer) aVar2.a(2)).intValue(), ((Integer) aVar2.a(3)).intValue(), ((Integer) aVar2.a(4)).intValue(), (Matrix) aVar2.a(5), ((Boolean) aVar2.a(6)).booleanValue());
                ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/luggage/xweb_ext/extendplugin/component/live/liveplayer/LivePlayerPluginHandler$13", "onSnapshot", "(Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                bVar2.X = bitmapCreateBitmap2;
            }
        }
        this.f210878a.W = null;
    }
}
