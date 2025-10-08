package v24;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;
import com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI;
import com.tencent.mm.ui.MMWizardActivity;
import dr.h0;
import java.util.ArrayList;
import java.util.Collections;
import rz0.p0;

/* loaded from: classes.dex */
public class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FMessageConversationUI f377968d;

    public q(FMessageConversationUI fMessageConversationUI) {
        this.f377968d = fMessageConversationUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h0 h0VarB = p0.b();
        h0 h0Var = h0.SUCC;
        FMessageConversationUI fMessageConversationUI = this.f377968d;
        if (h0VarB != h0Var) {
            Intent intent = new Intent(fMessageConversationUI.getContext(), (Class<?>) BindMContactIntroUI.class);
            intent.putExtra("key_upload_scene", 5);
            MMWizardActivity.O6(fMessageConversationUI.getContext(), intent);
        } else {
            FMessageConversationUI fMessageConversationUI2 = this.f377968d;
            Intent intent2 = new Intent(fMessageConversationUI.getContext(), (Class<?>) MobileFriendUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(fMessageConversationUI2, arrayList2.toArray(), "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            fMessageConversationUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(fMessageConversationUI2, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
