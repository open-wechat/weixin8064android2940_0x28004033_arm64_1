package com.tencent.mm.ui.chatting;

import android.view.View;

/* loaded from: classes7.dex */
public class f8 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingUIFragment f188540d;

    public f8(ChattingUIFragment chattingUIFragment) {
        this.f188540d = chattingUIFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        if (i29 <= 0 || i29 <= i19) {
            return;
        }
        ChattingUIFragment chattingUIFragment = this.f188540d;
        if (((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) chattingUIFragment.f186525f.f315255c.a(hx4.k0.class))).f187816e.V1) {
            chattingUIFragment.K0(true, false, false);
        }
    }
}
