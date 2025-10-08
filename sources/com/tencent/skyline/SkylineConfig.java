package com.tencent.skyline;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import gl.d4;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010N\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001a\u0010'\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\f\"\u0004\b2\u0010\u000eR\u001a\u00103\u001a\u000204X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u00109\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\f\"\u0004\b;\u0010\u000eR\u001a\u0010<\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\f\"\u0004\b>\u0010\u000eR\u001a\u0010?\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\f\"\u0004\bA\u0010\u000eR\u001a\u0010B\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\f\"\u0004\bD\u0010\u000eR\u001a\u0010E\u001a\u00020FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001a\u0010K\u001a\u00020FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bL\u0010H\"\u0004\bM\u0010J\u00a8\u0006O"}, d2 = {"Lcom/tencent/skyline/SkylineConfig;", "", "()V", "appId", "", "getAppId", "()Ljava/lang/String;", "setAppId", "(Ljava/lang/String;)V", "checkerboardOffscreenLayers", "", "getCheckerboardOffscreenLayers", "()Z", "setCheckerboardOffscreenLayers", "(Z)V", "checkerboardRasterCacheImages", "getCheckerboardRasterCacheImages", "setCheckerboardRasterCacheImages", "createRuntime", "getCreateRuntime", "setCreateRuntime", "debugShowMaterialGrid", "getDebugShowMaterialGrid", "setDebugShowMaterialGrid", "enableAutoClearFocus", "getEnableAutoClearFocus", "setEnableAutoClearFocus", "entryPointName", "getEntryPointName", "setEntryPointName", d4.COL_ID, "", "getId", "()I", "setId", "(I)V", "libraryURI", "getLibraryURI", "setLibraryURI", ConstantsKinda.INTENT_LITEAPP_PATH, "getPath", "setPath", "performanceMonitorConfig", "Lcom/tencent/skyline/SkylinePerformanceMonitorConfig;", "getPerformanceMonitorConfig", "()Lcom/tencent/skyline/SkylinePerformanceMonitorConfig;", "setPerformanceMonitorConfig", "(Lcom/tencent/skyline/SkylinePerformanceMonitorConfig;)V", "preloadTaskRunner", "getPreloadTaskRunner", "setPreloadTaskRunner", "runtimePtr", "", "getRuntimePtr", "()J", "setRuntimePtr", "(J)V", "showPerformanceOverlay", "getShowPerformanceOverlay", "setShowPerformanceOverlay", "showSemanticsDebugger", "getShowSemanticsDebugger", "setShowSemanticsDebugger", "testCatcher", "getTestCatcher", "setTestCatcher", "useSplashCache", "getUseSplashCache", "setUseSplashCache", "windowHeight", "", "getWindowHeight", "()D", "setWindowHeight", "(D)V", "windowWidth", "getWindowWidth", "setWindowWidth", "toJSON", "skyline_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SkylineConfig {
    private boolean checkerboardOffscreenLayers;
    private boolean checkerboardRasterCacheImages;
    private boolean debugShowMaterialGrid;
    private boolean enableAutoClearFocus;
    private int id;
    private SkylinePerformanceMonitorConfig performanceMonitorConfig;
    private long runtimePtr;
    private boolean showPerformanceOverlay;
    private boolean showSemanticsDebugger;
    private boolean testCatcher;
    private boolean useSplashCache;
    private double windowHeight;
    private double windowWidth;
    private String appId = "";
    private String path = "";
    private boolean createRuntime = true;
    private boolean preloadTaskRunner = true;
    private String entryPointName = "mainForSkyline";
    private String libraryURI = "package:skylineandroid/main.dart";

    public final String getAppId() {
        return this.appId;
    }

    public final boolean getCheckerboardOffscreenLayers() {
        return this.checkerboardOffscreenLayers;
    }

    public final boolean getCheckerboardRasterCacheImages() {
        return this.checkerboardRasterCacheImages;
    }

    public final boolean getCreateRuntime() {
        return this.createRuntime;
    }

    public final boolean getDebugShowMaterialGrid() {
        return this.debugShowMaterialGrid;
    }

    public final boolean getEnableAutoClearFocus() {
        return this.enableAutoClearFocus;
    }

    public final String getEntryPointName() {
        return this.entryPointName;
    }

    public final int getId() {
        return this.id;
    }

    public final String getLibraryURI() {
        return this.libraryURI;
    }

    public final String getPath() {
        return this.path;
    }

    public final SkylinePerformanceMonitorConfig getPerformanceMonitorConfig() {
        return this.performanceMonitorConfig;
    }

    public final boolean getPreloadTaskRunner() {
        return this.preloadTaskRunner;
    }

    public final long getRuntimePtr() {
        return this.runtimePtr;
    }

    public final boolean getShowPerformanceOverlay() {
        return this.showPerformanceOverlay;
    }

    public final boolean getShowSemanticsDebugger() {
        return this.showSemanticsDebugger;
    }

    public final boolean getTestCatcher() {
        return this.testCatcher;
    }

    public final boolean getUseSplashCache() {
        return this.useSplashCache;
    }

    public final double getWindowHeight() {
        return this.windowHeight;
    }

    public final double getWindowWidth() {
        return this.windowWidth;
    }

    public final void setAppId(String str) {
        o.g(str, "<set-?>");
        this.appId = str;
    }

    public final void setCheckerboardOffscreenLayers(boolean z16) {
        this.checkerboardOffscreenLayers = z16;
    }

    public final void setCheckerboardRasterCacheImages(boolean z16) {
        this.checkerboardRasterCacheImages = z16;
    }

    public final void setCreateRuntime(boolean z16) {
        this.createRuntime = z16;
    }

    public final void setDebugShowMaterialGrid(boolean z16) {
        this.debugShowMaterialGrid = z16;
    }

    public final void setEnableAutoClearFocus(boolean z16) {
        this.enableAutoClearFocus = z16;
    }

    public final void setEntryPointName(String str) {
        o.g(str, "<set-?>");
        this.entryPointName = str;
    }

    public final void setId(int i16) {
        this.id = i16;
    }

    public final void setLibraryURI(String str) {
        o.g(str, "<set-?>");
        this.libraryURI = str;
    }

    public final void setPath(String str) {
        o.g(str, "<set-?>");
        this.path = str;
    }

    public final void setPerformanceMonitorConfig(SkylinePerformanceMonitorConfig skylinePerformanceMonitorConfig) {
        this.performanceMonitorConfig = skylinePerformanceMonitorConfig;
    }

    public final void setPreloadTaskRunner(boolean z16) {
        this.preloadTaskRunner = z16;
    }

    public final void setRuntimePtr(long j16) {
        this.runtimePtr = j16;
    }

    public final void setShowPerformanceOverlay(boolean z16) {
        this.showPerformanceOverlay = z16;
    }

    public final void setShowSemanticsDebugger(boolean z16) {
        this.showSemanticsDebugger = z16;
    }

    public final void setTestCatcher(boolean z16) {
        this.testCatcher = z16;
    }

    public final void setUseSplashCache(boolean z16) {
        this.useSplashCache = z16;
    }

    public final void setWindowHeight(double d16) {
        this.windowHeight = d16;
    }

    public final void setWindowWidth(double d16) {
        this.windowWidth = d16;
    }

    public final String toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(d4.COL_ID, this.id);
        jSONObject.put("appId", this.appId);
        jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.path);
        jSONObject.put("windowWidth", this.windowWidth);
        jSONObject.put("windowHeight", this.windowHeight);
        jSONObject.put("runtimePtr", this.runtimePtr);
        jSONObject.put("createRuntime", this.createRuntime);
        jSONObject.put("preloadTaskRunner", this.preloadTaskRunner);
        jSONObject.put("testCatcher", this.testCatcher);
        SkylinePerformanceMonitorConfig skylinePerformanceMonitorConfig = this.performanceMonitorConfig;
        if (skylinePerformanceMonitorConfig != null) {
            JSONObject jSONObject2 = new JSONObject();
            SlowFrameStackConfig slowFrameStackConfig = skylinePerformanceMonitorConfig.getSlowFrameStackConfig();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("enableAnrDetect", slowFrameStackConfig.getEnableAnrDetect());
            jSONObject3.put("uiThreshold", slowFrameStackConfig.getUiThreshold());
            jSONObject2.put("slowFrameStackConfig", jSONObject3.put("rasterThreshold", slowFrameStackConfig.getRasterThreshold()));
            SlowDisplayFrameConfig slowDisplayFrameConfig = skylinePerformanceMonitorConfig.getSlowDisplayFrameConfig();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("enableFrameKit", slowDisplayFrameConfig.getEnableFrameKit());
            jSONObject4.put("enableFrameKitStackTrace", slowDisplayFrameConfig.getEnableFrameKitStackTrace());
            jSONObject2.put("slowDisplayFrameConfig", jSONObject4.put("enableFrameKitTraceLayoutDetail", slowDisplayFrameConfig.getEnableFrameKitTraceLayoutDetail()));
            jSONObject2.put("pageMonitorConfig", new JSONObject().put("enablePageDetect", skylinePerformanceMonitorConfig.getPageMonitorConfig().getEnablePageDetect()));
            jSONObject.put("performanceConfig", jSONObject2);
        }
        jSONObject.put("debugShowMaterialGrid", this.debugShowMaterialGrid);
        jSONObject.put("showPerformanceOverlay", this.showPerformanceOverlay);
        jSONObject.put("checkerboardRasterCacheImages", this.checkerboardRasterCacheImages);
        jSONObject.put("checkerboardOffscreenLayers", this.checkerboardOffscreenLayers);
        jSONObject.put("showSemanticsDebugger", this.showSemanticsDebugger);
        jSONObject.put("useSplashCache", this.useSplashCache);
        jSONObject.put("enableAutoClearFocus", this.enableAutoClearFocus);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        return string;
    }
}
