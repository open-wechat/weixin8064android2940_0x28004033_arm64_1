package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.mm.modeltalkroom.MultiTalkGroup;

/* loaded from: classes13.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f140867d;

    /* renamed from: e */
    public final /* synthetic */ c f140868e;

    public k(c cVar, c0 c0Var) {
        this.f140868e = cVar;
        this.f140867d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f140868e;
        if (cVar.f140713a != null) {
            MultiTalkGroup multiTalkGroupA = cVar.a(this.f140867d);
            cVar.f140713a.e(multiTalkGroupA, Boolean.TRUE);
            cVar.f140713a.E(multiTalkGroupA);
        }
    }
}
