package mf2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberBanUI;

/* loaded from: classes2.dex */
public final class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberBanUI f304766d;

    public d(FinderMemberBanUI finderMemberBanUI) {
        this.f304766d = finderMemberBanUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f304766d.finish();
        return true;
    }
}
