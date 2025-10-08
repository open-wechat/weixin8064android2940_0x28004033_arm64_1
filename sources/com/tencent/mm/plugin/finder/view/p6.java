package com.tencent.mm.plugin.finder.view;

import android.view.KeyEvent;

/* loaded from: classes3.dex */
public final class p6 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124786a;

    public p6(FinderCommentFooter finderCommentFooter) {
        this.f124786a = finderCommentFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        FinderCommentFooter finderCommentFooter = this.f124786a;
        finderCommentFooter.getEditText().getText().insert(finderCommentFooter.getEditText().getSelectionStart(), z05.d.a(finderCommentFooter.getContext(), str));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        FinderCommentFooter finderCommentFooter = this.f124786a;
        if (finderCommentFooter.getEditText().getInputConnection() != null) {
            finderCommentFooter.getEditText().getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
            finderCommentFooter.getEditText().getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
