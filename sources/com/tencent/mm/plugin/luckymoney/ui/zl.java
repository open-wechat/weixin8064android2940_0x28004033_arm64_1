package com.tencent.mm.plugin.luckymoney.ui;

import wq4.em3;

/* loaded from: classes10.dex */
public class zl implements i13.e {

    /* renamed from: a */
    public final /* synthetic */ em3 f139113a;

    /* renamed from: b */
    public final /* synthetic */ am f139114b;

    public zl(am amVar, em3 em3Var) {
        this.f139114b = amVar;
        this.f139113a = em3Var;
    }

    @Override // i13.e
    public void onComplete(boolean z16) {
        yl ylVar = new yl(this, z16);
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            ylVar.run();
        } else {
            this.f139114b.f138068n.post(ylVar);
        }
    }
}
