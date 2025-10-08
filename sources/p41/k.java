package p41;

import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCameraView f324158d;

    public k(AppBrandCameraView appBrandCameraView) {
        this.f324158d = appBrandCameraView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandCameraView appBrandCameraView = this.f324158d;
        if (appBrandCameraView.f75657n.equals("auto")) {
            appBrandCameraView.F.setFlashMode(3);
            return;
        }
        if (appBrandCameraView.f75657n.equals("torch")) {
            appBrandCameraView.F.setFlashMode(1);
            return;
        }
        if (!appBrandCameraView.f75657n.equals("on")) {
            if (appBrandCameraView.f75657n.equals("torch")) {
                appBrandCameraView.F.setFlashMode(1);
                return;
            } else {
                appBrandCameraView.F.setFlashMode(2);
                return;
            }
        }
        int i16 = appBrandCameraView.f75649J;
        if (i16 == 2 || i16 == 4 || !appBrandCameraView.f75657n.equals("on")) {
            appBrandCameraView.F.setFlashMode(1);
        } else {
            appBrandCameraView.F.setFlashMode(2);
        }
    }
}
