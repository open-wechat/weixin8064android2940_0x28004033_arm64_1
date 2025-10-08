package com.tencent.mm.sdk.platformtools;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes11.dex */
public class m3 extends ee5.o {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f182333h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n3 f182334i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q3 f182335j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(q3 q3Var, ee5.b bVar, Handler.Callback callback, long j16, n3 n3Var) {
        super(bVar, callback);
        this.f182335j = q3Var;
        this.f182333h = j16;
        this.f182334i = n3Var;
    }

    @Override // ee5.o
    public void b(Message message) {
        this.f182335j.handleMessage(message);
    }

    @Override // ee5.o, xd5.a
    public void dispatchMessage(Message message) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        q3 q3Var = this.f182335j;
        q3Var.runningMsg = message;
        super.dispatchMessage(message);
        q3Var.runningMsg = null;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        Thread threadCurrentThread = Thread.currentThread();
        if (this.f182333h == threadCurrentThread.getId()) {
            if (jCurrentTimeMillis2 < 300) {
                return;
            }
        } else if (jCurrentTimeMillis2 < 5000) {
            return;
        }
        m2.s("Handler#Monitor", "This msg handle so slow[%sms]! runnable=%s callback=%s thread=%s", Long.valueOf(jCurrentTimeMillis2), message.getCallback(), this.f182334i, threadCurrentThread.getName());
    }
}
