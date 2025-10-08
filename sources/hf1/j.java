package hf1;

import android.view.KeyEvent;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;
import com.tencent.mm.pluginsdk.ui.k0;

/* loaded from: classes3.dex */
public final class j implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261073a;

    public j(BizCommentFooter bizCommentFooter) {
        this.f261073a = bizCommentFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        this.f261073a.getEditText().m(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        BizCommentFooter bizCommentFooter = this.f261073a;
        if (bizCommentFooter.getEditText().getInputConnection() != null) {
            bizCommentFooter.getEditText().getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
            bizCommentFooter.getEditText().getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
