package com.tencent.maas.camstudio;

import com.tencent.maas.internal.NativeCallbackManager;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
abstract class MJAIGCBridgeServiceCallback$BaseCallback<T> extends com.tencent.maas.internal.a {
    private final WeakReference<MJAIGCBridgeService> serviceBridgeRef;

    public MJAIGCBridgeServiceCallback$BaseCallback(MJAIGCBridgeService mJAIGCBridgeService) {
        this.serviceBridgeRef = new WeakReference<>(mJAIGCBridgeService);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.maas.internal.a
    public final void invoke(NativeCallbackManager.CallbackArgs callbackArgs) {
        onInvoke(this.serviceBridgeRef.get(), callbackArgs);
    }

    public abstract void onInvoke(MJAIGCBridgeService mJAIGCBridgeService, T t16);

    public MJAIGCBridgeServiceCallback$BaseCallback(MJAIGCBridgeService mJAIGCBridgeService, boolean z16) {
        super(z16);
        this.serviceBridgeRef = new WeakReference<>(mJAIGCBridgeService);
    }
}
