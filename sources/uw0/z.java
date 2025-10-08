package uw0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c0 f376413d;

    public z(c0 c0Var) {
        this.f376413d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/msgsubscription/ui/SubscribeMsgForceNotifyGuideBottomDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f376413d.dismiss();
        ie0.a.h(this, "com/tencent/mm/msgsubscription/ui/SubscribeMsgForceNotifyGuideBottomDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
