package com.tencent.wechat.aff.status;

import com.tencent.wechat.zidl2.ServerInvokerFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public class StatusLogicCommentOnLoader {
    private static AtomicBoolean initialized = new AtomicBoolean(false);
    private static StatusLogicCommentOnLoader instance = new StatusLogicCommentOnLoader();

    public static StatusLogicCommentOnLoader getInstance() {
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

    public <T> void registerStatusLogicCommentManager(Class<T> cls) throws ClassNotFoundException {
        ServerInvokerFactory.getInstance().registerInvokerV2("status.StatusLogicCommentManager@Get", Class.forName("com.tencent.wechat.aff.status.StatusLogicCommentManagerInvoker"), cls);
    }
}
