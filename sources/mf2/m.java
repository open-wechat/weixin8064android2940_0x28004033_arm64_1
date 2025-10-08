package mf2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberFanListUI;

/* loaded from: classes2.dex */
public final class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberFanListUI f304811d;

    public m(FinderMemberFanListUI finderMemberFanListUI) {
        this.f304811d = finderMemberFanListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f304811d.finish();
        return true;
    }
}
