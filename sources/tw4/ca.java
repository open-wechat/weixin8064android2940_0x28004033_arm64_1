package tw4;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.base.WxImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class ca implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ WxImageView f367596d;

    public ca(WxImageView wxImageView) {
        this.f367596d = wxImageView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/WxImageView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            nt0.i2 i2VarC = nt0.k2.d().c("basescanui@datacenter", true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxImageView", "WxImageView get touchCoordinate touch x: %s, y: %s", Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            Boolean bool = WxImageView.f186144y0;
            WxImageView wxImageView = this.f367596d;
            wxImageView.getClass();
            PointF pointFM = wxImageView.m(new PointF(rawX, rawY));
            if (pointFM != null) {
                i2VarC.i("key_basescanui_touch_normalize_x", Float.valueOf(pointFM.x));
                i2VarC.i("key_basescanui_touch_normalize_y", Float.valueOf(pointFM.y));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxImageView", "get touchCoordinate is invalid", null);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/base/WxImageView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
