package com.tencent.mm.plugin.finder.uniComments;

import android.view.KeyEvent;

/* loaded from: classes3.dex */
public final class w0 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ TextStatusCommentFooter f122664a;

    public w0(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122664a = textStatusCommentFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        this.f122664a.getEditText().m(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        TextStatusCommentFooter textStatusCommentFooter = this.f122664a;
        if (textStatusCommentFooter.getEditText().getInputConnection() != null) {
            textStatusCommentFooter.getEditText().getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
            textStatusCommentFooter.getEditText().getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
