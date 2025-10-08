package com.tencent.pigeon.ting;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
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

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016J\\\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\b2\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u000f0\rH&JL\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u000f0\rH&J\b\u0010\u0015\u001a\u00020\u000fH&\u00a8\u0006\u0017\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/pigeon/ting/TingInsertedContentApi;", "", "", "userName", "", "percentHeight", "", "listenItemData", "", "tabType", "requestScene", TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, "followScene", "Lkotlin/Function1;", "Lkotlin/Result;", "Loh5/f0;", "callback", "showFinderProfileDialog", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "sceneNote", "showBizProfileDialog", "closeProfileDialog", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public interface TingInsertedContentApi {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R#\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/pigeon/ting/TingInsertedContentApi$Companion;", "", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lcom/tencent/pigeon/ting/TingInsertedContentApi;", ProviderConstants.API_PATH, "", "messageChannelSuffix", "Loh5/f0;", "setUp", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: codec$delegate, reason: from kotlin metadata */
        private static final g codec = h.a(TingInsertedContentApi$Companion$codec$2.INSTANCE);

        private Companion() {
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, TingInsertedContentApi tingInsertedContentApi, String str, int i16, Object obj) {
            if ((i16 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, tingInsertedContentApi, str);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final TingInsertedContentApi tingInsertedContentApi, String messageChannelSuffix) {
            o.g(binaryMessenger, "binaryMessenger");
            o.g(messageChannelSuffix, "messageChannelSuffix");
            String strConcat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingInsertedContentApi.showFinderProfileDialog" + strConcat, getCodec());
            if (tingInsertedContentApi != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingInsertedContentApi$Companion$setUp$1$1

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Result;", "Loh5/f0;", "result", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingInsertedContentApi$Companion$setUp$1$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m261invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m261invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingInsertedContentPigeonKt.wrapError(thM314exceptionOrNullimpl));
                            } else {
                                this.$reply.reply(TingInsertedContentPigeonKt.wrapResult(null));
                            }
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        long jLongValue3;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Double");
                        double dDoubleValue = ((Double) obj3).doubleValue();
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj4;
                        Object obj5 = list.get(3);
                        if (obj5 instanceof Integer) {
                            jLongValue = ((Number) obj5).intValue();
                        } else {
                            o.e(obj5, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj5).longValue();
                        }
                        long j16 = jLongValue;
                        Object obj6 = list.get(4);
                        if (obj6 instanceof Integer) {
                            jLongValue2 = ((Number) obj6).intValue();
                        } else {
                            o.e(obj6, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj6).longValue();
                        }
                        long j17 = jLongValue2;
                        String str2 = (String) list.get(5);
                        Object obj7 = list.get(6);
                        if (obj7 instanceof Integer) {
                            jLongValue3 = ((Number) obj7).intValue();
                        } else {
                            o.e(obj7, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue3 = ((Long) obj7).longValue();
                        }
                        tingInsertedContentApi.showFinderProfileDialog(str, dDoubleValue, bArr, j16, j17, str2, jLongValue3, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingInsertedContentApi.showBizProfileDialog" + strConcat, getCodec());
            if (tingInsertedContentApi != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingInsertedContentApi$Companion$setUp$2$1

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Result;", "Loh5/f0;", "result", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingInsertedContentApi$Companion$setUp$2$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m262invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m262invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingInsertedContentPigeonKt.wrapError(thM314exceptionOrNullimpl));
                            } else {
                                this.$reply.reply(TingInsertedContentPigeonKt.wrapResult(null));
                            }
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Double");
                        double dDoubleValue = ((Double) obj3).doubleValue();
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj4;
                        Object obj5 = list.get(3);
                        if (obj5 instanceof Integer) {
                            jLongValue = ((Number) obj5).intValue();
                        } else {
                            o.e(obj5, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj5).longValue();
                        }
                        tingInsertedContentApi.showBizProfileDialog(str, dDoubleValue, bArr, jLongValue, (String) list.get(4), new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingInsertedContentApi.closeProfileDialog" + strConcat, getCodec());
            if (tingInsertedContentApi != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingInsertedContentApi$Companion$setUp$3$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            tingInsertedContentApi.closeProfileDialog();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingInsertedContentPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
        }
    }

    void closeProfileDialog();

    void showBizProfileDialog(String str, double d16, byte[] bArr, long j16, String str2, l lVar);

    void showFinderProfileDialog(String str, double d16, byte[] bArr, long j16, long j17, String str2, long j18, l lVar);
}
