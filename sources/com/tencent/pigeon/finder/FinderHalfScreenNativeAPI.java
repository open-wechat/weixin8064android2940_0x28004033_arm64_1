package com.tencent.pigeon.finder;

import com.google.android.gms.dynamite.ProviderConstants;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import ph5.b0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H&J\u0016\u0010\u000e\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&\u00a8\u0006\u0010\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/pigeon/finder/FinderHalfScreenNativeAPI;", "", "", "height", "Loh5/f0;", "updateHalfScreenContentHeight", "", "animated", "cancelHalfScreen", "prevent", "updateDragPreventState", "", "Lcom/tencent/pigeon/finder/FlutterRect;", "areas", "updatePreventDragArea", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public interface FinderHalfScreenNativeAPI {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R#\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/pigeon/finder/FinderHalfScreenNativeAPI$Companion;", "", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lcom/tencent/pigeon/finder/FinderHalfScreenNativeAPI;", ProviderConstants.API_PATH, "", "messageChannelSuffix", "Loh5/f0;", "setUp", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: codec$delegate, reason: from kotlin metadata */
        private static final g codec = h.a(FinderHalfScreenNativeAPI$Companion$codec$2.INSTANCE);

        private Companion() {
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, FinderHalfScreenNativeAPI finderHalfScreenNativeAPI, String str, int i16, Object obj) {
            if ((i16 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, finderHalfScreenNativeAPI, str);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final FinderHalfScreenNativeAPI finderHalfScreenNativeAPI, String messageChannelSuffix) {
            o.g(binaryMessenger, "binaryMessenger");
            o.g(messageChannelSuffix, "messageChannelSuffix");
            String strConcat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.FinderHalfScreenNativeAPI.updateHalfScreenContentHeight" + strConcat, getCodec());
            if (finderHalfScreenNativeAPI != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.finder.FinderHalfScreenNativeAPI$Companion$setUp$1$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Double");
                        try {
                            finderHalfScreenNativeAPI.updateHalfScreenContentHeight(((Double) obj2).doubleValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = FinderPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.FinderHalfScreenNativeAPI.cancelHalfScreen" + strConcat, getCodec());
            if (finderHalfScreenNativeAPI != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.finder.FinderHalfScreenNativeAPI$Companion$setUp$2$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            finderHalfScreenNativeAPI.cancelHalfScreen(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = FinderPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.FinderHalfScreenNativeAPI.updateDragPreventState" + strConcat, getCodec());
            if (finderHalfScreenNativeAPI != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.finder.FinderHalfScreenNativeAPI$Companion$setUp$3$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            finderHalfScreenNativeAPI.updateDragPreventState(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = FinderPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.FinderHalfScreenNativeAPI.updatePreventDragArea" + strConcat, getCodec());
            if (finderHalfScreenNativeAPI != null) {
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.finder.FinderHalfScreenNativeAPI$Companion$setUp$4$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.tencent.pigeon.finder.FlutterRect>");
                        try {
                            finderHalfScreenNativeAPI.updatePreventDragArea((List) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = FinderPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
        }
    }

    void cancelHalfScreen(boolean z16);

    void updateDragPreventState(boolean z16);

    void updateHalfScreenContentHeight(double d16);

    void updatePreventDragArea(List<FlutterRect> list);
}
