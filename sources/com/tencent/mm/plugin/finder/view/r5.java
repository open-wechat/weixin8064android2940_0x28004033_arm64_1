package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes3.dex */
public final class r5 implements com.tencent.mm.pluginsdk.ui.chat.i8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124906a;

    public r5(FinderCommentFooter finderCommentFooter) {
        this.f124906a = finderCommentFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "onSearchDialogShow", null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        FinderCommentFooter finderCommentFooter = this.f124906a;
        finderCommentFooter.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "onSelectEmoji", null);
        FinderCommentFooter.H(finderCommentFooter, 1, iEmojiInfo, null, false, 12, null);
        finderCommentFooter.getEditText().requestFocus();
        finderCommentFooter.postDelayed(new v6(finderCommentFooter), 500L);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "onHidePanel", null);
    }
}
