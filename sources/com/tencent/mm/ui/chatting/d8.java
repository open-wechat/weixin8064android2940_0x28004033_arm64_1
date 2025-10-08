package com.tencent.mm.ui.chatting;

import android.view.View;

/* loaded from: classes7.dex */
public class d8 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingUIFragment f188465d;

    public d8(ChattingUIFragment chattingUIFragment) {
        this.f188465d = chattingUIFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        ChattingUIFragment chattingUIFragment = this.f188465d;
        ((com.tencent.mm.ui.chatting.adapter.k) chattingUIFragment.f186639s).C0(chattingUIFragment.f186640t.getFirstVisiblePosition() - chattingUIFragment.f186640t.getHeaderViewsCount(), chattingUIFragment.f186640t.getLastVisiblePosition());
        chattingUIFragment.f186640t.removeOnLayoutChangeListener(this);
    }
}
