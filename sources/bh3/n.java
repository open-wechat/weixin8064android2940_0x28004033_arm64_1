package bh3;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class n implements View.OnTouchListener {
    public n(ComposeUI composeUI) {
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/ComposeUI$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        if ((action == 0 || action == 1) && !view.hasFocus()) {
            view.requestFocus();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/qqmail/ui/ComposeUI$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
