package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final class q1 implements wv4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f29024a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f29025b;

    public q1(AtomicReference atomicReference, CountDownLatch countDownLatch) {
        this.f29024a = atomicReference;
        this.f29025b = countDownLatch;
    }

    @Override // wv4.i
    public void a(int i16, int i17, String projectId, String str, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        AtomicReference atomicReference = this.f29024a;
        Object obj = atomicReference.get();
        Boolean bool = Boolean.FALSE;
        if (kotlin.jvm.internal.o.b(obj, bool)) {
            return;
        }
        CountDownLatch countDownLatch = this.f29025b;
        if (i16 == 1) {
            m2.j("Luggage.NativeDependLibHelper", "no need to update: " + str + ", " + i18, null);
            countDownLatch.countDown();
            return;
        }
        m2.e("Luggage.NativeDependLibHelper", "download " + str + ": " + i18 + " fail, errno: " + i16 + ", errcode: " + i17, null);
        atomicReference.set(bool);
        while (countDownLatch.getCount() > 0) {
            countDownLatch.countDown();
        }
    }

    @Override // wv4.i
    public void c(String projectId, String name, int i16) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        if (kotlin.jvm.internal.o.b(this.f29024a.get(), Boolean.FALSE)) {
            return;
        }
        m2.j("Luggage.NativeDependLibHelper", "download " + name + ": " + i16 + " successfully", null);
        this.f29025b.countDown();
    }
}
