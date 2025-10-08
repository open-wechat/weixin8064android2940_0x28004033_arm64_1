package com.tencent.mm.plugin.mv.ui.view;

import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes3.dex */
public final class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvCommentFooter f143028d;

    public g1(MusicMvCommentFooter musicMvCommentFooter) {
        this.f143028d = musicMvCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatFooterPanel chatFooterPanel = this.f143028d.f142837f;
        if (chatFooterPanel != null) {
            chatFooterPanel.setVisibility(4);
        } else {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
    }
}
