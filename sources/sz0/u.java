package sz0;

import android.view.View;
import com.tencent.mm.plugin.account.friend.ui.FindMContactInviteUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMContactInviteUI f359774d;

    public u(FindMContactInviteUI findMContactInviteUI) {
        this.f359774d = findMContactInviteUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/ui/FindMContactInviteUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FindMContactInviteUI findMContactInviteUI = this.f359774d;
        findMContactInviteUI.f68910q.setVisibility(0);
        findMContactInviteUI.f68909p.setVisibility(8);
        findMContactInviteUI.f68903g.f(false);
        findMContactInviteUI.f68903g.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/ui/FindMContactInviteUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
