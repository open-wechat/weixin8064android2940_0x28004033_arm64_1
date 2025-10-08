package mf2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberQAVideoUI;

/* loaded from: classes7.dex */
public final class z implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberQAVideoUI f304833d;

    public z(FinderMemberQAVideoUI finderMemberQAVideoUI) {
        this.f304833d = finderMemberQAVideoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f304833d.finish();
        return true;
    }
}
