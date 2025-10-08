package i52;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment;
import qo4.w1;
import tw4.h4;
import tw4.t4;

/* loaded from: classes2.dex */
public final class l implements t4 {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentShareDialogFragment f267083d;

    /* renamed from: e */
    public final /* synthetic */ View f267084e;

    public l(FinderCommentShareDialogFragment finderCommentShareDialogFragment, View view) {
        this.f267083d = finderCommentShareDialogFragment;
        this.f267084e = view;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        FinderCommentShareDialogFragment finderCommentShareDialogFragment = this.f267083d;
        w1 w1Var = finderCommentShareDialogFragment.f104294m;
        if (w1Var != null) {
            kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
            ((com.tencent.mm.pluginsdk.forward.m) w1Var).Fa((h4) menuItem, new k(finderCommentShareDialogFragment, this.f267084e));
        }
    }
}
