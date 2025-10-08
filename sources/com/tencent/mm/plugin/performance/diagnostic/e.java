package com.tencent.mm.plugin.performance.diagnostic;

import rd5.t0;

/* loaded from: classes11.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f144116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f144117e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f144118f;

    public e(d dVar, long j16, String str) {
        this.f144118f = dVar;
        this.f144116d = j16;
        this.f144117e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f144118f.h().e()) {
            this.f144118f.s(false);
            ((t0) t0.f344539d).k(this, this.f144116d, this.f144117e);
        }
    }
}
