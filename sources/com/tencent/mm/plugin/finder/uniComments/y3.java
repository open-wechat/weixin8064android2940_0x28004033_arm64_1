package com.tencent.mm.plugin.finder.uniComments;

import android.view.KeyEvent;

/* loaded from: classes3.dex */
public final class y3 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ UniCommentFooter f122687a;

    public y3(UniCommentFooter uniCommentFooter) {
        this.f122687a = uniCommentFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        this.f122687a.getEditText().m(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        UniCommentFooter uniCommentFooter = this.f122687a;
        if (uniCommentFooter.getEditText().getInputConnection() != null) {
            uniCommentFooter.getEditText().getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
            uniCommentFooter.getEditText().getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
