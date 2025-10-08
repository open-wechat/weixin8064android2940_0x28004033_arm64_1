package com.tencent.mm.feature.performance.scheduler;

/* loaded from: classes6.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f63772d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f63773e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f63774f;

    public w(y yVar, boolean z16, String str) {
        this.f63772d = yVar;
        this.f63773e = z16;
        this.f63774f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f63772d.f63779f = this.f63773e;
        d.a(this.f63774f);
    }
}
