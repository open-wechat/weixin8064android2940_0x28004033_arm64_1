package com.google.android.gms.common.api.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes11.dex */
final class zzbf extends Handler {
    private final /* synthetic */ zzbd zzjh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbf(zzbd zzbdVar, Looper looper) {
        super(looper);
        this.zzjh = zzbdVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i16 = message.what;
        if (i16 == 1) {
            ((zzbe) message.obj).zzc(this.zzjh);
        } else if (i16 == 2) {
            throw ((RuntimeException) message.obj);
        }
    }
}
