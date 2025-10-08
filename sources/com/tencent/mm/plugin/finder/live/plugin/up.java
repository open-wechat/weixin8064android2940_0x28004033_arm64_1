package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes3.dex */
public final class up implements com.tencent.mm.pluginsdk.ui.chat.i8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f108587a;

    public up(di5.l lVar) {
        this.f108587a = lVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "onSearchDialogShow", null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        this.f108587a.invoke(iEmojiInfo);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "onHidePanel", null);
    }
}
