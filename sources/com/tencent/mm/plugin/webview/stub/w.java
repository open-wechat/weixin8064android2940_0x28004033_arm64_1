package com.tencent.mm.plugin.webview.stub;

import rg0.j1;

/* loaded from: classes.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f173523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f173524e;

    public w(s sVar, int i16, int i17) {
        this.f173523d = i16;
        this.f173524e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        j1.u().d().w(this.f173523d, Integer.valueOf(this.f173524e));
    }
}
