package y62;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.py1;

/* loaded from: classes.dex */
public final class wa implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ za f432058d;

    public wa(za zaVar) {
        this.f432058d = zaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController$initView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        za zaVar = this.f432058d;
        Integer num = zaVar.f432324u;
        if (num != null) {
            py1 py1VarA = py1.a(num.intValue());
            kotlin.jvm.internal.o.f(py1VarA, "forNumber(...)");
            View viewN3 = zaVar.N3(py1VarA);
            if (viewN3 != null && viewN3.hasOnClickListeners()) {
                viewN3.performClick();
            } else {
                Object parent = viewN3 != null ? viewN3.getParent() : null;
                View view2 = parent instanceof View ? (View) parent : null;
                if (view2 != null && view2.hasOnClickListeners()) {
                    Object parent2 = viewN3.getParent();
                    View view3 = parent2 instanceof View ? (View) parent2 : null;
                    if (view3 != null) {
                        view3.performClick();
                    }
                }
            }
        }
        ta.f431769x.a(zaVar.getStore().getLiveRoomData(), 2, 6, zaVar.f432325v, zaVar.f432324u);
        View view4 = zaVar.f432318o;
        if (view4 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController$initView$2$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController$initView$2$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController$initView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
