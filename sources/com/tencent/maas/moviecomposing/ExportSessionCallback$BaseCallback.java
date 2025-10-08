package com.tencent.maas.moviecomposing;

import com.tencent.maas.internal.NativeCallbackManager;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
abstract class ExportSessionCallback$BaseCallback<T> extends com.tencent.maas.internal.a {
    private final WeakReference<ExportSession> exportSessionRef;

    public ExportSessionCallback$BaseCallback(ExportSession exportSession) {
        this.exportSessionRef = new WeakReference<>(exportSession);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.maas.internal.a
    public final void invoke(NativeCallbackManager.CallbackArgs callbackArgs) {
        onInvoke(this.exportSessionRef.get(), callbackArgs);
    }

    public abstract void onInvoke(ExportSession exportSession, T t16);

    public ExportSessionCallback$BaseCallback(ExportSession exportSession, boolean z16) {
        super(z16);
        this.exportSessionRef = new WeakReference<>(exportSession);
    }
}
