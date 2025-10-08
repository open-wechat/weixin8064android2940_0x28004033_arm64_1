package eu0;

import android.view.View;
import bu0.v0;
import com.tencent.mm.modelbiz.ui.BizProfileCardFragment;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizProfileCardFragment f223968d;

    public b(BizProfileCardFragment bizProfileCardFragment) {
        this.f223968d = bizProfileCardFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/modelbiz/ui/BizProfileCardFragment$initProfileBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v0 v0Var = v0.f17957a;
        BizProfileCardFragment bizProfileCardFragment = this.f223968d;
        v0Var.c(bizProfileCardFragment.getActivity(), bizProfileCardFragment.f66750n.f203050f);
        ie0.a.h(this, "com/tencent/mm/modelbiz/ui/BizProfileCardFragment$initProfileBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
