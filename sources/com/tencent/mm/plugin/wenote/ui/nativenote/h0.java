package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.autogen.events.FavoriteOperationEvent;

/* loaded from: classes3.dex */
public class h0 implements com.tencent.mm.ui.widget.snackbar.g {
    public h0(NoteEditorUI noteEditorUI) {
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public void a() {
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        favoriteOperationEvent.f51591g.f212390a = 35;
        favoriteOperationEvent.e();
    }
}
