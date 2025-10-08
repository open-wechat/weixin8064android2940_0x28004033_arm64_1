package com.tencent.wechat.aff.newlife;

import com.tencent.wechat.zidl2.ServerInvokerFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public class NewlifeDartToNativeOnLoader {
    private static AtomicBoolean initialized = new AtomicBoolean(false);
    private static NewlifeDartToNativeOnLoader instance = new NewlifeDartToNativeOnLoader();

    public static NewlifeDartToNativeOnLoader getInstance() {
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

    public <T> void registerAffNewLifeDartToNativeManager(Class<T> cls) {
        ServerInvokerFactory.getInstance().registerInvoker("newlife.AffNewLifeDartToNativeManager@Get", AffNewLifeDartToNativeManagerInvoker.class, cls);
    }
}
