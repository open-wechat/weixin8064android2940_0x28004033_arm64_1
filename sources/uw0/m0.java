package uw0;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f376338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f376339e;

    public m0(p1 p1Var, List list) {
        this.f376338d = p1Var;
        this.f376339e = list;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p1 p1Var = this.f376338d;
        p1Var.A.setChecked(!r0.isChecked());
        for (q0 q0Var : this.f376339e) {
            p1Var.A.isChecked();
            q0Var.getClass();
        }
        ie0.a.h(this, "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
