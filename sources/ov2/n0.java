package ov2;

import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes9.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostCommentDialogUI f322659d;

    public n0(PostCommentDialogUI postCommentDialogUI) {
        this.f322659d = postCommentDialogUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PostCommentDialogUI postCommentDialogUI = this.f322659d;
        postCommentDialogUI.O6().setVisibility(8);
        ChatFooterPanel chatFooterPanel = postCommentDialogUI.f131583e;
        if (chatFooterPanel == null) {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel.i();
        ChatFooterPanel chatFooterPanel2 = postCommentDialogUI.f131583e;
        if (chatFooterPanel2 != null) {
            chatFooterPanel2.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
    }
}
