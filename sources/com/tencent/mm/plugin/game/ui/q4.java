package com.tencent.mm.plugin.game.ui;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class q4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f133275d;

    /* renamed from: e */
    public final /* synthetic */ y4 f133276e;

    public q4(y4 y4Var, LinkedList linkedList) {
        this.f133276e = y4Var;
        this.f133275d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        y4.d(this.f133276e, this.f133275d);
        com.tencent.mm.sdk.platformtools.x3.h(new p4(this));
    }
}
