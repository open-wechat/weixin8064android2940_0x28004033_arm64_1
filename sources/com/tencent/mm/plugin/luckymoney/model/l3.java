package com.tencent.mm.plugin.luckymoney.model;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public class l3 implements i13.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f136777a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Handler.Callback f136778b;

    public l3(AtomicInteger atomicInteger, Handler.Callback callback) {
        this.f136777a = atomicInteger;
        this.f136778b = callback;
    }

    @Override // i13.e
    public void onComplete(boolean z16) {
        AtomicInteger atomicInteger = this.f136777a;
        atomicInteger.incrementAndGet();
        Message messageObtain = Message.obtain();
        messageObtain.arg1 = atomicInteger.get();
        this.f136778b.handleMessage(messageObtain);
    }
}
