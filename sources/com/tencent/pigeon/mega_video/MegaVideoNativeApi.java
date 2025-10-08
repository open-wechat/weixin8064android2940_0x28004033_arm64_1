package com.tencent.pigeon.mega_video;

import com.google.android.gms.dynamite.ProviderConstants;
import gl.d4;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import ph5.b0;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u0000 )2\u00020\u0001:\u0001)J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H&J.\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u000eH&J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\nH&J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H&J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\nH&J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\nH&J\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\nH&J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001cH&J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH&J,\u0010\"\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 H&J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0002H&J#\u0010&\u001a\u0004\u0018\u00010\u00132\b\u0010%\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\nH&\u00a2\u0006\u0004\b&\u0010'J\u001a\u0010(\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\nH&\u00a8\u0006*\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/pigeon/mega_video/MegaVideoNativeApi;", "", "", "checkroomTicket", "", "openParamsBytes", "Loh5/f0;", "openFeedPlayerDetail", "ticket", "openWatchLaterList", "", "type", "Lcom/tencent/pigeon/mega_video/MegaVideoFeedInfo;", "feed", "", "params", "openKitchen", "orientation", "setOnceOrientation", "", "isHandled", "didGetGestureEvent", "playSessionId", "commentscene", "updatePlaySessionId", "playerId", "minimize", "showSharePanel", "Lcom/tencent/pigeon/mega_video/MegaMainFeedListContext;", "getInitMainFeedListContext", "showLastExitFeedHint", "starContext", "Lcom/tencent/pigeon/mega_video/LVSnapshotInfo;", "snapshotInfo", "markStar", d4.COL_ID, "updateStarInfo", "starId", "isStarred", "(Ljava/lang/String;J)Ljava/lang/Boolean;", "removeStar", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public interface MegaVideoNativeApi {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R#\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/pigeon/mega_video/MegaVideoNativeApi$Companion;", "", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lcom/tencent/pigeon/mega_video/MegaVideoNativeApi;", ProviderConstants.API_PATH, "", "messageChannelSuffix", "Loh5/f0;", "setUp", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: codec$delegate, reason: from kotlin metadata */
        private static final g codec = h.a(MegaVideoNativeApi$Companion$codec$2.INSTANCE);

        private Companion() {
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MegaVideoNativeApi megaVideoNativeApi, String str, int i16, Object obj) {
            if ((i16 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, megaVideoNativeApi, str);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final MegaVideoNativeApi megaVideoNativeApi, String messageChannelSuffix) {
            o.g(binaryMessenger, "binaryMessenger");
            o.g(messageChannelSuffix, "messageChannelSuffix");
            String strConcat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.openFeedPlayerDetail" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$1$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.ByteArray");
                        try {
                            megaVideoNativeApi.openFeedPlayerDetail(str, (byte[]) obj3);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.openWatchLaterList" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$2$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            megaVideoNativeApi.openWatchLaterList((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.openKitchen" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$3$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        MegaVideoFeedInfo megaVideoFeedInfo = (MegaVideoFeedInfo) list.get(1);
                        Object obj3 = list.get(2);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        try {
                            megaVideoNativeApi.openKitchen(jLongValue, megaVideoFeedInfo, (Map) obj3);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.setOnceOrientation" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$4$1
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
                            megaVideoNativeApi.setOnceOrientation(jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.didGetGestureEvent" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$5$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            megaVideoNativeApi.didGetGestureEvent(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.updatePlaySessionId" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$6$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        try {
                            megaVideoNativeApi.updatePlaySessionId(str, jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.minimize" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$7$1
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
                            megaVideoNativeApi.minimize(jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.showSharePanel" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$8$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.mega_video.MegaVideoFeedInfo");
                        MegaVideoFeedInfo megaVideoFeedInfo = (MegaVideoFeedInfo) obj2;
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        try {
                            megaVideoNativeApi.showSharePanel(megaVideoFeedInfo, jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.getInitMainFeedListContext" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$9$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(megaVideoNativeApi.getInitMainFeedListContext());
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.showLastExitFeedHint" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$10$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.mega_video.MegaVideoFeedInfo");
                        try {
                            megaVideoNativeApi.showLastExitFeedHint((MegaVideoFeedInfo) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.markStar" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$11$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.mega_video.MegaVideoFeedInfo");
                        MegaVideoFeedInfo megaVideoFeedInfo = (MegaVideoFeedInfo) obj2;
                        byte[] bArr = (byte[]) list.get(1);
                        Object obj3 = list.get(2);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        try {
                            megaVideoNativeApi.markStar(megaVideoFeedInfo, bArr, jLongValue, (LVSnapshotInfo) list.get(3));
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.updateStarInfo" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$12$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            megaVideoNativeApi.updateStarInfo((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.isStarred" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$13$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        String str = (String) list.get(0);
                        Object obj2 = list.get(1);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        try {
                            listWrapError = b0.c(megaVideoNativeApi.isStarred(str, jLongValue));
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.MegaVideoNativeApi.removeStar" + strConcat, getCodec());
            if (megaVideoNativeApi != null) {
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.mega_video.MegaVideoNativeApi$Companion$setUp$14$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        String str = (String) list.get(0);
                        Object obj2 = list.get(1);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        try {
                            megaVideoNativeApi.removeStar(str, jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = MegaVideoNativePigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
        }
    }

    void didGetGestureEvent(boolean z16);

    MegaMainFeedListContext getInitMainFeedListContext();

    Boolean isStarred(String starId, long commentscene);

    void markStar(MegaVideoFeedInfo megaVideoFeedInfo, byte[] bArr, long j16, LVSnapshotInfo lVSnapshotInfo);

    void minimize(long j16);

    void openFeedPlayerDetail(String str, byte[] bArr);

    void openKitchen(long j16, MegaVideoFeedInfo megaVideoFeedInfo, Map<String, ? extends Object> map);

    void openWatchLaterList(String str);

    void removeStar(String str, long j16);

    void setOnceOrientation(long j16);

    void showLastExitFeedHint(MegaVideoFeedInfo megaVideoFeedInfo);

    void showSharePanel(MegaVideoFeedInfo megaVideoFeedInfo, long j16);

    void updatePlaySessionId(String str, long j16);

    void updateStarInfo(String str);
}
