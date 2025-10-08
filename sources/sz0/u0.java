package sz0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.import_old_account_contactsStruct;
import com.tencent.mm.plugin.account.friend.ui.RecoverAccountUI1;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class u0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecoverAccountUI1 f359775d;

    public u0(RecoverAccountUI1 recoverAccountUI1) {
        this.f359775d = recoverAccountUI1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/ui/RecoverAccountUI1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        import_old_account_contactsStruct import_old_account_contactsstruct = new import_old_account_contactsStruct();
        import_old_account_contactsstruct.f60210d = 3;
        import_old_account_contactsstruct.k();
        rg0.j1.d().g(new rz0.c1(this.f359775d.f68940f));
        RecoverAccountUI1 recoverAccountUI1 = this.f359775d;
        recoverAccountUI1.f68939e = tw4.e1.P(recoverAccountUI1, null, recoverAccountUI1.getString(R.string.vx), false, false, null);
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/ui/RecoverAccountUI1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
