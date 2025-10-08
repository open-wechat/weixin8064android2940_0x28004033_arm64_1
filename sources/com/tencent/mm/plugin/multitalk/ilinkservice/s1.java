package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i4 f140977d;

    public s1(i4 i4Var) {
        this.f140977d = i4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.multitalk.model.v0 v0Var = this.f140977d.Y.f140713a;
        if (v0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onMultiTalkReady", null);
            if (v0Var.H) {
                com.tencent.mm.plugin.multitalk.model.e3.ga().J();
            }
        }
    }
}
