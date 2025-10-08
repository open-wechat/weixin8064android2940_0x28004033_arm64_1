package fl3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDemoSelectContactUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerDemoSelectContactUI f231504d;

    public w0(RepairerDemoSelectContactUI repairerDemoSelectContactUI) {
        this.f231504d = repairerDemoSelectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d90.g1 g1Var = (d90.g1) bv4.n0.c(d90.g1.class);
        ph5.p0 p0Var = ph5.p0.f327427d;
        ((c90.v0) g1Var).getClass();
        RepairerDemoSelectContactUI activity = this.f231504d;
        kotlin.jvm.internal.o.g(activity, "activity");
        Intent intent = new Intent();
        intent.putExtra("titile", "");
        intent.putExtra("list_attr", 64);
        intent.putExtra("chatroomlist", ph5.n0.e0(p0Var, ",", null, null, 0, null, null, 62, null));
        intent.putExtra("already_select_contact", ph5.n0.e0(p0Var, ",", null, null, 0, null, null, 62, null));
        intent.putExtra("openMenuStyle", 11);
        intent.putExtra("key_canSelectOpenIM", true);
        intent.putExtra("showLabelWhenSearch", false);
        intent.putExtra("showContactScrollbar", false);
        d05.j0.a(intent, j35.n0.class);
        d05.j0.a(intent, j35.f.class);
        d05.j0.a(intent, j35.d0.class);
        d05.j0.a(intent, j35.t.class);
        d05.j0.a(intent, d35.j4.class);
        d05.j0.a(intent, j35.c.class);
        d05.j0.a(intent, d35.l3.class);
        d05.j0.a(intent, d35.w2.class);
        d05.j0.a(intent, d35.l2.class);
        j15.c cVar = new j15.c();
        cVar.f276078a.f276079a = activity.getContext();
        cVar.d(intent);
        cVar.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
        cVar.h(v0.f231497a);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
