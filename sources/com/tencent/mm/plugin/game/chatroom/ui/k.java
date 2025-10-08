package com.tencent.mm.plugin.game.chatroom.ui;

import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes13.dex */
public class k implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameImagePreviewUI f130444d;

    public k(GameImagePreviewUI gameImagePreviewUI) {
        this.f130444d = gameImagePreviewUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        this.f130444d.f130424o = null;
    }
}
