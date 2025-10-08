package com.tencent.wechat.aff.misc;

import com.tencent.wechat.zidl2.ServerInvokerFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public class MiscOnLoader {
    private static AtomicBoolean initialized = new AtomicBoolean(false);
    private static MiscOnLoader instance = new MiscOnLoader();

    public static MiscOnLoader getInstance() {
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

    public <T> void registerWebViewManager(Class<T> cls) throws ClassNotFoundException {
        ServerInvokerFactory.getInstance().registerInvoker("misc.WebViewManager@Get", Class.forName("com.tencent.wechat.aff.misc.WebViewManagerInvoker"), cls);
    }
}
