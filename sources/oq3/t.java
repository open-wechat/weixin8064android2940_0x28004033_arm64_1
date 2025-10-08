package oq3;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.sight.decode.ui.VideoPlayView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class t implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ VideoPlayView f321447d;

    public t(VideoPlayView videoPlayView) {
        this.f321447d = videoPlayView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sight/decode/ui/VideoPlayView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 1) {
            VideoPlayView videoPlayView = this.f321447d;
            if (videoPlayView.f152768t.getVisibility() == 0) {
                videoPlayView.c();
            } else {
                videoPlayView.g();
            }
        } else {
            motionEvent.getAction();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
