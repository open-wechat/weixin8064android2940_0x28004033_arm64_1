package com.tencent.wechat.aff.newlife;

import com.tencent.wechat.zidl2.ServerInvokerFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public class SyncCppToNativeOnLoader {
    private static AtomicBoolean initialized = new AtomicBoolean(false);
    private static SyncCppToNativeOnLoader instance = new SyncCppToNativeOnLoader();

    public static SyncCppToNativeOnLoader getInstance() {
        return instance;
    }

    private native void jniOnLoader();

    public void onLoader() {
        if (initialized.compareAndSet(false, true)) {
            try {
                jniOnLoader();
            } catch (UnsatisfiedLinkError unused) {
            }
        }
    }

    public <T> void registerAffFinderCppToNativeManager(Class<T> cls) {
        ServerInvokerFactory.getInstance().registerInvokerV2("newlife.AffFinderCppToNativeManager@Get", AffFinderCppToNativeManagerInvoker.class, cls);
    }

    public <T> void registerAffSyncCppToNativeManager(Class<T> cls) {
        ServerInvokerFactory.getInstance().registerInvokerV2("newlife.AffSyncCppToNativeManager@Get", AffSyncCppToNativeManagerInvoker.class, cls);
    }
}
