package com.tencent.mm.plugin.luckymoney.ui;

import wq4.em3;

/* loaded from: classes10.dex */
public class gn implements i13.e {

    /* renamed from: a */
    public final /* synthetic */ em3 f138334a;

    /* renamed from: b */
    public final /* synthetic */ hn f138335b;

    public gn(hn hnVar, em3 em3Var) {
        this.f138335b = hnVar;
        this.f138334a = em3Var;
    }

    @Override // i13.e
    public void onComplete(boolean z16) {
        fn fnVar = new fn(this, z16);
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            fnVar.run();
        } else {
            this.f138335b.D.post(fnVar);
        }
    }
}
