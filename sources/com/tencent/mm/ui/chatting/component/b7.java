package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.ui.chatting.BaseChattingUIFragment;

/* loaded from: classes7.dex */
public class b7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d7 f187039d;

    public b7(d7 d7Var) {
        this.f187039d = d7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseChattingUIFragment baseChattingUIFragment;
        d7 d7Var = this.f187039d;
        nx4.c cVar = d7Var.f186947d;
        if (cVar == null || (baseChattingUIFragment = cVar.f315264l) == null || baseChattingUIFragment.getBodyView() == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x8.s0(d7Var.f186947d.f315264l.getBodyView());
    }
}
