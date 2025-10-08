package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f141028d;

    public u2(v2 v2Var) {
        this.f141028d = v2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f141028d.f141036a;
        i4Var.f140832n = 1;
        i4Var.f140825g2 = true;
        i4Var.S(new t2(this));
    }
}
