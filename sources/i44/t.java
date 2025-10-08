package i44;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f266839d;

    /* renamed from: e */
    public final /* synthetic */ b0 f266840e;

    public t(b0 b0Var, ArrayList arrayList) {
        this.f266840e = b0Var;
        this.f266839d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this;
        ArrayList arrayList = tVar.f266839d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            b0 b0Var = tVar.f266840e;
            if (!zHasNext) {
                arrayList.clear();
                b0Var.f266752l.remove(arrayList);
                return;
            }
            h3 h3Var = (h3) it.next();
            b0Var.getClass();
            View view = h3Var.itemView;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            b0Var.f266755o.add(h3Var);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppItemAnimator", "animateAddImpl", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppItemAnimator", "animateAddImpl", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewPropertyAnimatorAnimate.scaleX(1.0f).scaleY(1.0f).setDuration(b0Var.f7809c).setListener(new v(b0Var, h3Var, view, viewPropertyAnimatorAnimate)).start();
            tVar = this;
        }
    }
}
