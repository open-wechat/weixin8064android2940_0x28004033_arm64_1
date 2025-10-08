package com.tencent.magicar;

import android.content.Context;
import android.location.Criteria;
import android.location.GnssStatus;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;
import com.tencent.luggage.sdk.jsapi.component.service.o0;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.luggage.sdk.jsapi.component.service.z;
import com.tencent.mars.Mars;
import eg.b;
import eg.c;
import eg.f;
import eg.g;
import eg.h;
import eg.i;
import java.util.ArrayList;
import je0.a;

/* loaded from: classes8.dex */
public class MagicAR implements b {
    private byte _hellAccFlag_;
    private LocationListener locationListener;
    private LocationManager locationManager;
    private Context mContext;
    private c mDislayOrientationHelper;
    private long mInst;
    private i magicARCallback;
    private String providerName;
    private GnssStatus.Callback statusCallback;
    private String TAG = "MagicAR";
    private Handler mHandler = new Handler(Looper.getMainLooper());

    public MagicAR(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        c cVar = new c(applicationContext);
        this.mDislayOrientationHelper = cVar;
        cVar.f221181d.add(this);
        cVar.f221180c.enable();
        f.f221182a.loadLibrary("opencv_world");
        f.f221182a.loadLibrary(Mars.libMarsXlog);
        f.f221182a.loadLibrary("weslam");
        f.f221182a.loadLibrary("magicar");
        f.f221182a.loadLibrary("wevision2");
        nativeNotifyOrientationChanged(((WindowManager) this.mDislayOrientationHelper.f221178a.getSystemService("window")).getDefaultDisplay().getRotation());
        this.mInst = nativeCreate();
        createLocationLisenter(this.mContext);
    }

    private void createLocationLisenter(Context context) {
        this.locationManager = (LocationManager) context.getSystemService(oa.b.LOCATION);
        Criteria criteria = new Criteria();
        criteria.setAccuracy(1);
        criteria.setSpeedRequired(false);
        criteria.setAltitudeRequired(false);
        criteria.setBearingRequired(false);
        criteria.setCostAllowed(true);
        criteria.setPowerRequirement(1);
        this.providerName = this.locationManager.getBestProvider(criteria, true);
        nativePrintLog("provider name: " + this.providerName);
        this.statusCallback = new g(this);
        this.locationListener = new h(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void onGnssStatusChanged(long j16, int i16, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public native void onGpsLocationChanged(long j16, double d16, double d17, float f16, long j17, long j18, float f17, float f18, int i16);

    public void bindTo(long j16, long j17, long j18) {
        long j19 = this.mInst;
        if (j19 != 0) {
            nativeBindTo(j19, j16, j17, j18);
        }
    }

    public void destroy() {
        long j16 = this.mInst;
        if (j16 != 0) {
            nativeDestroy(j16);
        } else {
            this.mInst = 0L;
        }
        c cVar = this.mDislayOrientationHelper;
        ArrayList arrayList = cVar.f221181d;
        arrayList.remove(this);
        if (arrayList.size() == 0) {
            cVar.f221180c.disable();
        }
    }

    public String getLocalFilePath(String str) {
        String strO;
        if (this.magicARCallback == null) {
            return "";
        }
        z zVar = ((o0) getMagicARCallback()).f29013a;
        return (zVar.F() == null || ((x) zVar.F()).getFileSystem() == null || ((x) zVar.F()).getFileSystem().getAbsoluteFile(str) == null || (strO = ((x) zVar.F()).getFileSystem().getAbsoluteFile(str).o()) == null) ? "" : strO;
    }

    public i getMagicARCallback() {
        return this.magicARCallback;
    }

    public String getWAAppInfo_appId() {
        i iVar = this.magicARCallback;
        return iVar != null ? ((o0) iVar).f29013a.M() : "";
    }

    public boolean getWAAppInfo_isGame() {
        i iVar = this.magicARCallback;
        if (iVar == null) {
            return false;
        }
        z zVar = ((o0) iVar).f29013a;
        return (zVar.Q() == null || zVar.Q().a0() == null || !zVar.Q().a0().k()) ? false : true;
    }

    public String getWAAppInfo_path() {
        i iVar = this.magicARCallback;
        if (iVar == null) {
            return "";
        }
        z zVar = ((o0) iVar).f29013a;
        return (zVar.Q() == null || zVar.Q().d0() == null) ? "" : zVar.Q().d0().getCurrentUrl();
    }

    public native void nativeBindTo(long j16, long j17, long j18, long j19);

    public native long nativeCreate();

    public native void nativeDestroy(long j16);

    public native void nativeNotifyOrientationChanged(int i16);

    public native void nativePrintLog(String str);

    @Override // eg.b
    public void onDisplayOrientationChanged(int i16) {
        nativeNotifyOrientationChanged(i16);
    }

    public void setMagicARCallback(i iVar) {
        this.magicARCallback = iVar;
    }

    public void startLocationListen() {
        try {
            LocationManager locationManager = this.locationManager;
            LocationListener locationListener = this.locationListener;
            Looper mainLooper = Looper.getMainLooper();
            a aVar = new a();
            aVar.c(mainLooper);
            aVar.c(locationListener);
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar.c(Float.valueOf(0.0f));
            aVar.c(0L);
            aVar.c("gps");
            ie0.a.d(locationManager, aVar.b(), "com/tencent/magicar/MagicAR", "startLocationListen", "()V", "android/location/LocationManager_EXEC_", "requestLocationUpdates", "(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V");
            String str = (String) aVar.a(0);
            je0.c.f279565a.set(aVar);
            long jLongValue = ((Long) aVar.a(1)).longValue();
            a aVarA = je0.c.a();
            locationManager.requestLocationUpdates(str, jLongValue, ((Float) aVarA.a(2)).floatValue(), (LocationListener) aVarA.a(3), (Looper) aVarA.a(4));
            ie0.a.f(locationManager, "com/tencent/magicar/MagicAR", "startLocationListen", "()V", "android/location/LocationManager_EXEC_", "requestLocationUpdates", "(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V");
            this.locationManager.registerGnssStatusCallback(this.statusCallback, this.mHandler);
        } catch (SecurityException unused) {
        }
    }

    public void stopLocationListen() {
        this.locationManager.removeUpdates(this.locationListener);
    }
}
