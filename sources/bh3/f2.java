package bh3;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.qqmail.ui.MailAddrsViewControl;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class f2 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f15988d;

    public f2(g2 g2Var) {
        this.f15988d = g2Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl$2$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        g2 g2Var = this.f15988d;
        View view2 = g2Var.f16003e.f145675n;
        if (view2 != null && view2 != view && view2.isSelected()) {
            g2Var.f16003e.f145675n.setSelected(false);
            g2Var.f16003e.f145675n = null;
        }
        MailAddrsViewControl mailAddrsViewControl = g2Var.f16003e;
        mailAddrsViewControl.f145675n = view;
        if (mailAddrsViewControl.f145670f != null && motionEvent.getAction() == 0) {
            g2Var.f16002d.setSelected(!r12.isSelected());
            g2Var.f16003e.f145670f.setVisibility(0);
            g2Var.f16003e.f145670f.requestFocus();
            ((InputMethodManager) g2Var.f16003e.getContext().getSystemService("input_method")).toggleSoftInput(0, 1);
        }
        GestureDetector gestureDetector = g2Var.f16003e.f145674m;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(motionEvent);
        Collections.reverse(arrayList2);
        ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl$2$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl$2$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl$2$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent;
    }
}
