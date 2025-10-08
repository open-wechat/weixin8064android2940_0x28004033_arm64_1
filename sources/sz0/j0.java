package sz0;

import android.view.View;
import com.tencent.mm.autogen.events.QMessageOperationEvent;
import com.tencent.mm.plugin.account.friend.ui.InviteFriendUI;
import dl.bp;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InviteFriendUI f359743d;

    public j0(InviteFriendUI inviteFriendUI) {
        this.f359743d = inviteFriendUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/ui/InviteFriendUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        QMessageOperationEvent qMessageOperationEvent = new QMessageOperationEvent();
        bp bpVar = qMessageOperationEvent.f51980g;
        bpVar.getClass();
        InviteFriendUI inviteFriendUI = this.f359743d;
        String str = inviteFriendUI.f68920f;
        bpVar.getClass();
        String str2 = inviteFriendUI.f68921g;
        bpVar.getClass();
        qMessageOperationEvent.e();
        qMessageOperationEvent.f51981h.getClass();
        inviteFriendUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/ui/InviteFriendUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
