package com.tencent.mm.feature.performance.scheduler;

/* loaded from: classes6.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f63760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f63761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f63762f;

    public p(r rVar, boolean z16, String str) {
        this.f63760d = rVar;
        this.f63761e = z16;
        this.f63762f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f63760d.f63766e = this.f63761e;
        d.a(this.f63762f);
    }
}
