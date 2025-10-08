package r51;

import android.graphics.Bitmap;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlayOptions;
import java.io.InputStream;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class w0 implements l21.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f342350a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GroundOverlayOptions f342351b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f342352c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f342353d;

    public w0(n1 n1Var, String str, GroundOverlayOptions groundOverlayOptions, int i16) {
        this.f342353d = n1Var;
        this.f342350a = str;
        this.f342351b = groundOverlayOptions;
        this.f342352c = i16;
    }

    @Override // l21.c
    public void a(InputStream inputStream) {
        String str = this.f342350a;
        if (inputStream == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "addGroundOverlay, openRead failed, url=%s", str);
            return;
        }
        n1 n1Var = this.f342353d;
        Bitmap bitmapI = n1.i(n1Var, inputStream, str, 4000000);
        wm5.d.a(inputStream);
        if (bitmapI == null || bitmapI.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "groundOverlay decode bitmap fail", null);
            return;
        }
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(bitmapI);
        GroundOverlayOptions groundOverlayOptions = this.f342351b;
        groundOverlayOptions.bitmap(bitmapDescriptorFromBitmap);
        bitmapI.recycle();
        GroundOverlay groundOverlayAddGroundOverlay = n1Var.f342200e.getMap().addGroundOverlay(groundOverlayOptions);
        if (groundOverlayAddGroundOverlay == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "addGroundOverlay fail, groundOverlay is null", null);
            return;
        }
        HashMap map = n1Var.f342221o0;
        StringBuilder sb6 = new StringBuilder("");
        int i16 = this.f342352c;
        sb6.append(i16);
        map.put(sb6.toString(), groundOverlayAddGroundOverlay);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "addGroundOverlay success id:%d", Integer.valueOf(i16));
    }
}
