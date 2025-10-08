package com.tencent.skyline;

import gl.d4;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH&\u00a8\u0006\u0012\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/skyline/ISkylineRuntimeFromNative;", "", "", "taskId", "Loh5/f0;", "notifyRouteDone", d4.COL_ID, "pageId", "notifyBack", "notifyBackDone", "Lcom/tencent/skyline/IRouteBackCallback;", "routeBackCallback", "waitForBack", "notifyWindowReady", "notifyWindowDestroy", "", "runtimeDelegatePtr", "notifyBootstrapDone", "skyline_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface ISkylineRuntimeFromNative {
    void notifyBack(int i16, int i17);

    void notifyBackDone(int i16, int i17);

    void notifyBootstrapDone(long j16);

    void notifyRouteDone(int i16);

    void notifyWindowDestroy(int i16);

    void notifyWindowReady(int i16);

    void waitForBack(IRouteBackCallback iRouteBackCallback);
}
