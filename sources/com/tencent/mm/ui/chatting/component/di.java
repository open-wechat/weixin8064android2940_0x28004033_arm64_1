package com.tencent.mm.ui.chatting.component;

/* loaded from: classes13.dex */
public final class di implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ji f187280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f187281e;

    public di(ji jiVar, nx4.c cVar) {
        this.f187280d = jiVar;
        this.f187281e = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.ui.tools.i0.a();
        this.f187280d.f187615e = 0L;
        this.f187281e.G();
    }
}
