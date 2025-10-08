package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f140729d;

    public c1(i4 i4Var, int i16) {
        this.f140729d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "Hangup ret:" + g0.f140784c.Hangup(this.f140729d), null);
    }
}
