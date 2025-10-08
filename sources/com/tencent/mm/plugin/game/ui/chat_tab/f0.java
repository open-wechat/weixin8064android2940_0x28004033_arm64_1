package com.tencent.mm.plugin.game.ui.chat_tab;

/* loaded from: classes9.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameRoomListFragment f132827d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(GameRoomListFragment gameRoomListFragment) {
        super(0);
        this.f132827d = gameRoomListFragment;
    }

    @Override // di5.a
    public Object invoke() {
        return new ChatTabTopArea(this.f132827d.requireContext());
    }
}
