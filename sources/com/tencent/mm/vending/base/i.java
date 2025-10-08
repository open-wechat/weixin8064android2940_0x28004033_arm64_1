package com.tencent.mm.vending.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes15.dex */
public class i extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Vending f199337a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Vending vending, Looper looper) {
        super(looper);
        this.f199337a = vending;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        x xVar = (x) message.obj;
        this.f199337a.onDataResolved(xVar.f199355a, xVar.f199356b);
    }
}
