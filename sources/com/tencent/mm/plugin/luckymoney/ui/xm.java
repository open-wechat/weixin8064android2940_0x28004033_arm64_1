package com.tencent.mm.plugin.luckymoney.ui;

import wq4.em3;

/* loaded from: classes10.dex */
public class xm implements i13.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ em3 f139040a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hn f139041b;

    public xm(hn hnVar, em3 em3Var) {
        this.f139041b = hnVar;
        this.f139040a = em3Var;
    }

    @Override // i13.e
    public void onComplete(boolean z16) {
        wm wmVar = new wm(this);
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            wmVar.run();
        } else {
            this.f139041b.D.post(wmVar);
        }
    }
}
