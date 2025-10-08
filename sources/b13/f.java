package b13;

import android.os.Looper;
import com.tencent.mm.plugin.location.ui.MyLocationButton;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class f implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ MyLocationButton f11001d;

    public f(MyLocationButton myLocationButton) {
        this.f11001d = myLocationButton;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        if (!z16) {
            return false;
        }
        MyLocationButton myLocationButton = this.f11001d;
        myLocationButton.f135939f.setVisibility(8);
        myLocationButton.f135938e.setVisibility(0);
        c13.h hVar = myLocationButton.f135940g;
        if (hVar != null && myLocationButton.f135941h) {
            hVar.getIController().setCenter(f17, f16);
            if (myLocationButton.f135940g.getZoomLevel() < 15) {
                myLocationButton.f135940g.getIController().setZoom(15);
            }
        }
        new q3(Looper.getMainLooper()).post(new e(this));
        return false;
    }
}
