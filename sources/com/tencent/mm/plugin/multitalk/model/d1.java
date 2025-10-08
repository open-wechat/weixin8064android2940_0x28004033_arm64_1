package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.plugin.multitalk.ilinkservice.i4;

/* loaded from: classes13.dex */
public class d1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f1 f141104d;

    public d1(f1 f1Var) {
        this.f141104d = f1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4.INSTANCE.M(true);
        if (nf1.f.ma()) {
            return;
        }
        this.f141104d.f141150a.R(e3.sa().f141353f);
    }
}
