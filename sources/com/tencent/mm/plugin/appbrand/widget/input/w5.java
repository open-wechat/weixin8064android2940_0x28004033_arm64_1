package com.tencent.mm.plugin.appbrand.widget.input;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes12.dex */
public class w5 extends Handler {

    /* renamed from: a */
    public final /* synthetic */ y5 f86448a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(y5 y5Var, Looper looper) {
        super(looper);
        this.f86448a = y5Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i16 = message.what;
        boolean z16 = true;
        if (i16 == 1 || i16 == 2) {
            y5 y5Var = this.f86448a;
            if (y5Var.f86468b) {
                z16 = false;
            } else {
                y5Var.f86469c.b();
            }
            if (z16) {
                sendMessageDelayed(Message.obtain(y5Var.f86467a, 2), 50L);
            }
        }
    }
}
