package oz2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactLabelUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d4 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelUI f323292d;

    public d4(ContactLabelUI contactLabelUI) {
        this.f323292d = contactLabelUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelUI$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 2) {
            this.f323292d.hideVKB();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/label/ui/ContactLabelUI$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
