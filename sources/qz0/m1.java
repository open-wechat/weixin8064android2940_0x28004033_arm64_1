package qz0;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindMContactStatusUI;
import com.tencent.mm.plugin.account.bind.ui.BindMobilePolicyUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class m1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindMContactStatusUI f341070d;

    public m1(BindMContactStatusUI bindMContactStatusUI) {
        this.f341070d = bindMContactStatusUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMContactStatusUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindMobilePolicyUI.X6();
        BindMContactStatusUI bindMContactStatusUI = this.f341070d;
        Intent intent = bindMContactStatusUI.getIntent();
        int i16 = BindMContactStatusUI.f68750m;
        if (!intent.getBooleanExtra("intent_back_launcherui", false)) {
            bindMContactStatusUI.N6(1);
            ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMContactStatusUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            Intent intent2 = new Intent();
            intent2.addFlags(67108864);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.r(intent2, bindMContactStatusUI);
            ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMContactStatusUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
