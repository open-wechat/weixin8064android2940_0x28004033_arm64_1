package wd2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePostSelectContactUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x3 f391042d;

    public q3(x3 x3Var) {
        this.f391042d = x3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$showPurchaseView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x3 x3Var = this.f391042d;
        x3Var.getClass();
        Intent intent = new Intent(x3Var.getActivity(), (Class<?>) FinderLivePostSelectContactUI.class);
        intent.putExtra("KEY_PARAMS_WHITE_LIST", x3Var.f391176v1.toByteArray());
        x3Var.getActivity().startActivityForResult(intent, 3);
        x3Var.getActivity().overridePendingTransition(R.anim.e0, R.anim.p);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$showPurchaseView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
