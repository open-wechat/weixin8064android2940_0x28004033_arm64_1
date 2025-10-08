package pl3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class v3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o4 f328324d;

    public v3(o4 o4Var) {
        this.f328324d = o4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerUicStateDemo$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o4 o4Var = this.f328324d;
        o4Var.f328274e++;
        ((kotlinx.coroutines.flow.h2) ((oh5.n) o4Var.f207368d).getValue()).e(o4Var);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerUicStateDemo$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
