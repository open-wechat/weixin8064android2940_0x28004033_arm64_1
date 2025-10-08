package com.tencent.mm.ui.chatting;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;

/* loaded from: classes7.dex */
public class c8 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f186882d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingUIFragment f186883e;

    public c8(ChattingUIFragment chattingUIFragment) {
        this.f186883e = chattingUIFragment;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        hx4.k0 k0Var;
        ChatFooter chatFooter;
        String str = ChattingUIFragment.L;
        ChattingUIFragment chattingUIFragment = this.f186883e;
        chattingUIFragment.getClass();
        if (motionEvent.getAction() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "onTouch: touch down", null);
            this.f186882d = true;
        } else if (motionEvent.getAction() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "onTouch: touch up", null);
            this.f186882d = false;
        }
        if (this.f186882d && chattingUIFragment.C && (k0Var = (hx4.k0) chattingUIFragment.f186525f.f315255c.a(hx4.k0.class)) != null && (chatFooter = ((com.tencent.mm.ui.chatting.component.n8) k0Var).f187816e) != null) {
            chatFooter.f0(true);
        }
        return false;
    }
}
