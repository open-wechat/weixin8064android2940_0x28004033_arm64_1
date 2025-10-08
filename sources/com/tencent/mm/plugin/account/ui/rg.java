package com.tencent.mm.plugin.account.ui;

/* loaded from: classes13.dex */
public class rg implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ sg f69806d;

    public rg(sg sgVar) {
        this.f69806d = sgVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        sg sgVar = this.f69806d;
        sgVar.f69822d.f69322f.clearFocus();
        sgVar.f69822d.f69322f.requestFocus();
    }
}
