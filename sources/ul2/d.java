package ul2;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f373987d;

    public d(n nVar) {
        this.f373987d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f373987d;
        ViewGroup viewGroup = nVar.f374002f;
        boolean z16 = false;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            z16 = true;
        }
        if (!z16) {
            int[] iArr = new int[2];
            ViewGroup viewGroup2 = nVar.f373998b;
            viewGroup2.getLocationInWindow(iArr);
            int measuredHeight = iArr[1] + viewGroup2.getMeasuredHeight();
            ViewGroup viewGroup3 = nVar.f374005i;
            ViewGroup.LayoutParams layoutParams = viewGroup3 != null ? viewGroup3.getLayoutParams() : null;
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = measuredHeight;
            if (viewGroup3 != null) {
                viewGroup3.post(new m(nVar));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
