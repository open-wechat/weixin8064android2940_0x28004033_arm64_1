package s72;

import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class y0 implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f353491d;

    public y0(a1 a1Var) {
        this.f353491d = a1Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        c75.s0 s0Var = this.f353491d.f369882d.f369890i;
        View viewN = s0Var != null ? s0Var.n(R.id.dk3) : null;
        if (viewN == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertGuideBubbleController$showGuideBubble$bubble$1", "onDismiss", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewN.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertGuideBubbleController$showGuideBubble$bubble$1", "onDismiss", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
