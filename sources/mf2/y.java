package mf2;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberQAVideoUI;
import tw4.e1;

/* loaded from: classes7.dex */
public final class y implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberQAVideoUI f304832d;

    public y(FinderMemberQAVideoUI finderMemberQAVideoUI) {
        this.f304832d = finderMemberQAVideoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderMemberQAVideoUI finderMemberQAVideoUI = this.f304832d;
        e1.n(finderMemberQAVideoUI, R.string.evb, R.string.yv, new w(finderMemberQAVideoUI), x.f304831d);
        return true;
    }
}
