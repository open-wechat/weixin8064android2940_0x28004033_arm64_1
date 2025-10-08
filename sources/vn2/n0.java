package vn2;

import android.view.View;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LivePkCritDoingView f385063d;

    public n0(LivePkCritDoingView livePkCritDoingView) {
        this.f385063d = livePkCritDoingView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/crit/LivePkCritDoingView$setGiftPeopleCntTaskContent$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LivePkCritDoingView livePkCritDoingView = this.f385063d;
        View childAt = livePkCritDoingView.getContentLayoutOne().getChildAt(0);
        Object tag = childAt != null ? childAt.getTag() : null;
        String str = tag instanceof String ? (String) tag : null;
        if (str == null) {
            str = "";
        }
        di5.l lVar = livePkCritDoingView.f123996v;
        if (lVar != null) {
            lVar.invoke(str);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/crit/LivePkCritDoingView$setGiftPeopleCntTaskContent$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
