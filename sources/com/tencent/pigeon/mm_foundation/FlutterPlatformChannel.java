package com.tencent.pigeon.mm_foundation;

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

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\t\u001a\u00020\u0004H&J\b\u0010\n\u001a\u00020\u0002H&\u00a8\u0006\f\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/FlutterPlatformChannel;", "", "", "getAppVersion", "", "force", "Loh5/f0;", "lightVibrate", "mediumVibrate", "isScreenOn", "getWeChatRevision", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public interface FlutterPlatformChannel {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R#\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/FlutterPlatformChannel$Companion;", "", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lcom/tencent/pigeon/mm_foundation/FlutterPlatformChannel;", ProviderConstants.API_PATH, "", "messageChannelSuffix", "Loh5/f0;", "setUp", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: codec$delegate, reason: from kotlin metadata */
        private static final g codec = h.a(FlutterPlatformChannel$Companion$codec$2.INSTANCE);

        private Companion() {
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, FlutterPlatformChannel flutterPlatformChannel, String str, int i16, Object obj) {
            if ((i16 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, flutterPlatformChannel, str);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final FlutterPlatformChannel flutterPlatformChannel, String messageChannelSuffix) {
            o.g(binaryMessenger, "binaryMessenger");
            o.g(messageChannelSuffix, "messageChannelSuffix");
            String strConcat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.FlutterPlatformChannel.getAppVersion" + strConcat, getCodec());
            if (flutterPlatformChannel != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mm_foundation.FlutterPlatformChannel$Companion$setUp$1$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(flutterPlatformChannel.getAppVersion());
                        } catch (Throwable th6) {
                            listWrapError = MmFoundationPlatformPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.FlutterPlatformChannel.lightVibrate" + strConcat, getCodec());
            if (flutterPlatformChannel != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mm_foundation.FlutterPlatformChannel$Companion$setUp$2$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            flutterPlatformChannel.lightVibrate(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MmFoundationPlatformPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.FlutterPlatformChannel.mediumVibrate" + strConcat, getCodec());
            if (flutterPlatformChannel != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mm_foundation.FlutterPlatformChannel$Companion$setUp$3$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            flutterPlatformChannel.mediumVibrate(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MmFoundationPlatformPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.FlutterPlatformChannel.isScreenOn" + strConcat, getCodec());
            if (flutterPlatformChannel != null) {
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mm_foundation.FlutterPlatformChannel$Companion$setUp$4$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(flutterPlatformChannel.isScreenOn()));
                        } catch (Throwable th6) {
                            listWrapError = MmFoundationPlatformPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.FlutterPlatformChannel.getWeChatRevision" + strConcat, getCodec());
            if (flutterPlatformChannel != null) {
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mm_foundation.FlutterPlatformChannel$Companion$setUp$5$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(flutterPlatformChannel.getWeChatRevision());
                        } catch (Throwable th6) {
                            listWrapError = MmFoundationPlatformPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
        }
    }

    String getAppVersion();

    String getWeChatRevision();

    boolean isScreenOn();

    void lightVibrate(boolean z16);

    void mediumVibrate(boolean z16);
}
