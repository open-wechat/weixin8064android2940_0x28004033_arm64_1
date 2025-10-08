package cl3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerLoginAndRegUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerLoginAndRegUI f24895d;

    public n1(RepairerLoginAndRegUI repairerLoginAndRegUI) {
        this.f24895d = repairerLoginAndRegUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerLoginAndRegUI$onCreate$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RepairerLoginAndRegUI.g;
        RepairerLoginAndRegUI repairerLoginAndRegUI = this.f24895d;
        repairerLoginAndRegUI.getClass();
        Intent intent = new Intent();
        intent.setClassName(repairerLoginAndRegUI.getContext(), "com.tencent.mm.plugin.account.test.MMAccountTestComponentUI");
        j45.t.e(intent, true);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerLoginAndRegUI, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/RepairerLoginAndRegUI", "goToAccountUIShow", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        repairerLoginAndRegUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(repairerLoginAndRegUI, "com/tencent/mm/plugin/repairer/ui/RepairerLoginAndRegUI", "goToAccountUIShow", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerLoginAndRegUI$onCreate$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
