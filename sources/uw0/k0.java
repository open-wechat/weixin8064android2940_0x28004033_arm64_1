package uw0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f376332d;

    public k0(p1 p1Var) {
        this.f376332d = p1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p1 p1Var = this.f376332d;
        p1Var.g(1);
        p1Var.dismiss();
        ie0.a.h(this, "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
