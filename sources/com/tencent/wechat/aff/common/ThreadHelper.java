package com.tencent.wechat.aff.common;

import android.os.Handler;
import android.os.Looper;
import com.tencent.wechat.zlog.Zlog;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/wechat/aff/common/ThreadHelper;", "", "()V", "Companion", "aff_biz_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes15.dex */
public final class ThreadHelper {
    public static final String TAG = "MicroMessage.Ting.ThreadHelper";
    private static ThreadHelperDelegate delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final g mainThreadHandle$delegate = h.a(ThreadHelper$Companion$mainThreadHandle$2.INSTANCE);

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/wechat/aff/common/ThreadHelper$Companion;", "", "", "isMainThread", "", "runnablePtr", "delayMs", "Loh5/f0;", "runInMainThread", "Landroid/os/Handler;", "mainThreadHandle$delegate", "Loh5/g;", "getMainThreadHandle", "()Landroid/os/Handler;", "mainThreadHandle", "Lcom/tencent/wechat/aff/common/ThreadHelperDelegate;", "delegate", "Lcom/tencent/wechat/aff/common/ThreadHelperDelegate;", "getDelegate", "()Lcom/tencent/wechat/aff/common/ThreadHelperDelegate;", "setDelegate", "(Lcom/tencent/wechat/aff/common/ThreadHelperDelegate;)V", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        private final Handler getMainThreadHandle() {
            return (Handler) ThreadHelper.mainThreadHandle$delegate.getValue();
        }

        public final ThreadHelperDelegate getDelegate() {
            return ThreadHelper.delegate;
        }

        public final boolean isMainThread() {
            ThreadHelperDelegate delegate = getDelegate();
            return delegate != null ? delegate.isMainThread() : o.b(Thread.currentThread(), Looper.getMainLooper().getThread());
        }

        public final void runInMainThread(long j16, long j17) {
            int i16 = Zlog.f204088a;
            FunctionRunnable functionRunnable = new FunctionRunnable();
            functionRunnable.setNativePointer(j16);
            ThreadHelperDelegate delegate = getDelegate();
            if (delegate != null) {
                delegate.runInMainThread(functionRunnable, j17);
            } else if (j17 > 0 || !isMainThread()) {
                getMainThreadHandle().postDelayed(functionRunnable, j17);
            } else {
                functionRunnable.run();
            }
        }

        public final void setDelegate(ThreadHelperDelegate threadHelperDelegate) {
            ThreadHelper.delegate = threadHelperDelegate;
        }
    }

    public static final boolean isMainThread() {
        return INSTANCE.isMainThread();
    }

    public static final void runInMainThread(long j16, long j17) {
        INSTANCE.runInMainThread(j16, j17);
    }
}
