package com.tencent.mm.sdk.platformtools;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes8.dex */
public class j6 extends q3 {
    public j6(m6 m6Var, Looper looper) {
        super(looper);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        ((k6) obj).b();
    }
}
