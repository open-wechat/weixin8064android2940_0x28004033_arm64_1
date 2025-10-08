package com.tencent.mm.plugin.game.chatroom.view;

/* loaded from: classes4.dex */
public class g0 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f130721a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChatRoomListView f130722b;

    public g0(ChatRoomListView chatRoomListView, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f130722b = chatRoomListView;
        this.f130721a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        this.f130721a.z();
        com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
        ChatRoomListView chatRoomListView = this.f130722b;
        fVar.k(1004L, 1L, 2L, 0L, chatRoomListView.f130498d2, chatRoomListView.f130497c2, "", "", "");
    }
}
