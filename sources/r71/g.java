package r71;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import c71.i1;
import com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class g implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoPlayerSeekBar f342943d;

    public g(VideoPlayerSeekBar videoPlayerSeekBar) {
        this.f342943d = videoPlayerSeekBar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/video/progressbar/VideoPlayerSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        VideoPlayerSeekBar videoPlayerSeekBar = this.f342943d;
        if (action == 0) {
            m2.j("MicroMsg.Video.VideoPlayerSeekBar", "ontouch down", null);
            videoPlayerSeekBar.f78726s = false;
            videoPlayerSeekBar.f78727t = motionEvent.getX();
            i1 i1Var = videoPlayerSeekBar.f78714d;
            if (i1Var != null) {
                i1Var.b();
            }
        } else if (motionEvent.getAction() == 2) {
            float x16 = motionEvent.getX();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) videoPlayerSeekBar.f78718h.getLayoutParams();
            int iF = VideoPlayerSeekBar.f(videoPlayerSeekBar, layoutParams.leftMargin + ((int) (x16 - videoPlayerSeekBar.f78727t)), videoPlayerSeekBar.f78738y);
            layoutParams.leftMargin = iF;
            videoPlayerSeekBar.f78718h.setLayoutParams(layoutParams);
            int i16 = videoPlayerSeekBar.f78738y.value;
            if (videoPlayerSeekBar.f78722o > 0) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) videoPlayerSeekBar.f78716f.getLayoutParams();
                layoutParams2.width = iF;
                videoPlayerSeekBar.f78716f.setLayoutParams(layoutParams2);
            }
            videoPlayerSeekBar.f78720m.setText(videoPlayerSeekBar.c(i16 / 60) + ":" + videoPlayerSeekBar.c(i16 % 60));
            videoPlayerSeekBar.f78726s = true;
        } else {
            int i17 = videoPlayerSeekBar.f78723p;
            if (videoPlayerSeekBar.f78726s) {
                i17 = videoPlayerSeekBar.f78738y.value;
                videoPlayerSeekBar.f78723p = i17;
            }
            if (videoPlayerSeekBar.f78714d != null) {
                m2.j("MicroMsg.Video.VideoPlayerSeekBar", "current time : " + i17, null);
                videoPlayerSeekBar.f78714d.a(i17);
            }
            videoPlayerSeekBar.f78726s = false;
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/appbrand/jsapi/video/progressbar/VideoPlayerSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
