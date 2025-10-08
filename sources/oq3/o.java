package oq3;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sight.decode.ui.SnsAdNativeLandingPagesVideoPlayerLoadingBar;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class o implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesVideoPlayerLoadingBar f321439d;

    public o(SnsAdNativeLandingPagesVideoPlayerLoadingBar snsAdNativeLandingPagesVideoPlayerLoadingBar) {
        this.f321439d = snsAdNativeLandingPagesVideoPlayerLoadingBar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sight/decode/ui/SnsAdNativeLandingPagesVideoPlayerLoadingBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        SnsAdNativeLandingPagesVideoPlayerLoadingBar snsAdNativeLandingPagesVideoPlayerLoadingBar = this.f321439d;
        if (action == 0) {
            m2.j("MicroMsg.SnsAdNativeLandingPagesVideoPlayerLoadingBar", "ontouch down", null);
            snsAdNativeLandingPagesVideoPlayerLoadingBar.f152748q = false;
            snsAdNativeLandingPagesVideoPlayerLoadingBar.f152749r = motionEvent.getX();
            e eVar = snsAdNativeLandingPagesVideoPlayerLoadingBar.f152738d;
            if (eVar != null) {
                eVar.b();
            }
        } else if (motionEvent.getAction() == 2) {
            float x16 = motionEvent.getX();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) snsAdNativeLandingPagesVideoPlayerLoadingBar.f152742h.getLayoutParams();
            layoutParams.leftMargin = SnsAdNativeLandingPagesVideoPlayerLoadingBar.b(snsAdNativeLandingPagesVideoPlayerLoadingBar, layoutParams.leftMargin + ((int) (x16 - snsAdNativeLandingPagesVideoPlayerLoadingBar.f152749r)));
            snsAdNativeLandingPagesVideoPlayerLoadingBar.f152742h.setLayoutParams(layoutParams);
            int currentTimeByBarPoint = snsAdNativeLandingPagesVideoPlayerLoadingBar.getCurrentTimeByBarPoint();
            if (snsAdNativeLandingPagesVideoPlayerLoadingBar.f152746o > 0) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) snsAdNativeLandingPagesVideoPlayerLoadingBar.f152740f.getLayoutParams();
                layoutParams2.width = (int) (((currentTimeByBarPoint * 1.0d) / snsAdNativeLandingPagesVideoPlayerLoadingBar.f152746o) * snsAdNativeLandingPagesVideoPlayerLoadingBar.getBarLen());
                snsAdNativeLandingPagesVideoPlayerLoadingBar.f152740f.setLayoutParams(layoutParams2);
            }
            snsAdNativeLandingPagesVideoPlayerLoadingBar.f152744m.setText(snsAdNativeLandingPagesVideoPlayerLoadingBar.f(currentTimeByBarPoint / 60) + ":" + snsAdNativeLandingPagesVideoPlayerLoadingBar.f(currentTimeByBarPoint % 60));
            snsAdNativeLandingPagesVideoPlayerLoadingBar.f152748q = true;
        } else if (snsAdNativeLandingPagesVideoPlayerLoadingBar.f152748q) {
            int currentTimeByBarPoint2 = snsAdNativeLandingPagesVideoPlayerLoadingBar.getCurrentTimeByBarPoint();
            if (snsAdNativeLandingPagesVideoPlayerLoadingBar.f152738d != null) {
                m2.j("MicroMsg.SnsAdNativeLandingPagesVideoPlayerLoadingBar", "current time : " + currentTimeByBarPoint2, null);
                snsAdNativeLandingPagesVideoPlayerLoadingBar.f152738d.a(currentTimeByBarPoint2);
            }
            snsAdNativeLandingPagesVideoPlayerLoadingBar.f152748q = false;
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/sight/decode/ui/SnsAdNativeLandingPagesVideoPlayerLoadingBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
