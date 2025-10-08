package com.tencent.mm.booter;

/* loaded from: classes3.dex */
public final class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f60483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f60484e;

    public h1(String str, long j16) {
        this.f60483d = str;
        this.f60484e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn.a.a(1, "notifyDisorderFail", null, null, this.f60483d, String.valueOf(this.f60484e));
    }
}
