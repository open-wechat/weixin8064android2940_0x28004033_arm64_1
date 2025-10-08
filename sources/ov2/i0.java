package ov2;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class i0 implements i8 {

    /* renamed from: a */
    public final /* synthetic */ PostCommentDialogUI f322638a;

    public i0(PostCommentDialogUI postCommentDialogUI) {
        this.f322638a = postCommentDialogUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
        m2.j("MicroMsg.PostCommentDialogUI", "onSearchDialogShow isShow = " + z16, null);
        PostCommentDialogUI postCommentDialogUI = this.f322638a;
        if (z16) {
            ChatFooterPanel chatFooterPanel = postCommentDialogUI.f131583e;
            if (chatFooterPanel != null) {
                chatFooterPanel.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("smileyPanel");
                throw null;
            }
        }
        ChatFooterPanel chatFooterPanel2 = postCommentDialogUI.f131583e;
        if (chatFooterPanel2 != null) {
            chatFooterPanel2.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        StringBuilder sb6 = new StringBuilder("onSendCustomEmoji emoji = ");
        sb6.append(iEmojiInfo != null ? iEmojiInfo.j() : null);
        m2.j("MicroMsg.PostCommentDialogUI", sb6.toString(), null);
        if (iEmojiInfo != null) {
            PostCommentDialogUI postCommentDialogUI = this.f322638a;
            String str = postCommentDialogUI.f131597v;
            if (str == null || str.length() == 0) {
                postCommentDialogUI.U6(iEmojiInfo);
            } else {
                postCommentDialogUI.T6(iEmojiInfo);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
    }
}
