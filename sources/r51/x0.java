package r51;

import android.graphics.Bitmap;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class x0 implements l21.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f342357a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GroundOverlay f342358b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f342359c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f342360d;

    public x0(n1 n1Var, String str, GroundOverlay groundOverlay, int i16) {
        this.f342360d = n1Var;
        this.f342357a = str;
        this.f342358b = groundOverlay;
        this.f342359c = i16;
    }

    @Override // l21.c
    public void a(InputStream inputStream) {
        String str = this.f342357a;
        if (inputStream == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "updateGroundOverlay, openRead failed, url=%s", str);
            return;
        }
        Bitmap bitmapI = n1.i(this.f342360d, inputStream, str, 4000000);
        wm5.d.a(inputStream);
        if (bitmapI == null || bitmapI.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "updateGroundOverlay decode bitmap fail", null);
            return;
        }
        this.f342358b.setBitmap(BitmapDescriptorFactory.fromBitmap(bitmapI));
        bitmapI.recycle();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "updateGroundOverlay success id:%d", Integer.valueOf(this.f342359c));
    }
}
