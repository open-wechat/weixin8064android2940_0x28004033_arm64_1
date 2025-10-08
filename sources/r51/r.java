package r51;

import android.graphics.Bitmap;
import com.tencent.mapsdk.raster.model.Marker;

/* loaded from: classes11.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap[] f342303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f342304e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f342305f;

    public r(t tVar, Bitmap[] bitmapArr, int i16) {
        this.f342305f = tVar;
        this.f342303d = bitmapArr;
        this.f342304e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Marker marker;
        t tVar = this.f342305f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "realMarker setGifIcon markerId:%s", tVar.f342316b.f342324f);
        u uVar = tVar.f342316b;
        m1 m1VarZ = uVar.f342331p.z(uVar.f342324f);
        Marker marker2 = tVar.f342316b.f342325g;
        int i16 = this.f342304e;
        Bitmap[] bitmapArr = this.f342303d;
        if (marker2 != null) {
            marker2.setGifIcon(bitmapArr, true, i16);
        } else if (m1VarZ != null && (marker = m1VarZ.f342161c) != null && marker != null && i16 > 0) {
            marker.setGifIcon(bitmapArr, true, i16);
        }
        for (Bitmap bitmap : bitmapArr) {
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
    }
}
