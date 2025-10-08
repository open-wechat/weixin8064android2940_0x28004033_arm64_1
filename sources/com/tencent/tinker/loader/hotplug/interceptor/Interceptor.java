package com.tencent.tinker.loader.hotplug.interceptor;

import com.tencent.tinker.loader.shareutil.ShareTinkerLog;

/* loaded from: classes11.dex */
public abstract class Interceptor<T_TARGET> {
    private static final String TAG = "Tinker.Interceptor";
    private T_TARGET mTarget = null;
    private volatile boolean mInstalled = false;

    public interface ITinkerHotplugProxy {
    }

    public T_TARGET decorate(T_TARGET t_target) {
        return t_target;
    }

    public abstract T_TARGET fetchTarget();

    public abstract void inject(T_TARGET t_target);

    public synchronized void install() {
        try {
            T_TARGET t_targetFetchTarget = fetchTarget();
            this.mTarget = t_targetFetchTarget;
            T_TARGET t_targetDecorate = decorate(t_targetFetchTarget);
            if (t_targetDecorate != t_targetFetchTarget) {
                inject(t_targetDecorate);
            } else {
                ShareTinkerLog.w(TAG, "target: " + t_targetFetchTarget + " was already hooked.", new Object[0]);
            }
            this.mInstalled = true;
        } catch (Throwable th6) {
            this.mTarget = null;
            throw new InterceptFailedException(th6);
        }
    }

    public synchronized void uninstall() {
        InterceptFailedException interceptFailedException;
        if (this.mInstalled) {
            try {
                inject(this.mTarget);
                this.mTarget = null;
                this.mInstalled = false;
            } finally {
            }
        }
    }
}
