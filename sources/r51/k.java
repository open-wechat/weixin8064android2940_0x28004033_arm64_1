package r51;

import android.graphics.Color;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class k implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f342137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f342138e;

    public k(n1 n1Var, boolean z16, ImageView imageView) {
        this.f342137d = z16;
        this.f342138e = imageView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/DefaultTencentMapView$22", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (this.f342137d) {
            int action = motionEvent.getAction();
            ImageView imageView = this.f342138e;
            if (action == 0) {
                imageView.setColorFilter(Color.parseColor("#88888888"));
            } else if (action == 3 || action == 1) {
                imageView.clearColorFilter();
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/DefaultTencentMapView$22", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
