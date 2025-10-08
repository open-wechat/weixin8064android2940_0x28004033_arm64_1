package com.tencent.maas.material;

import com.tencent.maas.internal.NativeCallbackManager;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
abstract class MJMaterialManagerCallback$BaseCallback<T> extends com.tencent.maas.internal.a {
    private final WeakReference<MJMaterialManager> mjMaterialManagerWeakReference;

    public MJMaterialManagerCallback$BaseCallback(MJMaterialManager mJMaterialManager) {
        this.mjMaterialManagerWeakReference = new WeakReference<>(mJMaterialManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.maas.internal.a
    public final void invoke(NativeCallbackManager.CallbackArgs callbackArgs) {
        onInvoke(this.mjMaterialManagerWeakReference.get(), callbackArgs);
    }

    public abstract void onInvoke(MJMaterialManager mJMaterialManager, T t16);

    public MJMaterialManagerCallback$BaseCallback(MJMaterialManager mJMaterialManager, boolean z16) {
        super(z16);
        this.mjMaterialManagerWeakReference = new WeakReference<>(mJMaterialManager);
    }
}
