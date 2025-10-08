package ov2;

import android.view.MenuItem;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import tw4.t4;

/* loaded from: classes6.dex */
public final class m0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostCommentDialogUI f322658d;

    public m0(PostCommentDialogUI postCommentDialogUI) {
        this.f322658d = postCommentDialogUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1001) {
            PostCommentDialogUI postCommentDialogUI = this.f322658d;
            postCommentDialogUI.f131597v = null;
            postCommentDialogUI.U6(null);
        }
    }
}
