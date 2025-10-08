package b13;

import com.tencent.mapsdk.raster.model.Circle;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mm.plugin.location.ui.MyPoiPoint;

/* loaded from: classes11.dex */
public class g implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ MyPoiPoint f11003d;

    public g(MyPoiPoint myPoiPoint) {
        this.f11003d = myPoiPoint;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        if (!z16) {
            return false;
        }
        MyPoiPoint myPoiPoint = this.f11003d;
        c13.h hVar = myPoiPoint.f135943d;
        if (hVar != null) {
            Circle circle = myPoiPoint.f135946g;
            if (circle != null) {
                circle.setCenter(new LatLng(f17, f16));
                myPoiPoint.f135946g.setRadius(d17);
            } else {
                myPoiPoint.f135946g = hVar.drawAccuracyCircle(f17, f16, d17);
            }
            MyPoiPoint myPoiPoint2 = this.f11003d;
            if (myPoiPoint2.f135945f) {
                myPoiPoint2.f135943d.updateLocaitonPinLayout(myPoiPoint2, f17, f16);
            } else {
                myPoiPoint2.f135945f = true;
                myPoiPoint2.f135943d.addPinView(myPoiPoint2, f17, f16);
            }
        }
        return true;
    }
}
