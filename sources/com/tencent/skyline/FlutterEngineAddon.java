package com.tencent.skyline;

import com.tencent.skyline.jsapi.SkylineJsApiInvoker;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/skyline/FlutterEngineAddon;", "", "flutterEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "invokeMethodChannel", "Lio/flutter/plugin/common/MethodChannel;", "skylineTextureChannel", "jsApiInvoker", "Lcom/tencent/skyline/jsapi/SkylineJsApiInvoker;", "config", "Lcom/tencent/skyline/SkylineConfig;", "(Lio/flutter/embedding/engine/FlutterEngine;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lcom/tencent/skyline/jsapi/SkylineJsApiInvoker;Lcom/tencent/skyline/SkylineConfig;)V", "getConfig", "()Lcom/tencent/skyline/SkylineConfig;", "getFlutterEngine", "()Lio/flutter/embedding/engine/FlutterEngine;", "getInvokeMethodChannel", "()Lio/flutter/plugin/common/MethodChannel;", "getJsApiInvoker", "()Lcom/tencent/skyline/jsapi/SkylineJsApiInvoker;", "getSkylineTextureChannel", "skyline_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class FlutterEngineAddon {
    private final SkylineConfig config;
    private final FlutterEngine flutterEngine;
    private final MethodChannel invokeMethodChannel;
    private final SkylineJsApiInvoker<?> jsApiInvoker;
    private final MethodChannel skylineTextureChannel;

    public FlutterEngineAddon(FlutterEngine flutterEngine, MethodChannel invokeMethodChannel, MethodChannel skylineTextureChannel, SkylineJsApiInvoker<?> jsApiInvoker, SkylineConfig config) {
        o.g(flutterEngine, "flutterEngine");
        o.g(invokeMethodChannel, "invokeMethodChannel");
        o.g(skylineTextureChannel, "skylineTextureChannel");
        o.g(jsApiInvoker, "jsApiInvoker");
        o.g(config, "config");
        this.flutterEngine = flutterEngine;
        this.invokeMethodChannel = invokeMethodChannel;
        this.skylineTextureChannel = skylineTextureChannel;
        this.jsApiInvoker = jsApiInvoker;
        this.config = config;
    }

    public final SkylineConfig getConfig() {
        return this.config;
    }

    public final FlutterEngine getFlutterEngine() {
        return this.flutterEngine;
    }

    public final MethodChannel getInvokeMethodChannel() {
        return this.invokeMethodChannel;
    }

    public final SkylineJsApiInvoker<?> getJsApiInvoker() {
        return this.jsApiInvoker;
    }

    public final MethodChannel getSkylineTextureChannel() {
        return this.skylineTextureChannel;
    }
}
