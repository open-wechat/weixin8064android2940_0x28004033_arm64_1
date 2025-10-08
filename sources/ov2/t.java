package ov2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import ph5.c1;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ PostCommentDialogUI f322672d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(PostCommentDialogUI postCommentDialogUI) {
        super(0);
        this.f322672d = postCommentDialogUI;
    }

    @Override // di5.a
    public Object invoke() {
        PostCommentDialogUI postCommentDialogUI = this.f322672d;
        return c1.j(new oh5.l("done", postCommentDialogUI.getString(R.string.fly)), new oh5.l("continue", postCommentDialogUI.getString(R.string.fll)), new oh5.l("send", postCommentDialogUI.getString(R.string.fpa)), new oh5.l("next", postCommentDialogUI.getString(R.string.fol)), new oh5.l("go", postCommentDialogUI.getString(R.string.fmb)), new oh5.l(oa.a.SEARCH, postCommentDialogUI.getString(R.string.fp7)), new oh5.l("reply", postCommentDialogUI.getString(R.string.fp5)));
    }
}
