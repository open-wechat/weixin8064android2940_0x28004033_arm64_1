package o91;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c0 f317414d;

    public r(c0 c0Var) {
        this.f317414d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPagePhoneNumberManagerPresenterUIView$onCreateView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f317414d;
        c0Var.getOnDeny().invoke();
        c0Var.o(c0Var.f317378w);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPagePhoneNumberManagerPresenterUIView$onCreateView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
