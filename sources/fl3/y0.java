package fl3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDemoSelectContactUI;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class y0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerDemoSelectContactUI f231525d;

    public y0(RepairerDemoSelectContactUI repairerDemoSelectContactUI) {
        this.f231525d = repairerDemoSelectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((c90.r0) ((d90.e1) bv4.n0.c(d90.e1.class))).getClass();
        RepairerDemoSelectContactUI activity = this.f231525d;
        kotlin.jvm.internal.o.g(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) MvvmContactListUI.class);
        intent.putExtra("titile", "\u9009\u62e9\u81ea\u52a8\u5907\u4efd\u7684\u804a\u5929");
        d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.h.class);
        d05.j0.a(intent, d35.j4.class);
        d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.r0.class);
        d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.d1.class);
        d05.j0.a(intent, d35.l3.class);
        d05.j0.a(intent, d35.w2.class);
        d05.j0.a(intent, d35.l2.class);
        d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.a0.class);
        d05.j0.a(intent, d35.j0.class);
        intent.putExtra("KEY_IS_ONLY_MULTI_SELECT_MODE", true);
        d05.j0.a(intent, f35.b.class);
        d05.j0.a(intent, d35.m0.class);
        RepairerDemoSelectContactUI repairerDemoSelectContactUI = this.f231525d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerDemoSelectContactUI, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        repairerDemoSelectContactUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(repairerDemoSelectContactUI, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
