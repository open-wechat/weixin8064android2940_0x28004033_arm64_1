package as2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyListUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ ForceNotifyListUI f8986d;

    public t(ForceNotifyListUI forceNotifyListUI) {
        this.f8986d = forceNotifyListUI;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$ForceNotifyViewHolder$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(event, "event");
        if (event.getAction() == 0) {
            ForceNotifyListUI forceNotifyListUI = this.f8986d;
            forceNotifyListUI.f129145n[0] = (int) event.getRawX();
            forceNotifyListUI.f129145n[1] = (int) event.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$ForceNotifyViewHolder$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
