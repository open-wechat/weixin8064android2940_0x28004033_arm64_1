package com.tencent.mm.plugin.ball.service;

/* loaded from: classes13.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f87729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f87730e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f87731f;

    public e0(s sVar, int i16, int i17) {
        this.f87731f = sVar;
        this.f87729d = i16;
        this.f87730e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f87731f;
        sVar.X0(this.f87729d, this.f87730e, true, true, sVar.f87818q != 0, null);
    }
}
