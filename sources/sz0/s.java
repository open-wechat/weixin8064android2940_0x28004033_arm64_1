package sz0;

import com.tencent.mm.R;
import com.tencent.mm.plugin.account.friend.ui.FindMContactInviteUI;

/* loaded from: classes13.dex */
public class s implements rz0.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FindMContactInviteUI f359770a;

    public s(FindMContactInviteUI findMContactInviteUI) {
        this.f359770a = findMContactInviteUI;
    }

    @Override // rz0.k0
    public void notifyDataSetChanged() {
        FindMContactInviteUI findMContactInviteUI = this.f359770a;
        int i16 = findMContactInviteUI.f68913t;
        if (i16 != 2 && i16 == 1) {
            findMContactInviteUI.f68910q.setText(findMContactInviteUI.getString(R.string.cgh));
        } else {
            findMContactInviteUI.f68910q.setText(findMContactInviteUI.getString(R.string.cgg, Integer.valueOf(findMContactInviteUI.f68903g.getCount())));
        }
        if (findMContactInviteUI.f68903g.d()) {
            if (findMContactInviteUI.f68913t != 1 && findMContactInviteUI.f68910q.getVisibility() == 0 && findMContactInviteUI.f68909p != null) {
                findMContactInviteUI.f68910q.setVisibility(8);
                findMContactInviteUI.f68909p.setVisibility(0);
            }
        } else if (findMContactInviteUI.f68913t != 1 && findMContactInviteUI.f68910q.getVisibility() == 8 && findMContactInviteUI.f68909p != null) {
            findMContactInviteUI.f68910q.setVisibility(0);
            findMContactInviteUI.f68909p.setVisibility(8);
        }
        if (findMContactInviteUI.f68903g.c() <= 0 || findMContactInviteUI.f68913t == 1) {
            findMContactInviteUI.f68906m.setText(findMContactInviteUI.getResources().getQuantityString(R.plurals.f45644h, findMContactInviteUI.f68903g.getCount(), Integer.valueOf(findMContactInviteUI.f68903g.getCount())));
        } else {
            findMContactInviteUI.f68906m.setText(findMContactInviteUI.getResources().getQuantityString(R.plurals.f45643g, findMContactInviteUI.f68903g.c(), Integer.valueOf(findMContactInviteUI.f68903g.c())));
        }
    }
}
