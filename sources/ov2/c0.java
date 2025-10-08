package ov2;

import android.view.KeyEvent;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes9.dex */
public final class c0 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ PostCommentDialogUI f322617a;

    public c0(PostCommentDialogUI postCommentDialogUI) {
        this.f322617a = postCommentDialogUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        this.f322617a.Q6(String.valueOf(str));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        PostCommentDialogUI postCommentDialogUI = this.f322617a;
        MMEditText mMEditText = postCommentDialogUI.f131584f;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("gameCommentInputTxt");
            throw null;
        }
        if (mMEditText.getInputConnection() != null) {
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
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
