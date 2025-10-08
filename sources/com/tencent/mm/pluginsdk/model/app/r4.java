package com.tencent.mm.pluginsdk.model.app;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes7.dex */
public class r4 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s4 f178834a;

    public r4(s4 s4Var, q4 q4Var) {
        this.f178834a = s4Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            s4 s4Var = this.f178834a;
            if (s4Var.f178847n && s4Var.f178844h.field_status != 105 && ((mx2.i) bv4.n0.c(mx2.i.class)).P9(s4Var.f178843g, s4Var.f178845i)) {
                sendMessageDelayed(Message.obtain(this, 1, s4Var.f178843g), 5000L);
            }
        }
    }
}
