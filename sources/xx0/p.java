package xx0;

import android.view.View;
import java.util.ArrayList;
import ox0.c1;

/* loaded from: classes7.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f428192d;

    /* renamed from: e */
    public final /* synthetic */ int f428193e;

    public p(q qVar, int i16) {
        this.f428192d = qVar;
        this.f428193e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/openim/ui/OpenIMKefuConfirmFullUIModelImpl$showConfirmUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ox0.m mVar = this.f428192d.f428175e;
        if (mVar != null) {
            ((c1) mVar).c(this.f428193e);
        }
        ie0.a.h(this, "com/tencent/mm/openim/ui/OpenIMKefuConfirmFullUIModelImpl$showConfirmUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
