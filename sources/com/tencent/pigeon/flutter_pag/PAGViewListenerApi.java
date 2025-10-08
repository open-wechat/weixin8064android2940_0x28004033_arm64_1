package com.tencent.pigeon.flutter_pag;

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

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0019\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0016\u0010\u0017J(\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J(\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004J8\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/pigeon/flutter_pag/PAGViewListenerApi;", "", "", "pagIdArg", "Lkotlin/Function1;", "Lkotlin/Result;", "Loh5/f0;", "callback", "onAnimationUpdate", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "widthArg", "heightArg", "onPagSizeReady", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "", "messageChannelSuffix", "Ljava/lang/String;", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class PAGViewListenerApi {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final g codec$delegate = h.a(PAGViewListenerApi$Companion$codec$2.INSTANCE);
    private final BinaryMessenger binaryMessenger;
    private final String messageChannelSuffix;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\b\u0010\tR#\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n"}, d2 = {"Lcom/tencent/pigeon/flutter_pag/PAGViewListenerApi$Companion;", "", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) PAGViewListenerApi.codec$delegate.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Loh5/f0;", "reply", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.pigeon.flutter_pag.PAGViewListenerApi$onAnimationCancel$1 */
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
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(FlutterPagPagMessagePigeonKt.createConnectionError(str)))));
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
    /* renamed from: com.tencent.pigeon.flutter_pag.PAGViewListenerApi$onAnimationEnd$1 */
    public static final class C01781<T> implements BasicMessageChannel.Reply {
        final /* synthetic */ String $channelName;

        public C01781(String str) {
            str = str;
        }

        @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
        public final void reply(Object obj) {
            if (!(obj instanceof List)) {
                l lVar = lVar;
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(FlutterPagPagMessagePigeonKt.createConnectionError(str)))));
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
    /* renamed from: com.tencent.pigeon.flutter_pag.PAGViewListenerApi$onAnimationRepeat$1 */
    public static final class C01791<T> implements BasicMessageChannel.Reply {
        final /* synthetic */ String $channelName;

        public C01791(String str) {
            str = str;
        }

        @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
        public final void reply(Object obj) {
            if (!(obj instanceof List)) {
                l lVar = lVar;
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(FlutterPagPagMessagePigeonKt.createConnectionError(str)))));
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
    /* renamed from: com.tencent.pigeon.flutter_pag.PAGViewListenerApi$onAnimationStart$1 */
    public static final class C01801<T> implements BasicMessageChannel.Reply {
        final /* synthetic */ String $channelName;

        public C01801(String str) {
            str = str;
        }

        @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
        public final void reply(Object obj) {
            if (!(obj instanceof List)) {
                l lVar = lVar;
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(FlutterPagPagMessagePigeonKt.createConnectionError(str)))));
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
    /* renamed from: com.tencent.pigeon.flutter_pag.PAGViewListenerApi$onAnimationUpdate$1 */
    public static final class C01811<T> implements BasicMessageChannel.Reply {
        final /* synthetic */ String $channelName;

        public C01811(String str) {
            str = str;
        }

        @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
        public final void reply(Object obj) {
            if (!(obj instanceof List)) {
                l lVar = lVar;
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(FlutterPagPagMessagePigeonKt.createConnectionError(str)))));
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
    /* renamed from: com.tencent.pigeon.flutter_pag.PAGViewListenerApi$onPagSizeReady$1 */
    public static final class C01821<T> implements BasicMessageChannel.Reply {
        final /* synthetic */ String $channelName;

        public C01821(String str) {
            str = str;
        }

        @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
        public final void reply(Object obj) {
            if (!(obj instanceof List)) {
                l lVar = lVar;
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(FlutterPagPagMessagePigeonKt.createConnectionError(str)))));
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

    public PAGViewListenerApi(BinaryMessenger binaryMessenger, String messageChannelSuffix) {
        o.g(binaryMessenger, "binaryMessenger");
        o.g(messageChannelSuffix, "messageChannelSuffix");
        this.binaryMessenger = binaryMessenger;
        this.messageChannelSuffix = messageChannelSuffix;
    }

    public final void onAnimationCancel(long j16, l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        String str2 = "dev.flutter.pigeon.mm_auto_gen.PAGViewListenerApi.onAnimationCancel" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Long.valueOf(j16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_pag.PAGViewListenerApi.onAnimationCancel.1
            final /* synthetic */ String $channelName;

            public AnonymousClass1(String str22) {
                str = str22;
            }

            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = lVar;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(FlutterPagPagMessagePigeonKt.createConnectionError(str)))));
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

    public final void onAnimationEnd(long j16, l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        String str2 = "dev.flutter.pigeon.mm_auto_gen.PAGViewListenerApi.onAnimationEnd" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Long.valueOf(j16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_pag.PAGViewListenerApi.onAnimationEnd.1
            final /* synthetic */ String $channelName;

            public C01781(String str22) {
                str = str22;
            }

            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = lVar;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(FlutterPagPagMessagePigeonKt.createConnectionError(str)))));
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

    public final void onAnimationRepeat(long j16, l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        String str2 = "dev.flutter.pigeon.mm_auto_gen.PAGViewListenerApi.onAnimationRepeat" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Long.valueOf(j16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_pag.PAGViewListenerApi.onAnimationRepeat.1
            final /* synthetic */ String $channelName;

            public C01791(String str22) {
                str = str22;
            }

            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = lVar;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(FlutterPagPagMessagePigeonKt.createConnectionError(str)))));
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

    public final void onAnimationStart(long j16, l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        String str2 = "dev.flutter.pigeon.mm_auto_gen.PAGViewListenerApi.onAnimationStart" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Long.valueOf(j16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_pag.PAGViewListenerApi.onAnimationStart.1
            final /* synthetic */ String $channelName;

            public C01801(String str22) {
                str = str22;
            }

            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = lVar;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(FlutterPagPagMessagePigeonKt.createConnectionError(str)))));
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

    public final void onAnimationUpdate(long j16, l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        String str2 = "dev.flutter.pigeon.mm_auto_gen.PAGViewListenerApi.onAnimationUpdate" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(b0.c(Long.valueOf(j16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_pag.PAGViewListenerApi.onAnimationUpdate.1
            final /* synthetic */ String $channelName;

            public C01811(String str22) {
                str = str22;
            }

            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = lVar;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(FlutterPagPagMessagePigeonKt.createConnectionError(str)))));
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

    public final void onPagSizeReady(long j16, long j17, long j18, l callback) {
        String str;
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        String str2 = "dev.flutter.pigeon.mm_auto_gen.PAGViewListenerApi.onPagSizeReady" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(c0.i(Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.flutter_pag.PAGViewListenerApi.onPagSizeReady.1
            final /* synthetic */ String $channelName;

            public C01821(String str22) {
                str = str22;
            }

            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = lVar;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(FlutterPagPagMessagePigeonKt.createConnectionError(str)))));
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

    public /* synthetic */ PAGViewListenerApi(BinaryMessenger binaryMessenger, String str, int i16, i iVar) {
        this(binaryMessenger, (i16 & 2) != 0 ? "" : str);
    }
}
