package com.tencent.mm.plugin.multitalk.ilinkservice;

import wq4.fn6;

/* loaded from: classes13.dex */
public class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fn6 f140934d;

    /* renamed from: e */
    public final /* synthetic */ i4 f140935e;

    public o0(i4 i4Var, fn6 fn6Var) {
        this.f140935e = i4Var;
        this.f140934d = fn6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4.j(this.f140935e, new n0(this));
    }
}
