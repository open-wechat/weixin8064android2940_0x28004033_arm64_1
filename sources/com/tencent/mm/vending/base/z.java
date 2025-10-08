package com.tencent.mm.vending.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes15.dex */
public class z extends Handler {

    /* renamed from: a */
    public final /* synthetic */ b0 f199364a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(b0 b0Var, Looper looper) {
        super(looper);
        this.f199364a = b0Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        synchronized (this.f199364a.f199327e) {
            a0 a0Var = this.f199364a.f199328f;
            if (a0Var != null) {
                ((h) a0Var).a(message.what, message.obj);
            }
            this.f199364a.f199327e.notify();
        }
    }
}
