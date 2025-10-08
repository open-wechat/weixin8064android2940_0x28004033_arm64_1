package com.tencent.pigeon.live_common;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.pigeon.live_common.LiveMiniAppType;
import com.tencent.pigeon.live_common.LiveOpenMiniAppAnimationType;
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

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010JN\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\fH&\u00a8\u0006\u0011\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveFrontEndAdapterApi;", "", "", "appID", ConstantsKinda.INTENT_LITEAPP_PATH, "Lcom/tencent/pigeon/live_common/LiveMiniAppType;", "pageType", "Lcom/tencent/pigeon/live_common/LiveOpenMiniAppAnimationType;", "animationType", "", "enableTapExpand", "enableDragExpand", "", "nativeExtra", "Loh5/f0;", "openMiniApp", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public interface LiveFrontEndAdapterApi {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R#\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveFrontEndAdapterApi$Companion;", "", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lcom/tencent/pigeon/live_common/LiveFrontEndAdapterApi;", ProviderConstants.API_PATH, "", "messageChannelSuffix", "Loh5/f0;", "setUp", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: codec$delegate, reason: from kotlin metadata */
        private static final g codec = h.a(LiveFrontEndAdapterApi$Companion$codec$2.INSTANCE);

        private Companion() {
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, LiveFrontEndAdapterApi liveFrontEndAdapterApi, String str, int i16, Object obj) {
            if ((i16 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, liveFrontEndAdapterApi, str);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final LiveFrontEndAdapterApi liveFrontEndAdapterApi, String messageChannelSuffix) {
            o.g(binaryMessenger, "binaryMessenger");
            o.g(messageChannelSuffix, "messageChannelSuffix");
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.LiveFrontEndAdapterApi.openMiniApp" + (messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : ""), getCodec());
            if (liveFrontEndAdapterApi != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.live_common.LiveFrontEndAdapterApi$Companion$setUp$1$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        LiveOpenMiniAppAnimationType liveOpenMiniAppAnimationTypeOfRaw;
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
                        LiveMiniAppType.Companion companion = LiveMiniAppType.INSTANCE;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.Int");
                        LiveMiniAppType liveMiniAppTypeOfRaw = companion.ofRaw(((Integer) obj4).intValue());
                        o.d(liveMiniAppTypeOfRaw);
                        if (list.get(3) == null) {
                            liveOpenMiniAppAnimationTypeOfRaw = null;
                        } else {
                            LiveOpenMiniAppAnimationType.Companion companion2 = LiveOpenMiniAppAnimationType.INSTANCE;
                            Object obj5 = list.get(3);
                            o.e(obj5, "null cannot be cast to non-null type kotlin.Int");
                            liveOpenMiniAppAnimationTypeOfRaw = companion2.ofRaw(((Integer) obj5).intValue());
                        }
                        Object obj6 = list.get(4);
                        o.e(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj6).booleanValue();
                        Object obj7 = list.get(5);
                        o.e(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue2 = ((Boolean) obj7).booleanValue();
                        Object obj8 = list.get(6);
                        o.e(obj8, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                        try {
                            liveFrontEndAdapterApi.openMiniApp(str, str2, liveMiniAppTypeOfRaw, liveOpenMiniAppAnimationTypeOfRaw, zBooleanValue, zBooleanValue2, (Map) obj8);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = LiveCommonLiveFrontEndAdapterPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
        }
    }

    void openMiniApp(String str, String str2, LiveMiniAppType liveMiniAppType, LiveOpenMiniAppAnimationType liveOpenMiniAppAnimationType, boolean z16, boolean z17, Map<String, String> map);
}
