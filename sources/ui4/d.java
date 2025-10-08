package ui4;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class d implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebSearchVideoPlayerSeekBar f373277d;

    public d(WebSearchVideoPlayerSeekBar webSearchVideoPlayerSeekBar) {
        this.f373277d = webSearchVideoPlayerSeekBar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/widget/WebSearchVideoPlayerSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        WebSearchVideoPlayerSeekBar webSearchVideoPlayerSeekBar = this.f373277d;
        if (action == 0) {
            m2.j("MicroMsg.WebSearch.WebSearchVideoPlayerSeekBar", "ontouch down", null);
            int i16 = WebSearchVideoPlayerSeekBar.D;
            webSearchVideoPlayerSeekBar.f152731s = false;
            webSearchVideoPlayerSeekBar.f171688y = motionEvent.getX();
            webSearchVideoPlayerSeekBar.f152732t = ((FrameLayout.LayoutParams) webSearchVideoPlayerSeekBar.f152723h.getLayoutParams()).leftMargin;
            oq3.e eVar = webSearchVideoPlayerSeekBar.f152719d;
            if (eVar != null) {
                eVar.b();
            }
        } else if (motionEvent.getAction() == 2) {
            float x16 = motionEvent.getX();
            m2.j("MicroMsg.WebSearch.WebSearchVideoPlayerSeekBar", "move dis %f ", Float.valueOf(x16 - webSearchVideoPlayerSeekBar.f171688y));
            webSearchVideoPlayerSeekBar.y((int) (webSearchVideoPlayerSeekBar.getCurProgressBarLen() + (x16 - webSearchVideoPlayerSeekBar.f171688y)));
            int curTimeByProgressBar = webSearchVideoPlayerSeekBar.getCurTimeByProgressBar();
            webSearchVideoPlayerSeekBar.f152725m.setText(webSearchVideoPlayerSeekBar.n(curTimeByProgressBar / 60) + ":" + webSearchVideoPlayerSeekBar.n(curTimeByProgressBar % 60));
            webSearchVideoPlayerSeekBar.f152731s = true;
            webSearchVideoPlayerSeekBar.getClass();
        } else {
            m2.j("MicroMsg.WebSearch.WebSearchVideoPlayerSeekBar", "ontouch up", null);
            int i17 = WebSearchVideoPlayerSeekBar.D;
            int curTimeByProgressBar2 = webSearchVideoPlayerSeekBar.f152728p;
            if (webSearchVideoPlayerSeekBar.f152731s) {
                curTimeByProgressBar2 = webSearchVideoPlayerSeekBar.getCurTimeByProgressBar();
                webSearchVideoPlayerSeekBar.f152728p = curTimeByProgressBar2;
            }
            if (webSearchVideoPlayerSeekBar.f152719d != null) {
                m2.j("MicroMsg.WebSearch.WebSearchVideoPlayerSeekBar", "current time : " + curTimeByProgressBar2, null);
                webSearchVideoPlayerSeekBar.f152719d.a(curTimeByProgressBar2);
            }
            webSearchVideoPlayerSeekBar.f152731s = false;
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/websearch/widget/WebSearchVideoPlayerSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
