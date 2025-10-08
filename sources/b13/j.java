package b13;

import android.os.Looper;
import com.tencent.mm.plugin.location.ui.NewMyLocationButton;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class j implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ NewMyLocationButton f11015d;

    public j(NewMyLocationButton newMyLocationButton) {
        this.f11015d = newMyLocationButton;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        if (!z16) {
            return false;
        }
        NewMyLocationButton newMyLocationButton = this.f11015d;
        newMyLocationButton.f135950f.setVisibility(8);
        newMyLocationButton.f135949e.setVisibility(0);
        c13.h hVar = newMyLocationButton.f135951g;
        if (hVar != null && newMyLocationButton.f135952h) {
            hVar.getIController().setCenter(f17, f16);
            if (newMyLocationButton.f135951g.getZoomLevel() < 15) {
                newMyLocationButton.f135951g.getIController().setZoom(15);
            }
        }
        new q3(Looper.getMainLooper()).post(new i(this));
        return false;
    }
}
