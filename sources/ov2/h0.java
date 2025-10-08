package ov2;

import android.content.Context;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.tools.q3;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.HashMap;
import tw4.u7;

/* loaded from: classes9.dex */
public final class h0 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ ChatFooterPanel f322635a;

    /* renamed from: b */
    public final /* synthetic */ PostCommentDialogUI f322636b;

    public h0(ChatFooterPanel chatFooterPanel, PostCommentDialogUI postCommentDialogUI) {
        this.f322635a = chatFooterPanel;
        this.f322636b = postCommentDialogUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        HashMap map = new HashMap();
        map.put("emoticonID", text);
        ChatFooterPanel chatFooterPanel = this.f322635a;
        Context context = chatFooterPanel.getContext();
        int i16 = PostCommentDialogUI.H;
        PostCommentDialogUI postCommentDialogUI = this.f322636b;
        postCommentDialogUI.getClass();
        com.tencent.mm.game.report.l.c(context, 90, 9002, 1, 2, 0, com.tencent.mm.game.report.l.b(map));
        StringBuilder sb6 = new StringBuilder();
        MMEditText mMEditText = postCommentDialogUI.f131584f;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("gameCommentInputTxt");
            throw null;
        }
        sb6.append((Object) mMEditText.getText());
        sb6.append(text);
        if (q3.e(sb6.toString(), o3.MODE_CHINESE_AS_2) <= postCommentDialogUI.G) {
            postCommentDialogUI.Q6(text);
        } else {
            u7.g(chatFooterPanel.getContext(), postCommentDialogUI.getString(R.string.fq8));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        PostCommentDialogUI postCommentDialogUI = this.f322636b;
        MMEditText mMEditText = postCommentDialogUI.f131584f;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("gameCommentInputTxt");
            throw null;
        }
        if (mMEditText.getInputConnection() == null) {
            return;
        }
        MMEditText mMEditText2 = postCommentDialogUI.f131584f;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("gameCommentInputTxt");
            throw null;
        }
        mMEditText2.getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
        MMEditText mMEditText3 = postCommentDialogUI.f131584f;
        if (mMEditText3 != null) {
            mMEditText3.getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
        } else {
            kotlin.jvm.internal.o.o("gameCommentInputTxt");
            throw null;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
