package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public class y implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f88399a;

    public y(CountDownLatch countDownLatch) {
        this.f88399a = countDownLatch;
    }

    @Override // e65.e
    public void a(Object obj) {
        m2.e("MicroMsg.WXBizLogic", "onInterrupt error", null);
        this.f88399a.countDown();
    }
}
