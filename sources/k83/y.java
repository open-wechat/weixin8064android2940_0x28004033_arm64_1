package k83;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f287680d;

    public y(a1 a1Var) {
        this.f287680d = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1 a1Var = this.f287680d;
        a1Var.f287284z = false;
        View viewFindViewById = a1Var.f287265d.findViewById(R.id.i2s);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic$handleBadNetworkLogic$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic$handleBadNetworkLogic$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = (TextView) a1Var.f287265d.findViewById(R.id.f43751p80);
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }
}
