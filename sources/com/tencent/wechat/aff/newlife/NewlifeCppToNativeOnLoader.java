package com.tencent.wechat.aff.newlife;

import com.tencent.wechat.zidl2.ServerInvokerFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public class NewlifeCppToNativeOnLoader {
    private static AtomicBoolean initialized = new AtomicBoolean(false);
    private static NewlifeCppToNativeOnLoader instance = new NewlifeCppToNativeOnLoader();

    public static NewlifeCppToNativeOnLoader getInstance() {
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

    public <T> void registerAffNewLifeCppToNativeManager(Class<T> cls) {
        ServerInvokerFactory.getInstance().registerInvokerV2("newlife.AffNewLifeCppToNativeManager@Get", AffNewLifeCppToNativeManagerInvoker.class, cls);
    }
}
