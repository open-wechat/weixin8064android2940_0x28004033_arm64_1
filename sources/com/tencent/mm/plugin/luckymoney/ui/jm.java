package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes3.dex */
public class jm implements s65.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hn f138447a;

    public jm(hn hnVar) {
        this.f138447a = hnVar;
    }

    @Override // s65.u1
    public void onFlush() {
        hn hnVar = this.f138447a;
        if (hnVar.f138377p || !hnVar.f138374m.f()) {
            return;
        }
        hnVar.f138374m.postDelayed(new im(this), 100L);
        hnVar.f138377p = true;
    }
}
