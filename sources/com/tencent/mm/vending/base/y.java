package com.tencent.mm.vending.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes15.dex */
public class y extends Handler {

    /* renamed from: a */
    public final /* synthetic */ b0 f199363a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(b0 b0Var, Looper looper) {
        super(looper);
        this.f199363a = b0Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.f199363a.a(message.what, message.obj);
    }
}
