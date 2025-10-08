package r51;

import com.tencent.mapsdk.raster.model.Marker;

/* loaded from: classes11.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Marker f342090d;

    public c0(n1 n1Var, Marker marker) {
        this.f342090d = marker;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f342090d.showInfoWindow();
    }
}
