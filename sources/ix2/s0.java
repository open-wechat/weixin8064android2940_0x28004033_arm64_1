package ix2;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;
import nt0.w1;

/* loaded from: classes7.dex */
public class s0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274965d;

    public s0(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274965d = groupSolitatireEditUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        GroupSolitatireEditUI groupSolitatireEditUI = this.f274965d;
        m2.j("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "send group solitaire(sending:%s)", Boolean.valueOf(groupSolitatireEditUI.P));
        if (groupSolitatireEditUI.P) {
            return true;
        }
        String str = groupSolitatireEditUI.E;
        String strS = w1.s();
        hx2.a aVar = groupSolitatireEditUI.C;
        rj.j jVar = gx2.g.f256781a;
        gx2.g.f(str, strS, aVar, kc.e(), true);
        if (groupSolitatireEditUI.C.P) {
            tw4.e1.z(groupSolitatireEditUI.getContext(), groupSolitatireEditUI.getString(R.string.fsv), "", groupSolitatireEditUI.getString(R.string.fsu), groupSolitatireEditUI.getString(R.string.fst), new q0(this), new r0(this));
        } else {
            GroupSolitatireEditUI.M6(groupSolitatireEditUI);
        }
        return true;
    }
}
