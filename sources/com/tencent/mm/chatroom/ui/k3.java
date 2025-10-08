package com.tencent.mm.chatroom.ui;

/* loaded from: classes4.dex */
public class k3 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ManageChatroomUI f61329d;

    public k3(ManageChatroomUI manageChatroomUI) {
        this.f61329d = manageChatroomUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        this.f61329d.N6(2L, -1L);
    }
}
