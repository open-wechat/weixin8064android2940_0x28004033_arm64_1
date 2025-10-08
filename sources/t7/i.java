package t7;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.github.henryye.nativeiv.bitmap.BitmapType;
import com.github.henryye.nativeiv.bitmap.IBitmap;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final Map f361936a;

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f361937b;

    public i() {
        HashMap map = new HashMap(3);
        this.f361936a = map;
        this.f361937b = new SparseArray();
        map.put(BitmapType.Native, new f(this));
        map.put(BitmapType.Legacy, new g(this));
        map.put(BitmapType.Undefined, new h(this));
    }

    public final IBitmap a(InputStream inputStream, Bitmap.Config config, v7.c cVar, Map map) {
        BitmapType bitmapType = BitmapType.Native;
        if (((v7.b) map.get(bitmapType)).a(inputStream, config, cVar)) {
            return ((v7.b) map.get(bitmapType)).b();
        }
        BitmapType bitmapType2 = BitmapType.Legacy;
        return ((v7.b) map.get(bitmapType2)).a(inputStream, config, cVar) ? ((v7.b) map.get(bitmapType2)).b() : ((v7.b) map.get(BitmapType.Undefined)).b();
    }
}
