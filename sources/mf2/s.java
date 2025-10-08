package mf2;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberPreviewUI;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes.dex */
public final class s implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberPreviewUI f304824d;

    public s(FinderMemberPreviewUI finderMemberPreviewUI) {
        this.f304824d = finderMemberPreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderMemberPreviewUI finderMemberPreviewUI = this.f304824d;
        i1 i1Var = new i1((Context) finderMemberPreviewUI.getContext(), 1, false);
        i1Var.f198461i = q.f304820d;
        i1Var.f198469q = new r(finderMemberPreviewUI);
        i1Var.u();
        return true;
    }
}
