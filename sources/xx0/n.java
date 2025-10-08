package xx0;

import android.view.View;
import java.util.ArrayList;
import ox0.c1;

/* loaded from: classes7.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f428190d;

    public n(q qVar) {
        this.f428190d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/openim/ui/OpenIMKefuConfirmFullUIModelImpl$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ox0.m mVar = this.f428190d.f428175e;
        if (mVar != null) {
            ((c1) mVar).b();
        }
        ie0.a.h(this, "com/tencent/mm/openim/ui/OpenIMKefuConfirmFullUIModelImpl$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
