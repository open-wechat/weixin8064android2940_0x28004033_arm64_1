package com.tencent.mm.plugin.backup.roambackup;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes7.dex */
public final class g0 implements com.tencent.wechat.aff.affroam.n1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f87189a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f87190b;

    public g0(kotlin.jvm.internal.c0 c0Var, CountDownLatch countDownLatch) {
        this.f87189a = c0Var;
        this.f87190b = countDownLatch;
    }

    @Override // com.tencent.wechat.aff.affroam.n1
    public final void complete(int i16) {
        this.f87189a.f292771d = i16 == 0;
        this.f87190b.countDown();
    }
}
