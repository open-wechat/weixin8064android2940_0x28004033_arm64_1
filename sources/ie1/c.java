package ie1;

import android.animation.ValueAnimator;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.Marker;

/* loaded from: classes11.dex */
public class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ g f269471d;

    /* renamed from: e */
    public final /* synthetic */ g f269472e;

    /* renamed from: f */
    public final /* synthetic */ double[] f269473f;

    /* renamed from: g */
    public final /* synthetic */ e f269474g;

    public c(e eVar, g gVar, g gVar2, double[] dArr) {
        this.f269474g = eVar;
        this.f269471d = gVar;
        this.f269472e = gVar2;
        this.f269473f = dArr;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) throws NumberFormatException {
        g gVar = this.f269471d;
        g gVar2 = this.f269472e;
        if (gVar.equals(gVar2)) {
            return;
        }
        double d16 = Double.parseDouble(String.valueOf(valueAnimator.getAnimatedValue()));
        double d17 = gVar.f269491a;
        double d18 = (gVar2.f269491a - d17) * d16;
        double d19 = this.f269473f[0];
        double d26 = d17 + (d18 / d19);
        double d27 = gVar.f269492b;
        double d28 = d27 + (((gVar2.f269492b - d27) * d16) / d19);
        e eVar = this.f269474g;
        Marker marker = eVar.f269476a;
        eVar.f269479d.getClass();
        marker.setPosition(new LatLng(90.0d - Math.toDegrees(Math.atan(Math.exp(((-(0.5d - (d28 / 4.007501668557849E7d))) * 2.0d) * 3.141592653589793d)) * 2.0d), ((d26 / 4.007501668557849E7d) - 0.5d) * 360.0d));
    }
}
