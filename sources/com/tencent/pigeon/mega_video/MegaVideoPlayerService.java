package com.tencent.pigeon.mega_video;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.tav.core.AssetExtension;
import di5.l;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.g;
import oh5.h;
import ph5.b0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J:\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u000b0\bH&J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H&\u00a8\u0006\u0015\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/pigeon/mega_video/MegaVideoPlayerService;", "", "Lcom/tencent/pigeon/mega_video/MegaVideoPlayItem;", "playItem", "", "autoPlay", "", "playOffset", "Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/tencent/pigeon/mega_video/MegaVideoPlayerTextureInfo;", "Loh5/f0;", "callback", "createPlayerTexture", "playerId", "release", AssetExtension.SCENE_PLAY, "stop", "pause", "getCurrentPlayMs", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public interface MegaVideoPlayerService {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R#\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/pigeon/mega_video/MegaVideoPlayerService$Companion;", "", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lcom/tencent/pigeon/mega_video/MegaVideoPlayerService;", ProviderConstants.API_PATH, "", "messageChannelSuffix", "Loh5/f0;", "setUp", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: codec$delegate, reason: from kotlin metadata */
        private static final g codec = h.a(MegaVideoPlayerService$Companion$codec$2.INSTANCE);

        private Companion() {
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MegaVideoPlayerService megaVideoPlayerService, String str, int i16, Object obj) {
            if ((i16 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, megaVideoPlayerService, str);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final MegaVideoPlayerService megaVideoPlayerService, String messageChannelSuffix) {
            o.g(binaryMessenger, "binaryMessenger");
            o.g(messageChannelSuffix, "messageChannelSuffix");
            String strConcat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoPlayerService.createPlayerTexture" + strConcat, getCodec());
            if (megaVideoPlayerService != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoPlayerService$Companion$setUp$1$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/mega_video/MegaVideoPlayerTextureInfo;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.mega_video.MegaVideoPlayerService$Companion$setUp$1$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m238invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m238invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(MegaVideoPlayerPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(MegaVideoPlayerPigeonKt.wrapResult((MegaVideoPlayerTextureInfo) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.mega_video.MegaVideoPlayItem");
                        MegaVideoPlayItem megaVideoPlayItem = (MegaVideoPlayItem) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                        Object obj4 = list.get(2);
                        if (obj4 instanceof Integer) {
                            jLongValue = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj4).longValue();
                        }
                        megaVideoPlayerService.createPlayerTexture(megaVideoPlayItem, zBooleanValue, jLongValue, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoPlayerService.release" + strConcat, getCodec());
            if (megaVideoPlayerService != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoPlayerService$Companion$setUp$2$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        try {
                            megaVideoPlayerService.release(jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoPlayerPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoPlayerService.play" + strConcat, getCodec());
            if (megaVideoPlayerService != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoPlayerService$Companion$setUp$3$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        try {
                            megaVideoPlayerService.play(jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoPlayerPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoPlayerService.stop" + strConcat, getCodec());
            if (megaVideoPlayerService != null) {
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoPlayerService$Companion$setUp$4$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        try {
                            megaVideoPlayerService.stop(jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoPlayerPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoPlayerService.pause" + strConcat, getCodec());
            if (megaVideoPlayerService != null) {
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoPlayerService$Companion$setUp$5$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        try {
                            megaVideoPlayerService.pause(jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoPlayerPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoPlayerService.getCurrentPlayMs" + strConcat, getCodec());
            if (megaVideoPlayerService != null) {
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoPlayerService$Companion$setUp$6$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        try {
                            listWrapError = b0.c(Long.valueOf(megaVideoPlayerService.getCurrentPlayMs(jLongValue)));
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoPlayerPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
        }
    }

    void createPlayerTexture(MegaVideoPlayItem megaVideoPlayItem, boolean z16, long j16, l lVar);

    long getCurrentPlayMs(long playerId);

    void pause(long j16);

    void play(long j16);

    void release(long j16);

    void stop(long j16);
}
