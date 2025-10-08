package t7;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.SparseArray;
import com.github.henryye.nativeiv.bitmap.BitmapType;
import com.github.henryye.nativeiv.bitmap.IBitmap;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class l {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f361938f = new Object();

    /* renamed from: a, reason: collision with root package name */
    public BitmapType f361939a = null;

    /* renamed from: b, reason: collision with root package name */
    public IBitmap f361940b = new j();

    /* renamed from: c, reason: collision with root package name */
    public u7.d f361941c;

    /* renamed from: d, reason: collision with root package name */
    public final u7.a f361942d;

    /* renamed from: e, reason: collision with root package name */
    public final i f361943e;

    public l(i iVar, u7.a aVar) {
        this.f361943e = iVar;
        this.f361942d = aVar;
    }

    public v7.d a(InputStream inputStream) throws IOException {
        Map map = y7.c.f432687a;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (!inputStream.markSupported()) {
            inputStream = inputStream instanceof FileInputStream ? new y7.b((FileInputStream) inputStream) : new BufferedInputStream(inputStream);
        }
        inputStream.mark(8388608);
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(null);
        arrayList.add(inputStream);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/github/henryye/nativeiv/util/FormatUtil", "getImageInfo", "(Ljava/io/InputStream;)Lcom/github/henryye/nativeiv/bitmap/PictureInfo;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        ie0.a.e(obj, BitmapFactory.decodeStream((InputStream) arrayList.get(0), (Rect) arrayList.get(1), (BitmapFactory.Options) arrayList.get(2)), "com/github/henryye/nativeiv/util/FormatUtil", "getImageInfo", "(Ljava/io/InputStream;)Lcom/github/henryye/nativeiv/bitmap/PictureInfo;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        v7.c cVar = (v7.c) ((HashMap) y7.c.f432687a).get(options.outMimeType);
        v7.c cVar2 = v7.c.UNKNOWN;
        if (cVar == null) {
            cVar = cVar2;
        }
        try {
            inputStream.reset();
            cVar2 = cVar;
        } catch (IOException e16) {
            w7.g.c("Ni.FormatUtil", e16, "hy: the given stream is markable, but still reset error. should not forward", new Object[0]);
        }
        v7.d dVar = new v7.d();
        dVar.f379572a = cVar2;
        dVar.f379574c = options.outHeight;
        dVar.f379573b = options.outWidth;
        return dVar;
    }

    public void b(v7.b bVar) {
        IBitmap iBitmap;
        BitmapType bitmapType = BitmapType.Legacy;
        synchronized (f361938f) {
            if (this.f361940b.getType() == bitmapType && (iBitmap = this.f361940b) != null) {
                iBitmap.recycle();
            }
            i iVar = this.f361943e;
            int iHashCode = hashCode();
            SparseArray sparseArray = iVar.f361937b;
            Map map = (Map) sparseArray.get(iHashCode);
            if (map == null) {
                map = new HashMap(2);
            }
            map.put(bitmapType, bVar);
            sparseArray.append(iHashCode, map);
        }
    }
}
