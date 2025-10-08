package com.unionpay;

/* loaded from: classes6.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f204702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f204703e;

    public x(b bVar, String str) {
        this.f204703e = bVar;
        this.f204702d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f204703e.f204671d.loadUrl(this.f204702d);
    }
}
