package com.tencent.pigeon.voipmp;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.pigeon.voipmp.ShutdownCode;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.l;
import gl.d4;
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

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\bf\u0018\u0000 S2\u00020\u0001:\u0001SJ0\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH&J>\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH&J\b\u0010\u000f\u001a\u00020\nH&J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0004H&J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0004H&J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0018\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0016\u0010\u0017\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\fH&J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0002H&J\b\u0010\u001a\u001a\u00020\nH&J\b\u0010\u001b\u001a\u00020\nH&J\u0010\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0004H&J\b\u0010\u001e\u001a\u00020\u0004H&J\b\u0010\u001f\u001a\u00020\u0004H&J\u0018\u0010!\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0004H&J\"\u0010%\u001a\u00020\n2\u0018\u0010$\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0#\u0012\u0004\u0012\u00020\n0\"H&J\u0010\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0004H&J\b\u0010(\u001a\u00020\nH&J \u0010*\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004H&J\b\u0010+\u001a\u00020\nH&J\b\u0010,\u001a\u00020\nH&J\b\u0010-\u001a\u00020\nH&J\u0010\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u0004H&J\u0010\u00102\u001a\u00020\n2\u0006\u00101\u001a\u000200H&J\u0010\u00104\u001a\u00020\n2\u0006\u00103\u001a\u00020\u0002H&J\b\u00105\u001a\u00020\nH&J,\u00107\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\b2\u001a\u0010$\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001060#\u0012\u0004\u0012\u00020\n0\"H&J\u0018\u00108\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u00109\u001a\u00020\nH&J\u0010\u0010;\u001a\u00020\n2\u0006\u0010:\u001a\u00020\bH&J\u0012\u0010=\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010\bH&J\u0010\u0010>\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0004H&J@\u0010C\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010B\u001a\u00020\u0002H&J0\u0010F\u001a\u00020\n2\u0006\u0010?\u001a\u00020\b2\u0006\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&J \u0010I\u001a\u00020\n2\u0006\u0010?\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010H\u001a\u00020GH&J\b\u0010J\u001a\u00020\u0004H&J\u0010\u0010K\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010L\u001a\u00020\u0004H&J\b\u0010M\u001a\u00020\u0004H&J\b\u0010N\u001a\u00020\nH&J\b\u0010O\u001a\u00020\nH&J6\u0010Q\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010P\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH&J\u0018\u0010R\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H&\u00a8\u0006T\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/pigeon/voipmp/ILInkVoIPPlatformFeature;", "", "", "selfMid", "", "videoCall", "roomKey", "roomId", "", "toUser", "Loh5/f0;", "launchFloatCardOrPage", "", "participant", "launchMTFloatCardOrPage", "dismissFloatCard", "isMultitalk", "launchPage", "launchNewPage", "launchSmallWindow", d4.COL_USERNAME, "launchService", "inTalkingUsers", "launchContactPage", "mid", "bindSelfMid", "startCamera", "startRender", "vbon", "setVirtualBackground", "checkVirtualBackgroundState", "cameraOn", "isVideoMode", "checkILinkNewInComingSupport", "Lkotlin/Function1;", "Lkotlin/Result;", "callback", "exchangeCamera", "pause", "pauseCamera", "closeCamera", "outCall", "startRing", "stopRing", "pauseRing", "resumeRing", "speakerOn", "endRing", "Lcom/tencent/pigeon/voipmp/TalkInfo;", "talkInfo", "updateTalkingState", "roomType", "updateMultitalkMode", "shutdownEngine", "Lcom/tencent/pigeon/voipmp/RingtoneInfo;", "getRingtoneInfo", "onClickRingtoneButton", "hideRingtoneDialog", "callerUsername", "showFinishCallFloatCard", "verificationUrl", "showTalkingUnSafe", "showNotFriend", "caller", "timeInSec", "inviteId", "msgType", "insertMsg", "userList", "beforeEnd", "insertVoipDetailMsg", "Lcom/tencent/pigeon/voipmp/ShutdownCode;", TPReportKeys.PlayerStep.PLAYER_REASON, "insertVoipRecallTip", "isScreenInteractive", "canEnterSmallView", "isAccessibleModeOn", "isWeVisionPluginSupported", "onRoomReady", "releaseVideoResource", "fromUse", "launchInComingFloatCard", "hideInComingFloatCard", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public interface ILInkVoIPPlatformFeature {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R#\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/pigeon/voipmp/ILInkVoIPPlatformFeature$Companion;", "", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lcom/tencent/pigeon/voipmp/ILInkVoIPPlatformFeature;", ProviderConstants.API_PATH, "", "messageChannelSuffix", "Loh5/f0;", "setUp", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: codec$delegate, reason: from kotlin metadata */
        private static final g codec = h.a(ILInkVoIPPlatformFeature$Companion$codec$2.INSTANCE);

        private Companion() {
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, ILInkVoIPPlatformFeature iLInkVoIPPlatformFeature, String str, int i16, Object obj) {
            if ((i16 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, iLInkVoIPPlatformFeature, str);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final ILInkVoIPPlatformFeature iLInkVoIPPlatformFeature, String messageChannelSuffix) {
            o.g(binaryMessenger, "binaryMessenger");
            o.g(messageChannelSuffix, "messageChannelSuffix");
            String strConcat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.launchFloatCardOrPage" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$1$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        long jLongValue3;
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
                        long j16 = jLongValue;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                        Object obj4 = list.get(2);
                        if (obj4 instanceof Integer) {
                            jLongValue2 = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj4).longValue();
                        }
                        long j17 = jLongValue2;
                        Object obj5 = list.get(3);
                        if (obj5 instanceof Integer) {
                            jLongValue3 = ((Number) obj5).intValue();
                        } else {
                            o.e(obj5, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue3 = ((Long) obj5).longValue();
                        }
                        long j18 = jLongValue3;
                        Object obj6 = list.get(4);
                        o.e(obj6, "null cannot be cast to non-null type kotlin.String");
                        try {
                            iLInkVoIPPlatformFeature.launchFloatCardOrPage(j16, zBooleanValue, j17, j18, (String) obj6);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.launchMTFloatCardOrPage" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$2$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        long jLongValue3;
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
                        long j16 = jLongValue;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                        Object obj4 = list.get(2);
                        if (obj4 instanceof Integer) {
                            jLongValue2 = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj4).longValue();
                        }
                        long j17 = jLongValue2;
                        Object obj5 = list.get(3);
                        if (obj5 instanceof Integer) {
                            jLongValue3 = ((Number) obj5).intValue();
                        } else {
                            o.e(obj5, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue3 = ((Long) obj5).longValue();
                        }
                        long j18 = jLongValue3;
                        Object obj6 = list.get(4);
                        o.e(obj6, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj6;
                        Object obj7 = list.get(5);
                        o.e(obj7, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        try {
                            iLInkVoIPPlatformFeature.launchMTFloatCardOrPage(j16, zBooleanValue, j17, j18, str, (List) obj7);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.dismissFloatCard" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$3$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            iLInkVoIPPlatformFeature.dismissFloatCard();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.launchPage" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$4$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            iLInkVoIPPlatformFeature.launchPage(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.launchNewPage" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$5$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            iLInkVoIPPlatformFeature.launchNewPage(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.launchSmallWindow" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$6$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            iLInkVoIPPlatformFeature.launchSmallWindow(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.launchService" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$7$1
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
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            iLInkVoIPPlatformFeature.launchService(str, ((Boolean) obj3).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.launchContactPage" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$8$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        try {
                            iLInkVoIPPlatformFeature.launchContactPage((List) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.bindSelfMid" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$9$1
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
                            iLInkVoIPPlatformFeature.bindSelfMid(jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.startCamera" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$10$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            iLInkVoIPPlatformFeature.startCamera();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.startRender" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$11$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            iLInkVoIPPlatformFeature.startRender();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.setVirtualBackground" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$12$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            iLInkVoIPPlatformFeature.setVirtualBackground(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.checkVirtualBackgroundState" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$13$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(iLInkVoIPPlatformFeature.checkVirtualBackgroundState()));
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.cameraOn" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$14$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(iLInkVoIPPlatformFeature.cameraOn()));
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.checkILinkNewInComingSupport" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$15$1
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
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(iLInkVoIPPlatformFeature.checkILinkNewInComingSupport(str, ((Boolean) obj3).booleanValue())));
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.exchangeCamera" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$16$1

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Result;", "Loh5/f0;", "result", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$16$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m284invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m284invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(VoipmpApiKt.wrapError(thM314exceptionOrNullimpl));
                            } else {
                                this.$reply.reply(VoipmpApiKt.wrapResult(null));
                            }
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        iLInkVoIPPlatformFeature.exchangeCamera(new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel16.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.pauseCamera" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel17.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$17$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            iLInkVoIPPlatformFeature.pauseCamera(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel17.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.closeCamera" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel18.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$18$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            iLInkVoIPPlatformFeature.closeCamera();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel18.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.startRing" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel19.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$19$1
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
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            iLInkVoIPPlatformFeature.startRing(str, zBooleanValue, ((Boolean) obj4).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel19.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.stopRing" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel20.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$20$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            iLInkVoIPPlatformFeature.stopRing();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel20.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.pauseRing" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel21.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$21$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            iLInkVoIPPlatformFeature.pauseRing();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel21.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.resumeRing" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel22.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$22$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            iLInkVoIPPlatformFeature.resumeRing();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel22.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.endRing" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel23.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$23$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            iLInkVoIPPlatformFeature.endRing(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel23.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel24 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.updateTalkingState" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel24.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$24$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.voipmp.TalkInfo");
                        try {
                            iLInkVoIPPlatformFeature.updateTalkingState((TalkInfo) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel24.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel25 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.updateMultitalkMode" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel25.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$25$1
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
                            iLInkVoIPPlatformFeature.updateMultitalkMode(jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel25.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel26 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.shutdownEngine" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel26.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$26$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            iLInkVoIPPlatformFeature.shutdownEngine();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel26.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel27 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.getRingtoneInfo" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel27.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$27$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/voipmp/RingtoneInfo;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$27$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m285invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m285invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(VoipmpApiKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(VoipmpApiKt.wrapResult((RingtoneInfo) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        iLInkVoIPPlatformFeature.getRingtoneInfo((String) obj2, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel27.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel28 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.onClickRingtoneButton" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel28.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$28$1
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
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            iLInkVoIPPlatformFeature.onClickRingtoneButton(str, ((Boolean) obj3).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel28.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel29 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.hideRingtoneDialog" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel29.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$29$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            iLInkVoIPPlatformFeature.hideRingtoneDialog();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel29.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel30 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.showFinishCallFloatCard" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel30.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$30$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            iLInkVoIPPlatformFeature.showFinishCallFloatCard((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel30.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel31 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.showTalkingUnSafe" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel31.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$31$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        try {
                            iLInkVoIPPlatformFeature.showTalkingUnSafe((String) ((List) obj).get(0));
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel31.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel32 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.showNotFriend" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel32.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$32$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            iLInkVoIPPlatformFeature.showNotFriend(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel32.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel33 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.insertMsg" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel33.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$33$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        long jLongValue3;
                        long jLongValue4;
                        long jLongValue5;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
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
                        long j16 = jLongValue;
                        Object obj5 = list.get(3);
                        if (obj5 instanceof Integer) {
                            jLongValue2 = ((Number) obj5).intValue();
                        } else {
                            o.e(obj5, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj5).longValue();
                        }
                        long j17 = jLongValue2;
                        Object obj6 = list.get(4);
                        if (obj6 instanceof Integer) {
                            jLongValue3 = ((Number) obj6).intValue();
                        } else {
                            o.e(obj6, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue3 = ((Long) obj6).longValue();
                        }
                        long j18 = jLongValue3;
                        Object obj7 = list.get(5);
                        if (obj7 instanceof Integer) {
                            jLongValue4 = ((Number) obj7).intValue();
                        } else {
                            o.e(obj7, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue4 = ((Long) obj7).longValue();
                        }
                        long j19 = jLongValue4;
                        Object obj8 = list.get(6);
                        if (obj8 instanceof Integer) {
                            jLongValue5 = ((Number) obj8).intValue();
                        } else {
                            o.e(obj8, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue5 = ((Long) obj8).longValue();
                        }
                        try {
                            iLInkVoIPPlatformFeature.insertMsg(str, zBooleanValue, j16, j17, j18, j19, jLongValue5);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel33.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel34 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.insertVoipDetailMsg" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel34.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$34$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj3;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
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
                        try {
                            iLInkVoIPPlatformFeature.insertVoipDetailMsg(str, str2, zBooleanValue, j16, jLongValue2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel34.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel35 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.insertVoipRecallTip" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel35.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$35$1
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
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                        ShutdownCode.Companion companion = ShutdownCode.INSTANCE;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.Int");
                        ShutdownCode shutdownCodeOfRaw = companion.ofRaw(((Integer) obj4).intValue());
                        o.d(shutdownCodeOfRaw);
                        try {
                            iLInkVoIPPlatformFeature.insertVoipRecallTip(str, zBooleanValue, shutdownCodeOfRaw);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel35.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel36 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.isScreenInteractive" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel36.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$36$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(iLInkVoIPPlatformFeature.isScreenInteractive()));
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel36.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel37 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.canEnterSmallView" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel37.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$37$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(iLInkVoIPPlatformFeature.canEnterSmallView(((Boolean) obj2).booleanValue())));
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel37.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel38 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.isAccessibleModeOn" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel38.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$38$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(iLInkVoIPPlatformFeature.isAccessibleModeOn()));
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel38.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel39 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.isWeVisionPluginSupported" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel39.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$39$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(iLInkVoIPPlatformFeature.isWeVisionPluginSupported()));
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel39.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel40 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.onRoomReady" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel40.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$40$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            iLInkVoIPPlatformFeature.onRoomReady();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel40.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel41 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.releaseVideoResource" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel41.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$41$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            iLInkVoIPPlatformFeature.releaseVideoResource();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel41.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel42 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.launchInComingFloatCard" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel42.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$42$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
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
                        long j16 = jLongValue;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                        Object obj4 = list.get(2);
                        if (obj4 instanceof Integer) {
                            jLongValue2 = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj4).longValue();
                        }
                        long j17 = jLongValue2;
                        Object obj5 = list.get(3);
                        o.e(obj5, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj5;
                        Object obj6 = list.get(4);
                        o.e(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        try {
                            iLInkVoIPPlatformFeature.launchInComingFloatCard(j16, zBooleanValue, j17, str, (List) obj6);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel42.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel43 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.ILInkVoIPPlatformFeature.hideInComingFloatCard" + strConcat, getCodec());
            if (iLInkVoIPPlatformFeature != null) {
                basicMessageChannel43.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature$Companion$setUp$43$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        try {
                            iLInkVoIPPlatformFeature.hideInComingFloatCard(zBooleanValue, jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = VoipmpApiKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel43.setMessageHandler(null);
            }
        }
    }

    void bindSelfMid(long j16);

    boolean cameraOn();

    boolean canEnterSmallView(boolean videoCall);

    boolean checkILinkNewInComingSupport(String username, boolean isVideoMode);

    boolean checkVirtualBackgroundState();

    void closeCamera();

    void dismissFloatCard();

    void endRing(boolean z16);

    void exchangeCamera(l lVar);

    void getRingtoneInfo(String str, l lVar);

    void hideInComingFloatCard(boolean z16, long j16);

    void hideRingtoneDialog();

    void insertMsg(String str, boolean z16, long j16, long j17, long j18, long j19, long j26);

    void insertVoipDetailMsg(String str, String str2, boolean z16, long j16, long j17);

    void insertVoipRecallTip(String str, boolean z16, ShutdownCode shutdownCode);

    boolean isAccessibleModeOn();

    boolean isScreenInteractive();

    boolean isWeVisionPluginSupported();

    void launchContactPage(List<String> list);

    void launchFloatCardOrPage(long j16, boolean z16, long j17, long j18, String str);

    void launchInComingFloatCard(long j16, boolean z16, long j17, String str, List<String> list);

    void launchMTFloatCardOrPage(long j16, boolean z16, long j17, long j18, String str, List<String> list);

    void launchNewPage(boolean z16);

    void launchPage(boolean z16);

    void launchService(String str, boolean z16);

    void launchSmallWindow(boolean z16);

    void onClickRingtoneButton(String str, boolean z16);

    void onRoomReady();

    void pauseCamera(boolean z16);

    void pauseRing();

    void releaseVideoResource();

    void resumeRing();

    void setVirtualBackground(boolean z16);

    void showFinishCallFloatCard(String str);

    void showNotFriend(boolean z16);

    void showTalkingUnSafe(String str);

    void shutdownEngine();

    void startCamera();

    void startRender();

    void startRing(String str, boolean z16, boolean z17);

    void stopRing();

    void updateMultitalkMode(long j16);

    void updateTalkingState(TalkInfo talkInfo);
}
