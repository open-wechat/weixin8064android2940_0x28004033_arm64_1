package r51;

import android.graphics.Bitmap;
import com.tencent.mapsdk.raster.model.BitmapDescriptorFactory;

/* loaded from: classes11.dex */
public class f implements l21.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f342105a;

    public f(n1 n1Var) {
        this.f342105a = n1Var;
    }

    @Override // l21.b
    public void a(Bitmap bitmap) {
        if (bitmap == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "setMapLocMarkerIcon load bitmap is null", null);
            return;
        }
        n1 n1Var = this.f342105a;
        a3 a3Var = n1Var.Y;
        if (a3Var == null || a3Var.getRealMarker() == null) {
            return;
        }
        n1Var.Y.getRealMarker().setIcon(BitmapDescriptorFactory.fromBitmap(bitmap));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "setMapLocMarkerIcon success", null);
    }
}
