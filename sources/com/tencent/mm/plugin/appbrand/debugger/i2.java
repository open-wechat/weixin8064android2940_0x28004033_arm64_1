package com.tencent.mm.plugin.appbrand.debugger;

import wq4.yq6;

/* loaded from: classes8.dex */
public class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f73347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yq6 f73348e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l2 f73349f;

    public i2(l2 l2Var, int i16, yq6 yq6Var) {
        this.f73349f = l2Var;
        this.f73347d = i16;
        this.f73348e = yq6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l2.a(this.f73349f, "cmdId " + this.f73347d + ", errCode " + this.f73348e.f415435d);
    }
}
