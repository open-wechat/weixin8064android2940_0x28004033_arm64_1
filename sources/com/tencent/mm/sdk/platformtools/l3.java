package com.tencent.mm.sdk.platformtools;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes11.dex */
public class l3 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f182314a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n3 f182315b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q3 f182316c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(q3 q3Var, Looper looper, Handler.Callback callback, long j16, n3 n3Var) {
        super(looper, callback);
        this.f182316c = q3Var;
        this.f182314a = j16;
        this.f182315b = n3Var;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        q3 q3Var = this.f182316c;
        q3Var.runningMsg = message;
        q3Var.beforeDispatchMessage(message);
        Runnable callback = message.getCallback();
        if (callback != null) {
            v55.h1.a(i.a(), callback.getClass().getSimpleName());
        }
        super.dispatchMessage(message);
        q3Var.afterDispatchMessage(message);
        q3Var.runningMsg = null;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        Thread threadCurrentThread = Thread.currentThread();
        if (this.f182314a == threadCurrentThread.getId()) {
            if (jCurrentTimeMillis2 < 300) {
                return;
            }
        } else if (jCurrentTimeMillis2 < 5000) {
            return;
        }
        m2.s("Handler#Monitor", "This msg handle so slow[%sms]! runnable=%s callback=%s thread=%s", Long.valueOf(jCurrentTimeMillis2), message.getCallback(), this.f182315b, threadCurrentThread.getName());
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.f182316c.handleMessage(message);
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j16) {
        this.f182316c.beforeSendMessage(message, j16);
        return super.sendMessageAtTime(message, j16);
    }
}
