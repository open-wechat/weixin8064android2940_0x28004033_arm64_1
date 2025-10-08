package com.tencent.pigeon.liteapp;

import di5.l;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import j61.p;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import ph5.b0;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004J\"\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004J\"\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004J2\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\r2\"\u0010\u0007\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00060\u0004J\"\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00102\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetFlutterPluginApi;", "", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetNavigateBackMessage;", "messageArg", "Lkotlin/Function1;", "", "Loh5/f0;", "callback", p.NAME, "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetUpdatePopGestureEnableMessage;", "updatePopGestureEnable", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetSetForbidRightGestureEnableMessage;", "setForbidRightGestureEnable", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetTapEventMessage;", "", "tapEvent", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCloseWindowMessage;", "closeWindow", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;)V", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class WxaLiteAppWidgetFlutterPluginApi {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final g codec$delegate = h.a(WxaLiteAppWidgetFlutterPluginApi$Companion$codec$2.INSTANCE);
    private final BinaryMessenger binaryMessenger;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\b\u0010\tR#\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetFlutterPluginApi$Companion;", "", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) WxaLiteAppWidgetFlutterPluginApi.codec$delegate.getValue();
        }
    }

    public WxaLiteAppWidgetFlutterPluginApi(BinaryMessenger binaryMessenger) {
        o.g(binaryMessenger, "binaryMessenger");
        this.binaryMessenger = binaryMessenger;
    }

    public final void closeWindow(WxaLiteAppWidgetCloseWindowMessage messageArg, final l callback) {
        o.g(messageArg, "messageArg");
        o.g(callback, "callback");
        new BasicMessageChannel(this.binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetFlutterPluginApi.closeWindow", INSTANCE.getCodec()).send(b0.c(messageArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetFlutterPluginApi.closeWindow.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
                callback.invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
            }
        });
    }

    public final void navigateBack(WxaLiteAppWidgetNavigateBackMessage messageArg, final l callback) {
        o.g(messageArg, "messageArg");
        o.g(callback, "callback");
        new BasicMessageChannel(this.binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetFlutterPluginApi.navigateBack", INSTANCE.getCodec()).send(b0.c(messageArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetFlutterPluginApi.navigateBack.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
                callback.invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
            }
        });
    }

    public final void setForbidRightGestureEnable(WxaLiteAppWidgetSetForbidRightGestureEnableMessage messageArg, final l callback) {
        o.g(messageArg, "messageArg");
        o.g(callback, "callback");
        new BasicMessageChannel(this.binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetFlutterPluginApi.setForbidRightGestureEnable", INSTANCE.getCodec()).send(b0.c(messageArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetFlutterPluginApi.setForbidRightGestureEnable.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
                callback.invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
            }
        });
    }

    public final void tapEvent(WxaLiteAppWidgetTapEventMessage messageArg, final l callback) {
        o.g(messageArg, "messageArg");
        o.g(callback, "callback");
        new BasicMessageChannel(this.binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetFlutterPluginApi.tapEvent", INSTANCE.getCodec()).send(b0.c(messageArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetFlutterPluginApi.tapEvent.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                callback.invoke((Map) obj);
            }
        });
    }

    public final void updatePopGestureEnable(WxaLiteAppWidgetUpdatePopGestureEnableMessage messageArg, final l callback) {
        o.g(messageArg, "messageArg");
        o.g(callback, "callback");
        new BasicMessageChannel(this.binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetFlutterPluginApi.updatePopGestureEnable", INSTANCE.getCodec()).send(b0.c(messageArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetFlutterPluginApi.updatePopGestureEnable.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
                callback.invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
            }
        });
    }
}
