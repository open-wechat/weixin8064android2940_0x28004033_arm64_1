package com.tencent.pigeon.ting;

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

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u0017\u0010\u0018J(\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J@\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J \u0010\u000f\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J \u0010\u0010\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/pigeon/ting/VoiceRecognitionCallback;", "", "Lcom/tencent/pigeon/ting/VoiceRecognitionResult;", "resultArg", "Lkotlin/Function1;", "Lkotlin/Result;", "Loh5/f0;", "callback", "onResult", "", "errTypeArg", "errCodeArg", "localCodeArg", "voiceidArg", "onError", "onRecordFinished", "onRecognizeFinished", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "", "messageChannelSuffix", "Ljava/lang/String;", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class VoiceRecognitionCallback {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final g codec$delegate = h.a(VoiceRecognitionCallback$Companion$codec$2.INSTANCE);
    private final BinaryMessenger binaryMessenger;
    private final String messageChannelSuffix;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\b\u0010\tR#\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n"}, d2 = {"Lcom/tencent/pigeon/ting/VoiceRecognitionCallback$Companion;", "", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) VoiceRecognitionCallback.codec$delegate.getValue();
        }
    }

    public VoiceRecognitionCallback(BinaryMessenger binaryMessenger, String messageChannelSuffix) {
        o.g(binaryMessenger, "binaryMessenger");
        o.g(messageChannelSuffix, "messageChannelSuffix");
        this.binaryMessenger = binaryMessenger;
        this.messageChannelSuffix = messageChannelSuffix;
    }

    public final void onError(long j16, long j17, long j18, long j19, final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoiceRecognitionCallback.onError" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(c0.i(Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.ting.VoiceRecognitionCallback.onError.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(TingVoiceRecognitionApiKt.createConnectionError(str2)))));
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

    public final void onRecognizeFinished(final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoiceRecognitionCallback.onRecognizeFinished" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(null, new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.ting.VoiceRecognitionCallback.onRecognizeFinished.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(TingVoiceRecognitionApiKt.createConnectionError(str2)))));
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

    public final void onRecordFinished(final l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoiceRecognitionCallback.onRecordFinished" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(null, new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.ting.VoiceRecognitionCallback.onRecordFinished.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(TingVoiceRecognitionApiKt.createConnectionError(str2)))));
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

    public final void onResult(VoiceRecognitionResult resultArg, final l callback) {
        String str;
        o.g(resultArg, "resultArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.VoiceRecognitionCallback.onResult" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(resultArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.ting.VoiceRecognitionCallback.onResult.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(TingVoiceRecognitionApiKt.createConnectionError(str2)))));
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

    public /* synthetic */ VoiceRecognitionCallback(BinaryMessenger binaryMessenger, String str, int i16, i iVar) {
        this(binaryMessenger, (i16 & 2) != 0 ? "" : str);
    }
}
