package com.tencent.mm.plugin.game.chatroom.view;

/* loaded from: classes4.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ChatRoomPanelController f130833d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(ChatRoomPanelController chatRoomPanelController) {
        super(0);
        this.f130833d = chatRoomPanelController;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f130833d.f130512f;
        if (o3Var != null) {
            o3Var.z();
        }
        return oh5.f0.f319900a;
    }
}
