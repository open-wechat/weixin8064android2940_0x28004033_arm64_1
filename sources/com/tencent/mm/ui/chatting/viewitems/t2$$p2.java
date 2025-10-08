package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.ui.MMImageView;

/* loaded from: classes7.dex */
public final /* synthetic */ class t2$$p2 implements tz4.r0 {
    @Override // tz4.r0
    public final void a(g0 g0Var) {
        a2 a2Var = (a2) g0Var;
        MMImageView mMImageView = a2Var.f190488b;
        if (mMImageView == null || a2Var.f190492d == null) {
            return;
        }
        mMImageView.setVisibility(8);
        a2Var.f190492d.setMinLines(3);
        a2Var.f190492d.setLines(3);
        a2Var.f190492d.setGravity(48);
    }
}
