package uw0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class m1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f376340d;

    public m1(p1 p1Var) {
        this.f376340d = p1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$showSample$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p1 p1Var = this.f376340d;
        if (p1Var.F) {
            p1Var.l(false, new l1(p1Var));
            p1Var.F = false;
        }
        ie0.a.h(this, "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$showSample$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
