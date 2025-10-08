package eg;

import android.location.GnssStatus;
import android.os.Build;
import com.tencent.magicar.MagicAR;

/* loaded from: classes8.dex */
public class g extends GnssStatus.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MagicAR f221183a;

    public g(MagicAR magicAR) {
        this.f221183a = magicAR;
    }

    @Override // android.location.GnssStatus.Callback
    public void onFirstFix(int i16) {
    }

    @Override // android.location.GnssStatus.Callback
    public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
        String unused = this.f221183a.TAG;
        gnssStatus.getSatelliteCount();
        int satelliteCount = gnssStatus.getSatelliteCount();
        float[] fArr = new float[satelliteCount];
        float[] fArr2 = new float[satelliteCount];
        float[] fArr3 = new float[satelliteCount];
        float[] fArr4 = new float[satelliteCount];
        int[] iArr = new int[satelliteCount];
        for (int i16 = 0; i16 < satelliteCount; i16++) {
            fArr[i16] = gnssStatus.getAzimuthDegrees(i16);
            fArr2[i16] = gnssStatus.getCn0DbHz(i16);
            if (Build.VERSION.SDK_INT >= 26) {
                fArr4[i16] = gnssStatus.getCarrierFrequencyHz(i16);
            }
            iArr[i16] = gnssStatus.getConstellationType(i16);
        }
        MagicAR magicAR = this.f221183a;
        magicAR.onGnssStatusChanged(magicAR.mInst, satelliteCount, fArr, fArr2, fArr3, fArr4, iArr);
    }

    @Override // android.location.GnssStatus.Callback
    public void onStarted() {
        MagicAR magicAR = this.f221183a;
        magicAR.nativePrintLog("on start.");
        String unused = magicAR.TAG;
    }

    @Override // android.location.GnssStatus.Callback
    public void onStopped() {
    }
}
