package ie1;

import com.tencent.mapsdk.raster.model.LatLng;

/* loaded from: classes11.dex */
public class h {
    public g a(LatLng latLng) {
        double longitude = (latLng.getLongitude() / 360.0d) + 0.5d;
        double dSin = Math.sin(Math.toRadians(latLng.getLatitude()));
        return new g(longitude * 4.007501668557849E7d, (((Math.log((dSin + 1.0d) / (1.0d - dSin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * 4.007501668557849E7d);
    }
}
