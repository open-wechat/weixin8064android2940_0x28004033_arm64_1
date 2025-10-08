package com.tencent.maas.speech;

import com.tencent.maas.internal.NativeCallbackManager;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
abstract class MJSpeechManagerCallback$BaseCallback<T> extends com.tencent.maas.internal.a {
    private final WeakReference<MJSpeechManager> mjSpeechManagerWeakReference;

    public MJSpeechManagerCallback$BaseCallback(MJSpeechManager mJSpeechManager) {
        this.mjSpeechManagerWeakReference = new WeakReference<>(mJSpeechManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.maas.internal.a
    public final void invoke(NativeCallbackManager.CallbackArgs callbackArgs) {
        onInvoke(this.mjSpeechManagerWeakReference.get(), callbackArgs);
    }

    public abstract void onInvoke(MJSpeechManager mJSpeechManager, T t16);

    public MJSpeechManagerCallback$BaseCallback(MJSpeechManager mJSpeechManager, boolean z16) {
        super(z16);
        this.mjSpeechManagerWeakReference = new WeakReference<>(mJSpeechManager);
    }
}
