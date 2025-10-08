package com.tencent.mm.plugin.game.ui.message;

import com.tencent.mm.modelbase.c3;

/* loaded from: classes4.dex */
public class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.l f133082d;

    /* renamed from: e */
    public final /* synthetic */ InteractiveMsgMRecycleView f133083e;

    public b0(InteractiveMsgMRecycleView interactiveMsgMRecycleView, com.tencent.mm.modelbase.l lVar) {
        this.f133083e = interactiveMsgMRecycleView;
        this.f133082d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c3.d(this.f133082d.a(), new a0(this), false);
    }
}
