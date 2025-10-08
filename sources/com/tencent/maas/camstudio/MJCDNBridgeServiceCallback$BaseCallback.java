package com.tencent.maas.camstudio;

import com.tencent.maas.internal.NativeCallbackManager;
import java.lang.ref.WeakReference;

/* loaded from: classes15.dex */
abstract class MJCDNBridgeServiceCallback$BaseCallback<T> extends com.tencent.maas.internal.a {
    private final WeakReference<MJCDNBridgeService> cdnBridgeServiceRef;

    public MJCDNBridgeServiceCallback$BaseCallback(MJCDNBridgeService mJCDNBridgeService) {
        this.cdnBridgeServiceRef = new WeakReference<>(mJCDNBridgeService);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.maas.internal.a
    public final void invoke(NativeCallbackManager.CallbackArgs callbackArgs) {
        onInvoke(this.cdnBridgeServiceRef.get(), callbackArgs);
    }

    public abstract void onInvoke(MJCDNBridgeService mJCDNBridgeService, T t16);

    public MJCDNBridgeServiceCallback$BaseCallback(MJCDNBridgeService mJCDNBridgeService, boolean z16) {
        super(z16);
        this.cdnBridgeServiceRef = new WeakReference<>(mJCDNBridgeService);
    }
}
