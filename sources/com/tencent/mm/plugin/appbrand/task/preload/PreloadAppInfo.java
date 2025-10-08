package com.tencent.mm.plugin.appbrand.task.preload;

/* loaded from: classes8.dex */
class PreloadAppInfo {
    private static final String TAG = "PreloadAppInfo";
    String appId;
    int appType;
    float openRate;
    String path;

    public String toString() {
        return String.format("preloadAppInfo appId:%s,appType:%d,path:%s,openRate:%f", this.appId, Integer.valueOf(this.appType), this.path, Float.valueOf(this.openRate));
    }
}
