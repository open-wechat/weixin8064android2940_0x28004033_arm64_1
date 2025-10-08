package com.tencent.wechat.aff.common;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&\u00a8\u0006\n"}, d2 = {"Lcom/tencent/wechat/aff/common/ThreadHelperDelegate;", "", "", "isMainThread", "Lcom/tencent/wechat/aff/common/FunctionRunnable;", "runnable", "", "delayMs", "Loh5/f0;", "runInMainThread", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public interface ThreadHelperDelegate {
    boolean isMainThread();

    void runInMainThread(FunctionRunnable functionRunnable, long j16);
}
