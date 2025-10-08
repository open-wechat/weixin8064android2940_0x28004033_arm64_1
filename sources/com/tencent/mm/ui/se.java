package com.tencent.mm.ui;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes9.dex */
public class se extends Handler {

    /* renamed from: a */
    public final /* synthetic */ te f196596a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se(te teVar, Looper looper) {
        super(looper);
        this.f196596a = teVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (message.what == 255) {
            this.f196596a.b();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MainThreadSyncBarrier", "Remove sync barrier from a protection timer. Unexpected.", null);
        }
    }
}
