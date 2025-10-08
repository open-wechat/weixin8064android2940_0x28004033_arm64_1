package fl3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerConversationDemoUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerConversationDemoUI f231381d;

    public i0(RepairerConversationDemoUI repairerConversationDemoUI) {
        this.f231381d = repairerConversationDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerConversationDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerConversationDemoUI repairerConversationDemoUI = this.f231381d;
        Intent className = new Intent().setClassName((Context) this.f231381d, "com.tencent.mm.plugin.repairer.ui.demo.RepairerConversationDemoUI");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(className);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerConversationDemoUI, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/demo/RepairerConversationDemoUI$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        repairerConversationDemoUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(repairerConversationDemoUI, "com/tencent/mm/plugin/repairer/ui/demo/RepairerConversationDemoUI$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerConversationDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
