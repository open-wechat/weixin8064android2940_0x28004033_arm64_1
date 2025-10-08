package ov2;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes6.dex */
public final class k0 implements t1 {

    /* renamed from: a */
    public final /* synthetic */ PostCommentDialogUI f322644a;

    /* renamed from: b */
    public final /* synthetic */ IEmojiInfo f322645b;

    public k0(PostCommentDialogUI postCommentDialogUI, IEmojiInfo iEmojiInfo) {
        this.f322644a = postCommentDialogUI;
        this.f322645b = iEmojiInfo;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        PostCommentDialogUI postCommentDialogUI = this.f322644a;
        String str2 = postCommentDialogUI.f131597v;
        if (str2 == null || str2.length() == 0) {
            postCommentDialogUI.R6();
        } else {
            postCommentDialogUI.U6(this.f322645b);
        }
    }
}
