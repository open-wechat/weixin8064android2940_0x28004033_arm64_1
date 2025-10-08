package cl3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerLoginAndRegUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class q1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerLoginAndRegUI f24931d;

    public q1(RepairerLoginAndRegUI repairerLoginAndRegUI) {
        this.f24931d = repairerLoginAndRegUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerLoginAndRegUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RepairerLoginAndRegUI.g;
        RepairerLoginAndRegUI repairerLoginAndRegUI = this.f24931d;
        repairerLoginAndRegUI.getClass();
        Intent intent = new Intent();
        intent.setClassName(repairerLoginAndRegUI.getContext(), "com.tencent.mm.plugin.account.ui.MobileLoginOrForceReg");
        intent.putExtra("ticket", "");
        intent.putExtra("moble", repairerLoginAndRegUI.L6().f24872b);
        intent.putExtra("regsession_id", "");
        intent.putExtra("reg_3d_app_ticket", "");
        intent.putExtra("reg_3d_app_type", "");
        intent.putExtra("next_controll", "");
        intent.putExtra(gl.d4.COL_USERNAME, repairerLoginAndRegUI.L6().f24878h);
        intent.putExtra("password", "");
        intent.putExtra("nickname", repairerLoginAndRegUI.L6().f24878h);
        intent.putExtra("avatar_url", repairerLoginAndRegUI.L6().f24877g);
        intent.putExtra("mobile_check_type", 0);
        intent.putExtra("kintent_nickname", true);
        intent.putExtra("kintent_hasavatar", repairerLoginAndRegUI.L6().f24878h);
        intent.putExtra("kintent_password", "");
        intent.putExtra("key_reg_style", repairerLoginAndRegUI.L6().f24880j);
        intent.putExtra("need_do_post_check", false);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerLoginAndRegUI, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/RepairerLoginAndRegUI", "goToOldPhoneReg", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        repairerLoginAndRegUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(repairerLoginAndRegUI, "com/tencent/mm/plugin/repairer/ui/RepairerLoginAndRegUI", "goToOldPhoneReg", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerLoginAndRegUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
