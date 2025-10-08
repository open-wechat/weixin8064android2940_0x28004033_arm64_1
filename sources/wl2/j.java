package wl2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f393417d;

    public j(o oVar) {
        this.f393417d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f393417d;
        m2.j(oVar.f393426e, "click reason 2", null);
        ViewGroup viewGroup = oVar.f393427f;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        View view2 = oVar.f393428g;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget", "showFeedBackFrameTwo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget", "showFeedBackFrameTwo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = oVar.f393429h;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget", "showFeedBackFrameTwo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget", "showFeedBackFrameTwo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        oVar.f393430i = -1;
        View viewFindViewById = view3 != null ? view3.findViewById(R.id.dz6) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            View view4 = viewFindViewById;
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget", "showFeedBackFrameTwo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget", "showFeedBackFrameTwo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Iterator it = oVar.f393431j.iterator();
        while (it.hasNext()) {
            oh5.l lVar = (oh5.l) it.next();
            TextView textView = (TextView) lVar.f319907d;
            if (textView != null) {
                textView.setTextColor(oVar.f393422a.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            }
            View view5 = (View) lVar.f319908e;
            if (view5 != null) {
                view5.setBackgroundResource(R.drawable.vn);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
