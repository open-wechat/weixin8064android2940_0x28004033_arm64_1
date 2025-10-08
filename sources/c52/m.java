package c52;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f19646d;

    public m(v1 v1Var) {
        this.f19646d = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/logic/FinderNoInterestedLogic$showNotInterestedHalfOrJustNotInterested$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f19646d.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/logic/FinderNoInterestedLogic$showNotInterestedHalfOrJustNotInterested$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
