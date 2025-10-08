package bh3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.plugin.qqmail.ui.MailAddrListUI;
import com.tencent.mm.ui.MMFragment;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComposeUI f16037d;

    public k0(ComposeUI composeUI) {
        this.f16037d = composeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/ComposeUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ComposeUI composeUI = this.f16037d;
        Intent intent = new Intent(composeUI, (Class<?>) MailAddrListUI.class);
        intent.putExtra("INIT_SELECTED_ADDRS_INTENT_EXTRA", composeUI.f145625m.getMailAddrStringArray());
        intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.f34702dd);
        intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.f34630bc);
        composeUI.startActivityForResult(intent, 1);
        composeUI.overridePendingTransition(R.anim.f34704df, R.anim.f34631bd);
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/ComposeUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
