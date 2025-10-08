package cl3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerLoginAndRegUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class v1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerLoginAndRegUI f24983d;

    public v1(RepairerLoginAndRegUI repairerLoginAndRegUI) {
        this.f24983d = repairerLoginAndRegUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerLoginAndRegUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RepairerLoginAndRegUI.g;
        RepairerLoginAndRegUI repairerLoginAndRegUI = this.f24983d;
        repairerLoginAndRegUI.getClass();
        Intent intent = new Intent();
        intent.setClassName(repairerLoginAndRegUI.getContext(), "com.tencent.mm.plugin.account.ui.LoginByMobileSendSmsUI");
        repairerLoginAndRegUI.getIntent().putExtra("from_mobile", repairerLoginAndRegUI.L6().f24872b);
        repairerLoginAndRegUI.getIntent().putExtra("switch_login_wx_id", repairerLoginAndRegUI.L6().f24881k);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerLoginAndRegUI, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/RepairerLoginAndRegUI", "goToVerifySms", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        repairerLoginAndRegUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(repairerLoginAndRegUI, "com/tencent/mm/plugin/repairer/ui/RepairerLoginAndRegUI", "goToVerifySms", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerLoginAndRegUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
