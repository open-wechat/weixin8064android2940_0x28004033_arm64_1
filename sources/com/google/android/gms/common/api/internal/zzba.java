package com.google.android.gms.common.api.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes11.dex */
final class zzba extends Handler {
    private final /* synthetic */ zzav zzit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzba(zzav zzavVar, Looper looper) {
        super(looper);
        this.zzit = zzavVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i16 = message.what;
        if (i16 == 1) {
            this.zzit.zzay();
        } else {
            if (i16 != 2) {
                return;
            }
            this.zzit.resume();
        }
    }
}
