package com.tencent.skyline;

import com.tencent.midas.data.APMidasPluginInfo;
import gl.d4;
import j61.g2;
import j61.l0;
import j61.p;
import j61.r;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J \u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\u0002H&J\b\u0010\r\u001a\u00020\u0002H&J*\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&J*\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&J0\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0013H&J\"\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&J\"\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&J\"\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&J\"\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&J\u0010\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH&\u00a8\u0006 \u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/skyline/ISkylineRuntimeToNative;", "", "Loh5/f0;", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "release", "", "isolatePtr", "contextPtr", "uvLoopPtr", "initJSEngine", "taskRunnerPtr", "initUITaskRunner", "clearJSBindings", "clearWorkletJSBindings", "", d4.COL_ID, "pageId", "Lcom/tencent/skyline/PageConfig;", "pageConfig", "Lcom/tencent/skyline/IRouteDoneCallback;", "callback", r.NAME, l0.NAME, "delta", "", "animate", p.NAME, "appLaunch", "autoReLaunch", "reLaunch", g2.NAME, "destroyWindow", "skyline_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface ISkylineRuntimeToNative {
    void appLaunch(int i16, int i17, PageConfig pageConfig);

    void autoReLaunch(int i16, int i17, PageConfig pageConfig);

    void clearJSBindings();

    void clearWorkletJSBindings();

    void destroyWindow(int i16);

    void init();

    void initJSEngine(long j16, long j17, long j18);

    void initUITaskRunner(long j16);

    int navigateBack(int id6, int pageId, int delta, boolean animate, IRouteDoneCallback callback);

    void navigateTo(int i16, int i17, PageConfig pageConfig, IRouteDoneCallback iRouteDoneCallback);

    void reLaunch(int i16, int i17, PageConfig pageConfig);

    void redirectTo(int i16, int i17, PageConfig pageConfig, IRouteDoneCallback iRouteDoneCallback);

    void release();

    void switchTab(int i16, int i17, PageConfig pageConfig);
}
