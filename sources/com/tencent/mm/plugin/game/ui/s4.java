package com.tencent.mm.plugin.game.ui;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class s4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f133302d;

    /* renamed from: e */
    public final /* synthetic */ y4 f133303e;

    public s4(y4 y4Var, LinkedList linkedList) {
        this.f133303e = y4Var;
        this.f133302d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        y4.d(this.f133303e, this.f133302d);
        com.tencent.mm.sdk.platformtools.x3.h(new r4(this));
    }
}
