package oz2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class e0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactEditLabel f323297d;

    public e0(ContactEditLabel contactEditLabel) {
        this.f323297d = contactEditLabel;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactEditLabel$bindUIAndSetListener$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(event, "event");
        if (event.getAction() == 0) {
            ContactEditLabel contactEditLabel = this.f323297d;
            contactEditLabel.hideVKB();
            contactEditLabel.C = (int) event.getRawX();
            contactEditLabel.D = (int) event.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/label/ui/ContactEditLabel$bindUIAndSetListener$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
