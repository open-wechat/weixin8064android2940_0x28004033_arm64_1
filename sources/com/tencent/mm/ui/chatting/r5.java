package com.tencent.mm.ui.chatting;

import android.os.Message;
import android.view.View;

/* loaded from: classes7.dex */
public class r5 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ s5 f190089a;

    public r5(s5 s5Var) {
        this.f190089a = s5Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        View view = (View) message.obj;
        s5 s5Var = this.f190089a;
        if (s5Var.f190138b == view.getScrollY()) {
            s5Var.getClass();
            return;
        }
        s5Var.getClass();
        com.tencent.mm.sdk.platformtools.q3 q3Var = s5Var.f190139c;
        q3Var.sendMessageDelayed(q3Var.obtainMessage(0, view), 5L);
        s5Var.f190138b = view.getScrollY();
    }
}
