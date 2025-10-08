package h03;

import android.location.Location;
import com.tencent.mm.plugin.lite.map.LiteAppMapView;
import rd5.t0;

/* loaded from: classes11.dex */
public final class q implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppMapView f257260d;

    public q(LiteAppMapView liteAppMapView) {
        this.f257260d = liteAppMapView;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        if (!z16) {
            return false;
        }
        double d19 = f17;
        if (d19 == 0.0d) {
            if (((double) f16) == 0.0d) {
                return true;
            }
        }
        String str = "GPS";
        if (i16 != 0 && i16 == 1) {
            str = "NETWORK";
        }
        this.f257260d.D = new Location(str);
        Location location = this.f257260d.D;
        kotlin.jvm.internal.o.d(location);
        location.setLatitude(d19);
        Location location2 = this.f257260d.D;
        kotlin.jvm.internal.o.d(location2);
        location2.setLongitude(f16);
        Location location3 = this.f257260d.D;
        kotlin.jvm.internal.o.d(location3);
        location3.setSpeed((float) d16);
        LiteAppMapView liteAppMapView = this.f257260d;
        if (liteAppMapView.f135478h && !liteAppMapView.G) {
            ((t0) t0.f344539d).B(new p(this.f257260d));
        }
        return true;
    }
}
