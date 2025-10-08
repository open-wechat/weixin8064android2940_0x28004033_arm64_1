package com.tencent.matrix.lifecycle;

/* loaded from: classes11.dex */
public abstract class h {
    private k stateObserver;

    public final k getStateObserver$matrix_android_lib_release() {
        return this.stateObserver;
    }

    public abstract void onEnterForeground();

    public abstract void onExitForeground();

    public final void setStateObserver$matrix_android_lib_release(k kVar) {
        this.stateObserver = kVar;
    }
}
