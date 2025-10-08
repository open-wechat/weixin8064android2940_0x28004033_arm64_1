package com.tencent.wechat.aff.finder;

import com.tencent.wechat.zidl2.ServerInvokerFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public class FinderOnLoader {
    private static AtomicBoolean initialized = new AtomicBoolean(false);
    private static FinderOnLoader instance = new FinderOnLoader();

    public static FinderOnLoader getInstance() {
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

    public <T> void registerFinderDataService(Class<T> cls) throws ClassNotFoundException {
        ServerInvokerFactory.getInstance().registerInvokerV2("finder.FinderDataService@Get", Class.forName("com.tencent.wechat.aff.finder.FinderDataServiceInvoker"), cls);
    }

    public <T> void registerFinderPrefetchManager(Class<T> cls) throws ClassNotFoundException {
        ServerInvokerFactory.getInstance().registerInvokerV2("finder.FinderPrefetchManager@Get", Class.forName("com.tencent.wechat.aff.finder.FinderPrefetchManagerInvoker"), cls);
    }

    public <T> void registerRedDotManager(Class<T> cls) throws ClassNotFoundException {
        ServerInvokerFactory.getInstance().registerInvokerV2("finder.RedDotManager@Get", Class.forName("com.tencent.wechat.aff.finder.RedDotManagerInvoker"), cls);
    }
}
