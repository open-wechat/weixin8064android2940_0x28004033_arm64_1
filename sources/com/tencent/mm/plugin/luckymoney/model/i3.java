package com.tencent.mm.plugin.luckymoney.model;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public class i3 implements i13.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f136696a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Handler.Callback f136697b;

    public i3(AtomicInteger atomicInteger, Handler.Callback callback) {
        this.f136696a = atomicInteger;
        this.f136697b = callback;
    }

    @Override // i13.e
    public void onComplete(boolean z16) {
        AtomicInteger atomicInteger = this.f136696a;
        atomicInteger.incrementAndGet();
        Message messageObtain = Message.obtain();
        messageObtain.arg1 = atomicInteger.get();
        this.f136697b.handleMessage(messageObtain);
    }
}
