package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public class l4 implements om0.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f77075a;

    public l4(CountDownLatch countDownLatch) {
        this.f77075a = countDownLatch;
    }

    @Override // om0.m
    public void b(String str) {
        this.f77075a.countDown();
    }
}
