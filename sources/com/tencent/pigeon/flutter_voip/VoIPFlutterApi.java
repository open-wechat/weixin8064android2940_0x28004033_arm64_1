package com.tencent.pigeon.flutter_voip;

import di5.l;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.f0;
import oh5.g;
import oh5.h;
import ph5.b0;
import ph5.c0;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 72\u00020\u0001:\u00017B\u0019\u0012\u0006\u00101\u001a\u000200\u0012\b\b\u0002\u00103\u001a\u00020\u0010\u00a2\u0006\u0004\b5\u00106J(\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J \u0010\t\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J \u0010\n\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000b2\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J2\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J.\u0010\u001b\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00192\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00132\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00132\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J \u0010&\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J \u0010'\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(2\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0005\u0012\u0004\u0012\u00020\u00060\u0004J \u0010+\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u000b2\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00132\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b3\u00104\u00a8\u00068"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/VoIPFlutterApi;", "", "Lcom/tencent/pigeon/flutter_voip/FLRoomInfo;", "roomInfoArg", "Lkotlin/Function1;", "Lkotlin/Result;", "Loh5/f0;", "callback", "onRoomReady", "onRespond", "onAccepted", "", "roomIdArg", "onConnected", "reasonArg", "onCompleted", "", "verificationURLArg", "onError", "", "modeArg", "onModeChanged", "Lcom/tencent/pigeon/flutter_voip/AudioRouteInfo;", "deviceArg", "onAudioOutputDeviceChanged", "", "devicesArg", "onExternalAudioOutputDeviceChanged", "isScreenOnArg", "onScreenStateChanged", "Lcom/tencent/pigeon/flutter_voip/EventParams;", "eventArg", "onEvent", "Lcom/tencent/pigeon/flutter_voip/RingtoneInfo;", "infoArg", "responseRingtoneInfo", "minCardModeArg", "resetMinCardMode", "onMinCardHangup", "onMinCardAcceptCall", "Lcom/tencent/pigeon/flutter_voip/FLTextureInfo;", "textureInfoArg", "onTextureInfoChanged", "onMinimized", "degreeArg", "onDevicePhysicalOrientationChanged", "lockedArg", "onSystemRotateLockChanged", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "messageChannelSuffix", "Ljava/lang/String;", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class VoIPFlutterApi {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final g codec$delegate = h.a(VoIPFlutterApi$Companion$codec$2.INSTANCE);
    private final BinaryMessenger binaryMessenger;
    private final String messageChannelSuffix;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\b\u0010\tR#\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/VoIPFlutterApi$Companion;", "", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) VoIPFlutterApi.codec$delegate.getValue();
        }
    }

    public VoIPFlutterApi(BinaryMessenger binaryMessenger, String messageChannelSuffix) {
        o.g(binaryMessenger, "binaryMessenger");
        o.g(messageChannelSuffix, "messageChannelSuffix");
        this.binaryMessenger = binaryMessenger;
        this.messageChannelSuffix = messageChannelSuffix;
    }

    public final void onAccepted(final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onAccepted" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(null, new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onAccepted.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onAudioOutputDeviceChanged(AudioRouteInfo deviceArg, final l callback) {
        String str;
        o.g(deviceArg, "deviceArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onAudioOutputDeviceChanged" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(deviceArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onAudioOutputDeviceChanged.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onCompleted(long j16, final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onCompleted" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Long.valueOf(j16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onCompleted.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onConnected(long j16, final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onConnected" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Long.valueOf(j16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onConnected.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onDevicePhysicalOrientationChanged(long j16, final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onDevicePhysicalOrientationChanged" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Long.valueOf(j16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onDevicePhysicalOrientationChanged.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onError(long j16, String str, final l callback) {
        String str2;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str2 = "." + this.messageChannelSuffix;
        } else {
            str2 = "";
        }
        final String str3 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onError" + str2;
        new BasicMessageChannel(this.binaryMessenger, str3, INSTANCE.getCodec()).send(c0.i(Long.valueOf(j16), str), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onError.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str3)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onEvent(EventParams eventArg, final l callback) {
        String str;
        o.g(eventArg, "eventArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onEvent" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(eventArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onEvent.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onExternalAudioOutputDeviceChanged(List<AudioRouteInfo> devicesArg, final l callback) {
        String str;
        o.g(devicesArg, "devicesArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onExternalAudioOutputDeviceChanged" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(devicesArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onExternalAudioOutputDeviceChanged.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onMinCardAcceptCall(final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onMinCardAcceptCall" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(null, new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onMinCardAcceptCall.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onMinCardHangup(final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onMinCardHangup" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(null, new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onMinCardHangup.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onMinimized(final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onMinimized" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(null, new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onMinimized.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onModeChanged(boolean z16, final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onModeChanged" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Boolean.valueOf(z16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onModeChanged.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onRespond(final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onRespond" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(null, new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onRespond.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onRoomReady(FLRoomInfo roomInfoArg, final l callback) {
        String str;
        o.g(roomInfoArg, "roomInfoArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onRoomReady" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(roomInfoArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onRoomReady.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onScreenStateChanged(boolean z16, final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onScreenStateChanged" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Boolean.valueOf(z16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onScreenStateChanged.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onSystemRotateLockChanged(boolean z16, final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onSystemRotateLockChanged" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Boolean.valueOf(z16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onSystemRotateLockChanged.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onTextureInfoChanged(FLTextureInfo textureInfoArg, final l callback) {
        String str;
        o.g(textureInfoArg, "textureInfoArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.onTextureInfoChanged" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(textureInfoArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.onTextureInfoChanged.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() > 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    Object obj2 = list.get(0);
                    o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                    Object obj3 = list.get(1);
                    o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
                    return;
                }
                if (list.get(0) == null) {
                    l lVar3 = callback;
                    Result.Companion companion3 = Result.INSTANCE;
                    lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError("null-error", "Flutter api returned null value for non-null return value.", "")))));
                } else {
                    Object obj4 = list.get(0);
                    o.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                    l lVar4 = callback;
                    Result.Companion companion4 = Result.INSTANCE;
                    lVar4.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.valueOf(zBooleanValue))));
                }
            }
        });
    }

    public final void resetMinCardMode(boolean z16, final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.resetMinCardMode" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Boolean.valueOf(z16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.resetMinCardMode.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void responseRingtoneInfo(RingtoneInfo infoArg, final l callback) {
        String str;
        o.g(infoArg, "infoArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoIPFlutterApi.responseRingtoneInfo" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(infoArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_voip.VoIPFlutterApi.responseRingtoneInfo.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoIPFlutterPluginApiKt.createConnectionError(str2)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = callback;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public /* synthetic */ VoIPFlutterApi(BinaryMessenger binaryMessenger, String str, int i16, i iVar) {
        this(binaryMessenger, (i16 & 2) != 0 ? "" : str);
    }
}
