package eg;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.tencent.magicar.MagicAR;

/* loaded from: classes8.dex */
public class h implements LocationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MagicAR f221184a;

    public h(MagicAR magicAR) {
        this.f221184a = magicAR;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        MagicAR magicAR = this.f221184a;
        String unused = magicAR.TAG;
        int i16 = location.getProvider().equals("network") ? 1 : location.getProvider().equals("gps") ? 0 : -1;
        MagicAR magicAR2 = this.f221184a;
        magicAR2.onGpsLocationChanged(magicAR2.mInst, location.getLatitude(), location.getLongitude(), location.getAccuracy(), location.getTime(), location.getElapsedRealtimeNanos(), location.getBearing(), location.getSpeed(), i16);
        String unused2 = magicAR.TAG;
        location.toString();
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        String unused = this.f221184a.TAG;
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        String unused = this.f221184a.TAG;
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i16, Bundle bundle) {
        String unused = this.f221184a.TAG;
    }
}
