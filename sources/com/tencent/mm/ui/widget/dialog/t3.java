package com.tencent.mm.ui.widget.dialog;

import android.os.Handler;
import android.os.Message;
import tw4.d5;

/* loaded from: classes4.dex */
public class t3 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d5 f198604a;

    public t3(d5 d5Var) {
        this.f198604a = d5Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.f198604a.dismiss();
        super.handleMessage(message);
    }
}
