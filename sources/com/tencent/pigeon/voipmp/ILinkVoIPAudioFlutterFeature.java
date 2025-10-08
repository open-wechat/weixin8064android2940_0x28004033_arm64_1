package com.tencent.pigeon.voipmp;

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

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0019\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0015\u0010\u0016J(\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J \u0010\u000e\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/pigeon/voipmp/ILinkVoIPAudioFlutterFeature;", "", "Lcom/tencent/pigeon/voipmp/AudioRouteInfo;", "routeInfoArg", "Lkotlin/Function1;", "Lkotlin/Result;", "Loh5/f0;", "callback", "onAudioDeviceInfoUpdate", "onAudioDeviceAdd", "onAudioDeviceRemove", "", "recorderOnArg", "onRecorderStateUpdate", "onRecError", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "", "messageChannelSuffix", "Ljava/lang/String;", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ILinkVoIPAudioFlutterFeature {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final g codec$delegate = h.a(ILinkVoIPAudioFlutterFeature$Companion$codec$2.INSTANCE);
    private final BinaryMessenger binaryMessenger;
    private final String messageChannelSuffix;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\b\u0010\tR#\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n"}, d2 = {"Lcom/tencent/pigeon/voipmp/ILinkVoIPAudioFlutterFeature$Companion;", "", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) ILinkVoIPAudioFlutterFeature.codec$delegate.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Loh5/f0;", "reply", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature$onAudioDeviceAdd$1 */
    public static final class AnonymousClass1<T> implements BasicMessageChannel.Reply {
        final /* synthetic */ String $channelName;

        public AnonymousClass1(String str) {
            str = str;
        }

        @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
        public final void reply(Object obj) {
            if (!(obj instanceof List)) {
                l lVar = lVar;
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoipmpAudioApiKt.createConnectionError(str)))));
                return;
            }
            List list = (List) obj;
            if (list.size() <= 1) {
                l lVar2 = lVar;
                Result.Companion companion2 = Result.INSTANCE;
                lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                return;
            }
            l lVar3 = lVar;
            Result.Companion companion3 = Result.INSTANCE;
            Object obj2 = list.get(0);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(1);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Loh5/f0;", "reply", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature$onAudioDeviceInfoUpdate$1 */
    public static final class C02431<T> implements BasicMessageChannel.Reply {
        final /* synthetic */ String $channelName;

        public C02431(String str) {
            str = str;
        }

        @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
        public final void reply(Object obj) {
            if (!(obj instanceof List)) {
                l lVar = lVar;
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoipmpAudioApiKt.createConnectionError(str)))));
                return;
            }
            List list = (List) obj;
            if (list.size() <= 1) {
                l lVar2 = lVar;
                Result.Companion companion2 = Result.INSTANCE;
                lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                return;
            }
            l lVar3 = lVar;
            Result.Companion companion3 = Result.INSTANCE;
            Object obj2 = list.get(0);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(1);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Loh5/f0;", "reply", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature$onAudioDeviceRemove$1 */
    public static final class C02441<T> implements BasicMessageChannel.Reply {
        final /* synthetic */ String $channelName;

        public C02441(String str) {
            str = str;
        }

        @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
        public final void reply(Object obj) {
            if (!(obj instanceof List)) {
                l lVar = lVar;
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoipmpAudioApiKt.createConnectionError(str)))));
                return;
            }
            List list = (List) obj;
            if (list.size() <= 1) {
                l lVar2 = lVar;
                Result.Companion companion2 = Result.INSTANCE;
                lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                return;
            }
            l lVar3 = lVar;
            Result.Companion companion3 = Result.INSTANCE;
            Object obj2 = list.get(0);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(1);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Loh5/f0;", "reply", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature$onRecError$1 */
    public static final class C02451<T> implements BasicMessageChannel.Reply {
        final /* synthetic */ String $channelName;

        public C02451(String str) {
            str = str;
        }

        @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
        public final void reply(Object obj) {
            if (!(obj instanceof List)) {
                l lVar = lVar;
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoipmpAudioApiKt.createConnectionError(str)))));
                return;
            }
            List list = (List) obj;
            if (list.size() <= 1) {
                l lVar2 = lVar;
                Result.Companion companion2 = Result.INSTANCE;
                lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                return;
            }
            l lVar3 = lVar;
            Result.Companion companion3 = Result.INSTANCE;
            Object obj2 = list.get(0);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(1);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Loh5/f0;", "reply", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature$onRecorderStateUpdate$1 */
    public static final class C02461<T> implements BasicMessageChannel.Reply {
        final /* synthetic */ String $channelName;

        public C02461(String str) {
            str = str;
        }

        @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
        public final void reply(Object obj) {
            if (!(obj instanceof List)) {
                l lVar = lVar;
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoipmpAudioApiKt.createConnectionError(str)))));
                return;
            }
            List list = (List) obj;
            if (list.size() <= 1) {
                l lVar2 = lVar;
                Result.Companion companion2 = Result.INSTANCE;
                lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                return;
            }
            l lVar3 = lVar;
            Result.Companion companion3 = Result.INSTANCE;
            Object obj2 = list.get(0);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(1);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
        }
    }

    public ILinkVoIPAudioFlutterFeature(BinaryMessenger binaryMessenger, String messageChannelSuffix) {
        o.g(binaryMessenger, "binaryMessenger");
        o.g(messageChannelSuffix, "messageChannelSuffix");
        this.binaryMessenger = binaryMessenger;
        this.messageChannelSuffix = messageChannelSuffix;
    }

    public final void onAudioDeviceAdd(AudioRouteInfo routeInfoArg, l callback) {
        String str;
        o.g(routeInfoArg, "routeInfoArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        String str2 = "dev.flutter.pigeon.mm_auto_gen.ILinkVoIPAudioFlutterFeature.onAudioDeviceAdd" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(routeInfoArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature.onAudioDeviceAdd.1
            final /* synthetic */ String $channelName;

            public AnonymousClass1(String str22) {
                str = str22;
            }

            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = lVar;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoipmpAudioApiKt.createConnectionError(str)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = lVar;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = lVar;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onAudioDeviceInfoUpdate(AudioRouteInfo routeInfoArg, l callback) {
        String str;
        o.g(routeInfoArg, "routeInfoArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        String str2 = "dev.flutter.pigeon.mm_auto_gen.ILinkVoIPAudioFlutterFeature.onAudioDeviceInfoUpdate" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(routeInfoArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature.onAudioDeviceInfoUpdate.1
            final /* synthetic */ String $channelName;

            public C02431(String str22) {
                str = str22;
            }

            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = lVar;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoipmpAudioApiKt.createConnectionError(str)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = lVar;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = lVar;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onAudioDeviceRemove(AudioRouteInfo routeInfoArg, l callback) {
        String str;
        o.g(routeInfoArg, "routeInfoArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        String str2 = "dev.flutter.pigeon.mm_auto_gen.ILinkVoIPAudioFlutterFeature.onAudioDeviceRemove" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(routeInfoArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature.onAudioDeviceRemove.1
            final /* synthetic */ String $channelName;

            public C02441(String str22) {
                str = str22;
            }

            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = lVar;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoipmpAudioApiKt.createConnectionError(str)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = lVar;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = lVar;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onRecError(l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        String str2 = "dev.flutter.pigeon.mm_auto_gen.ILinkVoIPAudioFlutterFeature.onRecError" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(null, new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature.onRecError.1
            final /* synthetic */ String $channelName;

            public C02451(String str22) {
                str = str22;
            }

            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = lVar;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoipmpAudioApiKt.createConnectionError(str)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = lVar;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = lVar;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public final void onRecorderStateUpdate(boolean z16, l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        String str2 = "dev.flutter.pigeon.mm_auto_gen.ILinkVoIPAudioFlutterFeature.onRecorderStateUpdate" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Boolean.valueOf(z16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature.onRecorderStateUpdate.1
            final /* synthetic */ String $channelName;

            public C02461(String str22) {
                str = str22;
            }

            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = lVar;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(VoipmpAudioApiKt.createConnectionError(str)))));
                    return;
                }
                List list = (List) obj;
                if (list.size() <= 1) {
                    l lVar2 = lVar;
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(f0.f319900a)));
                    return;
                }
                l lVar3 = lVar;
                Result.Companion companion3 = Result.INSTANCE;
                Object obj2 = list.get(0);
                o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = list.get(1);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                lVar3.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))))));
            }
        });
    }

    public /* synthetic */ ILinkVoIPAudioFlutterFeature(BinaryMessenger binaryMessenger, String str, int i16, i iVar) {
        this(binaryMessenger, (i16 & 2) != 0 ? "" : str);
    }
}
