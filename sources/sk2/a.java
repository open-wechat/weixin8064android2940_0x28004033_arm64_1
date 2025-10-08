package sk2;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f356936d;

    public a(e eVar) {
        this.f356936d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/share/FinderFirstFeedRecommendTipUIC$initContent$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f356936d;
        eVar.O3();
        RecyclerView recyclerView = eVar.f356981g;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                int iW = linearLayoutManager.w() + 1;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(iW));
                Collections.reverse(arrayList2);
                ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/share/FinderFirstFeedRecommendTipUIC", "onClickGuide", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
                recyclerView.b1(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/share/FinderFirstFeedRecommendTipUIC", "onClickGuide", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/share/FinderFirstFeedRecommendTipUIC$initContent$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
