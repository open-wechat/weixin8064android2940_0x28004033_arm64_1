package com.google.android.gms.common.api.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

/* loaded from: classes11.dex */
final class zzcj extends Handler {
    private final /* synthetic */ zzch zzml;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcj(zzch zzchVar, Looper looper) {
        super(looper);
        this.zzml = zzchVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i16 = message.what;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            RuntimeException runtimeException = (RuntimeException) message.obj;
            String strValueOf = String.valueOf(runtimeException.getMessage());
            if (strValueOf.length() == 0) {
                throw runtimeException;
            }
            "Runtime exception on the transformation worker thread: ".concat(strValueOf);
            throw runtimeException;
        }
        PendingResult<?> pendingResult = (PendingResult) message.obj;
        synchronized (this.zzml.zzfa) {
            if (pendingResult == null) {
                this.zzml.zzme.zzd(new Status(13, "Transform returned null"));
            } else if (pendingResult instanceof zzbx) {
                this.zzml.zzme.zzd(((zzbx) pendingResult).getStatus());
            } else {
                this.zzml.zzme.zza(pendingResult);
            }
        }
    }
}
