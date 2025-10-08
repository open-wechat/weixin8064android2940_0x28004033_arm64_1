package com.tencent.mm.vending.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes15.dex */
public class j extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Vending f199338a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Vending vending, Looper looper) {
        super(looper);
        this.f199338a = vending;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i16 = message.what;
        Vending vending = this.f199338a;
        if (i16 == 1) {
            vending.callPrepareVendingData();
        } else {
            if (i16 != 2) {
                return;
            }
            vending.destroyAsynchronous();
        }
    }
}
