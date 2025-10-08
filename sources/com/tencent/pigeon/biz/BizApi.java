package com.tencent.pigeon.biz;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.pigeon.biz.BizOpenMpAppUrlScene;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.l;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oa.b;
import oh5.f0;
import oh5.g;
import oh5.h;
import ph5.b0;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u0000 E2\u00020\u0001:\u0001EJ\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&J\b\u0010\u000b\u001a\u00020\u0002H&J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH&J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\fH&J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\fH&J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\fH&J\u0018\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H&J@\u0010\u001d\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00162\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001b\u0012\u0004\u0012\u00020\u00020\u001aH&J\n\u0010\u001f\u001a\u0004\u0018\u00010\u001eH&J\u0018\u0010\"\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H&J0\u0010'\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\tH&J>\u0010+\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\f2$\u0010\u001c\u001a \u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010*0\u001b\u0012\u0004\u0012\u00020\u00020\u001aH&J*\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,2\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001b\u0012\u0004\u0012\u00020\u00020\u001aH&J0\u00100\u001a\u00020\u00022\f\u0010/\u001a\b\u0012\u0004\u0012\u00020,0\u00162\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001b\u0012\u0004\u0012\u00020\u00020\u001aH&J \u00103\u001a\u00020\u00022\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0007H&J\b\u00104\u001a\u00020\u0002H&J\u0010\u00105\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u00106\u001a\u00020\u0002H&J\u0010\u00109\u001a\u00020\u00022\u0006\u00108\u001a\u000207H&J*\u0010;\u001a\u00020\u00022\u0006\u0010:\u001a\u00020\u00072\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001b\u0012\u0004\u0012\u00020\u00020\u001aH&J$\u0010=\u001a\u00020\u00022\u001a\u0010\u001c\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010<0\u001b\u0012\u0004\u0012\u00020\u00020\u001aH&J\b\u0010>\u001a\u00020\u0007H&J\b\u0010?\u001a\u00020\u0007H&J\b\u0010@\u001a\u00020\fH&J\"\u0010A\u001a\u00020\u00022\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001b\u0012\u0004\u0012\u00020\u00020\u001aH&J\b\u0010B\u001a\u00020\u0002H&J\b\u0010C\u001a\u00020\u0002H&J\"\u0010D\u001a\u00020\u00022\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001b\u0012\u0004\u0012\u00020\u00020\u001aH&\u00a8\u0006F\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/pigeon/biz/BizApi;", "", "Loh5/f0;", "gotoSettingUI", "Lcom/tencent/pigeon/biz/PersonalCenterJumpInfo;", "jumpInfo", "openPersonalCenterMiniAppPage", "", "draftType", "", "draftExist", "requestWCPayIsReg", "", "userName", "openBusinessProfilePage", "url", "openBanWebPage", "openRealNameAuthPage", "openInteractiveUrl", "Lcom/tencent/pigeon/biz/BizOpenMpAppUrlScene;", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "openMpAppUrl", "", "urls", "sessionId", b.SOURCE, "Lkotlin/Function1;", "Lkotlin/Result;", "callback", "gotoBizAudioPlayerWithUrls", "Lcom/tencent/pigeon/biz/PersonalCenterTabInfo;", "getPersonalCenterCellList", "groupIndex", "cellIndex", "didSelectPersonalTab", "action", "redPointNum", "biz", "hasSmallPoint", "reportPersonalCenter", "tid", "streamUrl", "", "getPlayStatusReportInfo", "Lcom/tencent/pigeon/biz/BizFinderPreloadPigeonInfo;", "info", "tryPreloadFinderVideo", "infoList", "tryPreloadFinderVideoArray", "appId", ConstantsKinda.INTENT_LITEAPP_PATH, "triggerPreDownloadForPath", "preloadEnvForPluginApp", "startPreRenderPluginApp", "openFansMsg", "Lcom/tencent/pigeon/biz/BizInteractiveUserInfo;", "userInfo", "openBizFansHalfScreenProfile", "depth", "getSessionJumpPaths", "Lcom/tencent/pigeon/biz/BizPOIInfo;", "getBizPOIInfo", "isOpenK1kLocation", "isOpenSystemLocation", "getCurrentClientVersion", "fetchContactsCreateTimeIfNeed", "onInitPersonalCenter", "onExitPersonalCenter", "requestLocationAuth", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public interface BizApi {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R#\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/pigeon/biz/BizApi$Companion;", "", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lcom/tencent/pigeon/biz/BizApi;", ProviderConstants.API_PATH, "", "messageChannelSuffix", "Loh5/f0;", "setUp", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: codec$delegate, reason: from kotlin metadata */
        private static final g codec = h.a(BizApi$Companion$codec$2.INSTANCE);

        private Companion() {
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, BizApi bizApi, String str, int i16, Object obj) {
            if ((i16 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, bizApi, str);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final BizApi bizApi, String messageChannelSuffix) {
            o.g(binaryMessenger, "binaryMessenger");
            o.g(messageChannelSuffix, "messageChannelSuffix");
            String strConcat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.gotoSettingUI" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$1$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            bizApi.gotoSettingUI();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.openPersonalCenterMiniAppPage" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$2$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.biz.PersonalCenterJumpInfo");
                        try {
                            bizApi.openPersonalCenterMiniAppPage((PersonalCenterJumpInfo) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.draftExist" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$3$1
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
                            listWrapError = b0.c(Boolean.valueOf(bizApi.draftExist(jLongValue)));
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.requestWCPayIsReg" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$4$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            bizApi.requestWCPayIsReg();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.openBusinessProfilePage" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$5$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            bizApi.openBusinessProfilePage((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.openBanWebPage" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$6$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            bizApi.openBanWebPage((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.openRealNameAuthPage" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$7$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            bizApi.openRealNameAuthPage((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.openInteractiveUrl" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$8$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            bizApi.openInteractiveUrl((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.openMpAppUrl" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$9$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        BizOpenMpAppUrlScene.Companion companion = BizOpenMpAppUrlScene.INSTANCE;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Int");
                        BizOpenMpAppUrlScene bizOpenMpAppUrlSceneOfRaw = companion.ofRaw(((Integer) obj3).intValue());
                        o.d(bizOpenMpAppUrlSceneOfRaw);
                        try {
                            bizApi.openMpAppUrl(str, bizOpenMpAppUrlSceneOfRaw);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.gotoBizAudioPlayerWithUrls" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$10$1

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Result;", "Loh5/f0;", "result", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.biz.BizApi$Companion$setUp$10$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m131invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m131invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(BizPigeonKt.wrapError(thM314exceptionOrNullimpl));
                            } else {
                                this.$reply.reply(BizPigeonKt.wrapResult(null));
                            }
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        List<String> list2 = (List) obj2;
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        long j16 = jLongValue;
                        Object obj4 = list.get(2);
                        if (obj4 instanceof Integer) {
                            jLongValue2 = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj4).longValue();
                        }
                        bizApi.gotoBizAudioPlayerWithUrls(list2, j16, jLongValue2, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.getPersonalCenterCellList" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$11$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(bizApi.getPersonalCenterCellList());
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.didSelectPersonalTab" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$12$1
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
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue2 = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj3).longValue();
                        }
                        try {
                            bizApi.didSelectPersonalTab(jLongValue, jLongValue2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.reportPersonalCenter" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$13$1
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
                        if (obj3 instanceof Integer) {
                            jLongValue2 = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj3).longValue();
                        }
                        long j17 = jLongValue2;
                        Object obj4 = list.get(2);
                        if (obj4 instanceof Integer) {
                            jLongValue3 = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue3 = ((Long) obj4).longValue();
                        }
                        long j18 = jLongValue3;
                        Object obj5 = list.get(3);
                        o.e(obj5, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj5;
                        Object obj6 = list.get(4);
                        o.e(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            bizApi.reportPersonalCenter(j16, j17, j18, str, ((Boolean) obj6).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.getPlayStatusReportInfo" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$14$1

                    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/Result;", "", "", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.biz.BizApi$Companion$setUp$14$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m132invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m132invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(BizPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(BizPigeonKt.wrapResult((Map) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        bizApi.getPlayStatusReportInfo((String) obj2, (String) obj3, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.tryPreloadFinderVideo" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$15$1

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Result;", "Loh5/f0;", "result", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.biz.BizApi$Companion$setUp$15$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m133invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m133invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(BizPigeonKt.wrapError(thM314exceptionOrNullimpl));
                            } else {
                                this.$reply.reply(BizPigeonKt.wrapResult(null));
                            }
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.biz.BizFinderPreloadPigeonInfo");
                        bizApi.tryPreloadFinderVideo((BizFinderPreloadPigeonInfo) obj2, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.tryPreloadFinderVideoArray" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$16$1

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Result;", "Loh5/f0;", "result", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.biz.BizApi$Companion$setUp$16$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m134invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m134invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(BizPigeonKt.wrapError(thM314exceptionOrNullimpl));
                            } else {
                                this.$reply.reply(BizPigeonKt.wrapResult(null));
                            }
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.tencent.pigeon.biz.BizFinderPreloadPigeonInfo>");
                        bizApi.tryPreloadFinderVideoArray((List) obj2, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel16.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.triggerPreDownloadForPath" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel17.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$17$1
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
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj3;
                        Object obj4 = list.get(2);
                        if (obj4 instanceof Integer) {
                            jLongValue = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj4).longValue();
                        }
                        try {
                            bizApi.triggerPreDownloadForPath(str, str2, jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel17.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.preloadEnvForPluginApp" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel18.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$18$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            bizApi.preloadEnvForPluginApp();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel18.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.startPreRenderPluginApp" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel19.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$19$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.biz.PersonalCenterJumpInfo");
                        try {
                            bizApi.startPreRenderPluginApp((PersonalCenterJumpInfo) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel19.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.openFansMsg" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel20.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$20$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            bizApi.openFansMsg();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel20.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.openBizFansHalfScreenProfile" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel21.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$21$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.biz.BizInteractiveUserInfo");
                        try {
                            bizApi.openBizFansHalfScreenProfile((BizInteractiveUserInfo) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel21.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.getSessionJumpPaths" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel22.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$22$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.biz.BizApi$Companion$setUp$22$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m135invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m135invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(BizPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(BizPigeonKt.wrapResult((String) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        bizApi.getSessionJumpPaths(jLongValue, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel22.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.getBizPOIInfo" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel23.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$23$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/biz/BizPOIInfo;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.biz.BizApi$Companion$setUp$23$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m136invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m136invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(BizPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(BizPigeonKt.wrapResult((BizPOIInfo) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        bizApi.getBizPOIInfo(new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel23.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel24 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.isOpenK1kLocation" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel24.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$24$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(Long.valueOf(bizApi.isOpenK1kLocation()));
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel24.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel25 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.isOpenSystemLocation" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel25.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$25$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(Long.valueOf(bizApi.isOpenSystemLocation()));
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel25.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel26 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.getCurrentClientVersion" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel26.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$26$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(bizApi.getCurrentClientVersion());
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel26.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel27 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.fetchContactsCreateTimeIfNeed" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel27.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$27$1

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Result;", "Loh5/f0;", "result", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.biz.BizApi$Companion$setUp$27$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m137invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m137invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(BizPigeonKt.wrapError(thM314exceptionOrNullimpl));
                            } else {
                                this.$reply.reply(BizPigeonKt.wrapResult(null));
                            }
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        bizApi.fetchContactsCreateTimeIfNeed(new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel27.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel28 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.onInitPersonalCenter" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel28.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$28$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            bizApi.onInitPersonalCenter();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel28.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel29 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.onExitPersonalCenter" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel29.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$29$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            bizApi.onExitPersonalCenter();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = BizPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel29.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel30 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.BizApi.requestLocationAuth" + strConcat, getCodec());
            if (bizApi != null) {
                basicMessageChannel30.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.biz.BizApi$Companion$setUp$30$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.biz.BizApi$Companion$setUp$30$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m138invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m138invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(BizPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(BizPigeonKt.wrapResult((Boolean) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        bizApi.requestLocationAuth(new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel30.setMessageHandler(null);
            }
        }
    }

    void didSelectPersonalTab(long j16, long j17);

    boolean draftExist(long draftType);

    void fetchContactsCreateTimeIfNeed(l lVar);

    void getBizPOIInfo(l lVar);

    String getCurrentClientVersion();

    PersonalCenterTabInfo getPersonalCenterCellList();

    void getPlayStatusReportInfo(String str, String str2, l lVar);

    void getSessionJumpPaths(long j16, l lVar);

    void gotoBizAudioPlayerWithUrls(List<String> list, long j16, long j17, l lVar);

    void gotoSettingUI();

    long isOpenK1kLocation();

    long isOpenSystemLocation();

    void onExitPersonalCenter();

    void onInitPersonalCenter();

    void openBanWebPage(String str);

    void openBizFansHalfScreenProfile(BizInteractiveUserInfo bizInteractiveUserInfo);

    void openBusinessProfilePage(String str);

    void openFansMsg();

    void openInteractiveUrl(String str);

    void openMpAppUrl(String str, BizOpenMpAppUrlScene bizOpenMpAppUrlScene);

    void openPersonalCenterMiniAppPage(PersonalCenterJumpInfo personalCenterJumpInfo);

    void openRealNameAuthPage(String str);

    void preloadEnvForPluginApp();

    void reportPersonalCenter(long j16, long j17, long j18, String str, boolean z16);

    void requestLocationAuth(l lVar);

    void requestWCPayIsReg();

    void startPreRenderPluginApp(PersonalCenterJumpInfo personalCenterJumpInfo);

    void triggerPreDownloadForPath(String str, String str2, long j16);

    void tryPreloadFinderVideo(BizFinderPreloadPigeonInfo bizFinderPreloadPigeonInfo, l lVar);

    void tryPreloadFinderVideoArray(List<BizFinderPreloadPigeonInfo> list, l lVar);
}
