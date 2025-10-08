package com.tencent.live;

import io.flutter.embedding.engine.plugins.FlutterPlugin;

/* loaded from: classes13.dex */
public class TencentLiveCloudPlugin implements FlutterPlugin {
    private TXLivePluginManager mTXLiveManager;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.mTXLiveManager = new TXLivePluginManager(flutterPluginBinding);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        TXLivePluginManager tXLivePluginManager = this.mTXLiveManager;
        if (tXLivePluginManager != null) {
            tXLivePluginManager.destroy();
        }
    }
}
