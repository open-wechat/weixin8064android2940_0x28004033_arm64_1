package oz2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class o3 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactLabelSelectUI f323390d;

    public o3(ContactLabelSelectUI contactLabelSelectUI) {
        this.f323390d = contactLabelSelectUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelSelectUI$9", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            int rawX = (int) motionEvent.getRawX();
            ContactLabelSelectUI contactLabelSelectUI = this.f323390d;
            contactLabelSelectUI.P = rawX;
            contactLabelSelectUI.Q = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI$9", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
