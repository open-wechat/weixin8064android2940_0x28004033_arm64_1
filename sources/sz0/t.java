package sz0;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.account.friend.ui.FindMContactInviteUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMContactInviteUI f359772d;

    public t(FindMContactInviteUI findMContactInviteUI) {
        this.f359772d = findMContactInviteUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/ui/FindMContactInviteUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        FindMContactInviteUI findMContactInviteUI = this.f359772d;
        sb6.append(findMContactInviteUI.getClass().getName());
        sb6.append(",R300_400_AddAllButton,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R300_300_AddAllButton"));
        sb6.append(",3");
        l01.a.b(10645, sb6.toString());
        int i16 = findMContactInviteUI.f68913t;
        if (i16 == 2) {
            findMContactInviteUI.f68903g.f(true);
            findMContactInviteUI.f68903g.notifyDataSetChanged();
            findMContactInviteUI.f68910q.setVisibility(8);
            TextView textView = findMContactInviteUI.f68909p;
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else if (i16 == 1) {
            findMContactInviteUI.f68903g.f(true);
            findMContactInviteUI.f68903g.notifyDataSetChanged();
            FindMContactInviteUI.Q6(findMContactInviteUI);
        } else {
            findMContactInviteUI.f68903g.f(true);
            findMContactInviteUI.f68903g.notifyDataSetChanged();
            findMContactInviteUI.f68910q.setVisibility(8);
            TextView textView2 = findMContactInviteUI.f68909p;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/ui/FindMContactInviteUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
