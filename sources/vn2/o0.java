package vn2;

import android.view.View;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LivePkCritDoingView f385065d;

    public o0(LivePkCritDoingView livePkCritDoingView) {
        this.f385065d = livePkCritDoingView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/crit/LivePkCritDoingView$setPkValueTaskContent$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f385065d.f123996v;
        if (lVar != null) {
            lVar.invoke("");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/crit/LivePkCritDoingView$setPkValueTaskContent$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
