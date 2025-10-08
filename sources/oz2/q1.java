package oz2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class q1 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactLabelManagerUI f323407d;

    public q1(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323407d = contactLabelManagerUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelManagerUI$11", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            int rawX = (int) motionEvent.getRawX();
            ContactLabelManagerUI contactLabelManagerUI = this.f323407d;
            contactLabelManagerUI.M = rawX;
            contactLabelManagerUI.N = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI$11", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
