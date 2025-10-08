package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.ui.chatting.ChattingUIFragment;

/* loaded from: classes7.dex */
public class k1 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180071d;

    public k1(ChatFooter chatFooter) {
        this.f180071d = chatFooter;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        ChatFooter chatFooter = this.f180071d;
        if (chatFooter.D2 != null) {
            int measuredHeight = (int) ((chatFooter.f179719m.getMeasuredHeight() - chatFooter.f179719m.getMinimumHeight()) * 1.3d);
            com.tencent.mm.pluginsdk.ui.tools.m3 m3Var = ((ChattingUIFragment) chatFooter.D2.a().f315265m).f186640t;
            if (m3Var instanceof com.tencent.mm.pluginsdk.ui.tools.q3) {
                ((com.tencent.mm.pluginsdk.ui.tools.q3) m3Var).setExtraScrollDistance(measuredHeight);
            }
        }
    }
}
