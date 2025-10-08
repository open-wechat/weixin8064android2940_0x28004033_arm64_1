package com.tencent.maas.internal;

import com.tencent.maas.internal.NativeCallbackManager;

/* loaded from: classes6.dex */
public abstract class a {
    public final boolean callOnce;

    public a() {
        this.callOnce = true;
    }

    public abstract void invoke(NativeCallbackManager.CallbackArgs callbackArgs);

    public a(boolean z16) {
        this.callOnce = z16;
    }
}
