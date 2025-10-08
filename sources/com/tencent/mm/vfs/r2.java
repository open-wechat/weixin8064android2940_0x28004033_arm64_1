package com.tencent.mm.vfs;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;

/* loaded from: classes10.dex */
public class r2 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ b3 f199842a;

    public r2(b3 b3Var) {
        this.f199842a = b3Var;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Handler handler = this.f199842a.f199512t;
        handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 1, intent));
    }
}
