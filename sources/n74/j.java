package n74;

import android.view.KeyEvent;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;
import com.tencent.mm.pluginsdk.ui.k0;

/* loaded from: classes3.dex */
public final class j implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309308a;

    public j(TingCommentFooter tingCommentFooter) {
        this.f309308a = tingCommentFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        this.f309308a.getEditText().m(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        TingCommentFooter tingCommentFooter = this.f309308a;
        if (tingCommentFooter.getEditText().getInputConnection() != null) {
            tingCommentFooter.getEditText().getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
            tingCommentFooter.getEditText().getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
