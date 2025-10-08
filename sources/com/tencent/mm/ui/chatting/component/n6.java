package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.ui.chatting.BaseChattingUIFragment;

/* loaded from: classes7.dex */
public class n6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l6 f187814d;

    public n6(l6 l6Var) {
        this.f187814d = l6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseChattingUIFragment baseChattingUIFragment;
        l6 l6Var = this.f187814d;
        nx4.c cVar = l6Var.f186947d;
        if (cVar == null || (baseChattingUIFragment = cVar.f315264l) == null || baseChattingUIFragment.getBodyView() == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x8.s0(l6Var.f186947d.f315264l.getBodyView());
    }
}
