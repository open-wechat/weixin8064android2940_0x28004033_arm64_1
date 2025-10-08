package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.ui.chatting.ChattingUIFragment;

/* loaded from: classes7.dex */
public class ph implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f187959d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qh f187960e;

    public ph(qh qhVar, int i16) {
        this.f187960e = qhVar;
        this.f187959d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        qh qhVar = this.f187960e;
        nx4.c cVar = qhVar.f186947d;
        cVar.Q(this.f187959d + 1, ((tb) ((hx4.r0) cVar.f315255c.a(hx4.r0.class))).n0() + ((ChattingUIFragment) qhVar.f186947d.f315266n).A.getTopHeight(), false, false);
    }
}
