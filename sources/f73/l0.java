package f73;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class l0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderStreamMonitorView f226447d;

    public l0(FinderStreamMonitorView finderStreamMonitorView) {
        this.f226447d = finderStreamMonitorView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/monitor/FinderStreamMonitorView$onAttach$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        FinderStreamMonitorView finderStreamMonitorView = this.f226447d;
        if (action == 0) {
            finderStreamMonitorView.f140674w.removeCallbacksAndMessages(null);
        } else if (motionEvent.getAction() == 1) {
            finderStreamMonitorView.f140674w.removeCallbacksAndMessages(null);
            finderStreamMonitorView.f140674w.postDelayed(new k0(finderStreamMonitorView), 3000L);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/monitor/FinderStreamMonitorView$onAttach$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
