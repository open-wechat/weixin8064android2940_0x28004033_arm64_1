package ie1;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mm.plugin.location_soso.api.SoSoMapView;
import com.tencent.tencentmap.mapsdk.map.Projection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import r51.v1;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final Marker f269476a;

    /* renamed from: b, reason: collision with root package name */
    public final SoSoMapView f269477b;

    /* renamed from: c, reason: collision with root package name */
    public AnimatorSet f269478c = new AnimatorSet();

    /* renamed from: d, reason: collision with root package name */
    public h f269479d = new h();

    public e(LinkedList linkedList, Marker marker, SoSoMapView soSoMapView) {
        this.f269476a = marker;
        this.f269477b = soSoMapView;
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            v1 v1Var = (v1) it.next();
            float f16 = v1Var.f342341e;
            if (f16 != 0.0f && v1Var.f342340d != 0.0d && v1Var.f342339c != 0.0d) {
                ValueAnimator valueAnimatorB = b(v1Var);
                ValueAnimator valueAnimatorA = a(v1Var);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(valueAnimatorA).with(valueAnimatorB);
                arrayList.add(animatorSet);
            } else if (f16 != 0.0f) {
                arrayList.add(a(v1Var));
            } else {
                arrayList.add(b(v1Var));
            }
        }
        this.f269478c.playSequentially(arrayList);
    }

    public ValueAnimator a(v1 v1Var) {
        Marker marker = this.f269476a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(marker.getRotation(), marker.getRotation() + v1Var.f342341e);
        valueAnimatorOfFloat.setDuration(v1Var.f342342f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new d(this));
        return valueAnimatorOfFloat;
    }

    public ValueAnimator b(v1 v1Var) {
        LatLng[] latLngArr = {new LatLng(v1Var.f342338b, v1Var.f342337a), new LatLng(v1Var.f342340d, v1Var.f342339c)};
        g gVarA = this.f269479d.a(latLngArr[0]);
        g gVarA2 = this.f269479d.a(latLngArr[1]);
        double[] dArr = new double[1];
        Projection projection = this.f269477b.getProjection();
        double d16 = 0.0d;
        int i16 = 0;
        while (i16 < 1) {
            int i17 = i16 + 1;
            double dDistanceBetween = projection.distanceBetween(latLngArr[i16], latLngArr[i17]);
            dArr[i16] = dDistanceBetween;
            d16 += dDistanceBetween;
            i16 = i17;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration((long) ((v1Var.f342342f * dArr[0]) / d16));
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setFloatValues((float) dArr[0]);
        valueAnimator.addUpdateListener(new c(this, gVarA, gVarA2, dArr));
        return valueAnimator;
    }
}
