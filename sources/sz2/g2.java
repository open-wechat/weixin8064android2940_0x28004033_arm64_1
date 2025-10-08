package sz2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f359868d;

    public g2(n2 n2Var) {
        this.f359868d = n2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/uic/SelectLabelFooterViewUIC$initFooterView$2$view$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n2.J3(this.f359868d);
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/uic/SelectLabelFooterViewUIC$initFooterView$2$view$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
