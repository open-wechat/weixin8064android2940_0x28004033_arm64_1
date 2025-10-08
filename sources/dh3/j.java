package dh3;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.radar.ui.RadarMemberView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class j implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RadarMemberView f211537d;

    public j(RadarMemberView radarMemberView) {
        this.f211537d = radarMemberView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/radar/ui/RadarMemberView$initView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        RadarMemberView radarMemberView = this.f211537d;
        if (view != radarMemberView.getConfirmBtn() && motionEvent.getAction() == 1) {
            if (radarMemberView.getVisibility() == 0) {
                radarMemberView.c();
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/radar/ui/RadarMemberView$initView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
