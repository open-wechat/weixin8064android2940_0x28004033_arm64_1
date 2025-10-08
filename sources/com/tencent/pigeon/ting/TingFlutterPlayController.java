package com.tencent.pigeon.ting;

import com.tencent.tav.core.AssetExtension;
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
import ph5.c0;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0019\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u00a2\u0006\u0004\b\u0018\u0010\u0019J0\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006J6\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006J0\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/pigeon/ting/TingFlutterPlayController;", "", "", "tingItemDataArg", "Lcom/tencent/pigeon/ting/TingItemExt;", "itemExtArg", "Lkotlin/Function1;", "Lkotlin/Result;", "Loh5/f0;", "callback", AssetExtension.SCENE_PLAY, "", "tingItemsDataArg", "playList", "", "listenIdArg", "", "isLikeArg", "onNativeLikeOp", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "messageChannelSuffix", "Ljava/lang/String;", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class TingFlutterPlayController {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final g codec$delegate = h.a(TingFlutterPlayController$Companion$codec$2.INSTANCE);
    private final BinaryMessenger binaryMessenger;
    private final String messageChannelSuffix;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\b\u0010\tR#\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n"}, d2 = {"Lcom/tencent/pigeon/ting/TingFlutterPlayController$Companion;", "", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) TingFlutterPlayController.codec$delegate.getValue();
        }
    }

    public TingFlutterPlayController(BinaryMessenger binaryMessenger, String messageChannelSuffix) {
        o.g(binaryMessenger, "binaryMessenger");
        o.g(messageChannelSuffix, "messageChannelSuffix");
        this.binaryMessenger = binaryMessenger;
        this.messageChannelSuffix = messageChannelSuffix;
    }

    public final void onNativeLikeOp(String listenIdArg, boolean z16, final l callback) {
        String str;
        o.g(listenIdArg, "listenIdArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.TingFlutterPlayController.onNativeLikeOp" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(c0.i(listenIdArg, Boolean.valueOf(z16)), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.ting.TingFlutterPlayController.onNativeLikeOp.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(TingPigeonKt.createConnectionError(str2)))));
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

    public final void play(byte[] tingItemDataArg, TingItemExt itemExtArg, final l callback) {
        String str;
        o.g(tingItemDataArg, "tingItemDataArg");
        o.g(itemExtArg, "itemExtArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.TingFlutterPlayController.play" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(c0.i(tingItemDataArg, itemExtArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.ting.TingFlutterPlayController.play.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(TingPigeonKt.createConnectionError(str2)))));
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

    public final void playList(List<byte[]> tingItemsDataArg, TingItemExt itemExtArg, final l callback) {
        String str;
        o.g(tingItemsDataArg, "tingItemsDataArg");
        o.g(itemExtArg, "itemExtArg");
        o.g(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.mm_auto_gen.TingFlutterPlayController.playList" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(c0.i(tingItemsDataArg, itemExtArg), new BasicMessageChannel.Reply() { // from class: com.tencent.pigeon.ting.TingFlutterPlayController.playList.1
            @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
            public final void reply(Object obj) {
                if (!(obj instanceof List)) {
                    l lVar = callback;
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(TingPigeonKt.createConnectionError(str2)))));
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

    public /* synthetic */ TingFlutterPlayController(BinaryMessenger binaryMessenger, String str, int i16, i iVar) {
        this(binaryMessenger, (i16 & 2) != 0 ? "" : str);
    }
}
