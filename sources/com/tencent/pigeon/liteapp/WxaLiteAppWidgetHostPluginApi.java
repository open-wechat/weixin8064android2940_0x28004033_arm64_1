package com.tencent.pigeon.liteapp;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.midas.data.APMidasPluginInfo;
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

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 ,2\u00020\u0001:\u0001,J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&J,\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u000b\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0004\u0012\u00020\u00020\bH&J*\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\r2\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t\u0012\u0004\u0012\u00020\u00020\bH&J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u000fH&J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0011H&J\u0010\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0013H&J\u0010\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0015H&J\u0010\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0017H&J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0019H&J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u001cH&J\u0010\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u001eH&J\u0010\u0010!\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020 H&J\u0010\u0010#\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\"H&J\u0010\u0010%\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020$H&J\u0010\u0010'\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020&H&J\u0010\u0010)\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020(H&J\u0010\u0010+\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020*H&\u00a8\u0006-\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetHostPluginApi;", "", "Loh5/f0;", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "", "getLiteAppEngineId", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCheckAndGetLiteAppPathMessage;", "msg", "Lkotlin/Function1;", "Lkotlin/Result;", "", "callback", "checkAndGetLiteAppPath", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetGenLiteAppUuidMessage;", "genLiteAppUuid", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetShowViewMessage;", "showLiteAppView", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetDestroyMessage;", "destroyLiteAppView", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCreateStoreMessage;", "createStore", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCreateStoreWithPkgPathMessage;", "createStoreWithPkgPath", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetReleaseStoreMessage;", "releaseStore", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetStoreIsAliveMessage;", "", "storeIsAlive", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetDispatchStoreMessage;", "dispatchStore", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetSubscribeStoreMessage;", "subscribeStore", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetUnsubscribeStoreMessage;", "unsubscribeStore", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishGlobalEventToAllMessage;", "publishGlobalEventToAll", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishGlobalEventToAllByAppIdMessage;", "publishGlobalEventToAllByAppId", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishGlobalEventMessage;", "publishGlobalEvent", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishGlobalEventToTopPageMessage;", "publishGlobalEventToTopPage", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishEventToTopPageMessage;", "publishEventToTopPage", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public interface WxaLiteAppWidgetHostPluginApi {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R#\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetHostPluginApi$Companion;", "", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetHostPluginApi;", ProviderConstants.API_PATH, "Loh5/f0;", "setUp", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: codec$delegate, reason: from kotlin metadata */
        private static final g codec = h.a(WxaLiteAppWidgetHostPluginApi$Companion$codec$2.INSTANCE);

        private Companion() {
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final WxaLiteAppWidgetHostPluginApi wxaLiteAppWidgetHostPluginApi) {
            o.g(binaryMessenger, "binaryMessenger");
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.init", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$1$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            wxaLiteAppWidgetHostPluginApi.init();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.getLiteAppEngineId", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$2$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(Long.valueOf(wxaLiteAppWidgetHostPluginApi.getLiteAppEngineId()));
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.checkAndGetLiteAppPath", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$3$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$3$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m212invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m212invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(WxaLiteAppWidgetMessagesKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(WxaLiteAppWidgetMessagesKt.wrapResult((String) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetCheckAndGetLiteAppPathMessage");
                        wxaLiteAppWidgetHostPluginApi.checkAndGetLiteAppPath((WxaLiteAppWidgetCheckAndGetLiteAppPathMessage) obj2, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.genLiteAppUuid", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$4$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$4$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m213invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m213invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(WxaLiteAppWidgetMessagesKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(WxaLiteAppWidgetMessagesKt.wrapResult((Long) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetGenLiteAppUuidMessage");
                        wxaLiteAppWidgetHostPluginApi.genLiteAppUuid((WxaLiteAppWidgetGenLiteAppUuidMessage) obj2, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.showLiteAppView", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$5$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetShowViewMessage");
                        try {
                            wxaLiteAppWidgetHostPluginApi.showLiteAppView((WxaLiteAppWidgetShowViewMessage) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.destroyLiteAppView", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$6$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetDestroyMessage");
                        try {
                            wxaLiteAppWidgetHostPluginApi.destroyLiteAppView((WxaLiteAppWidgetDestroyMessage) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.createStore", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$7$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetCreateStoreMessage");
                        try {
                            wxaLiteAppWidgetHostPluginApi.createStore((WxaLiteAppWidgetCreateStoreMessage) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.createStoreWithPkgPath", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$8$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetCreateStoreWithPkgPathMessage");
                        try {
                            wxaLiteAppWidgetHostPluginApi.createStoreWithPkgPath((WxaLiteAppWidgetCreateStoreWithPkgPathMessage) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.releaseStore", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$9$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetReleaseStoreMessage");
                        try {
                            wxaLiteAppWidgetHostPluginApi.releaseStore((WxaLiteAppWidgetReleaseStoreMessage) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.storeIsAlive", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$10$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetStoreIsAliveMessage");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(wxaLiteAppWidgetHostPluginApi.storeIsAlive((WxaLiteAppWidgetStoreIsAliveMessage) obj2)));
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.dispatchStore", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$11$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetDispatchStoreMessage");
                        try {
                            listWrapError = b0.c(Long.valueOf(wxaLiteAppWidgetHostPluginApi.dispatchStore((WxaLiteAppWidgetDispatchStoreMessage) obj2)));
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.subscribeStore", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$12$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetSubscribeStoreMessage");
                        try {
                            wxaLiteAppWidgetHostPluginApi.subscribeStore((WxaLiteAppWidgetSubscribeStoreMessage) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.unsubscribeStore", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$13$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetUnsubscribeStoreMessage");
                        try {
                            wxaLiteAppWidgetHostPluginApi.unsubscribeStore((WxaLiteAppWidgetUnsubscribeStoreMessage) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.publishGlobalEventToAll", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$14$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetPublishGlobalEventToAllMessage");
                        try {
                            wxaLiteAppWidgetHostPluginApi.publishGlobalEventToAll((WxaLiteAppWidgetPublishGlobalEventToAllMessage) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.publishGlobalEventToAllByAppId", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$15$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetPublishGlobalEventToAllByAppIdMessage");
                        try {
                            wxaLiteAppWidgetHostPluginApi.publishGlobalEventToAllByAppId((WxaLiteAppWidgetPublishGlobalEventToAllByAppIdMessage) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.publishGlobalEvent", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$16$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetPublishGlobalEventMessage");
                        try {
                            wxaLiteAppWidgetHostPluginApi.publishGlobalEvent((WxaLiteAppWidgetPublishGlobalEventMessage) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel16.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.publishGlobalEventToTopPage", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel17.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$17$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetPublishGlobalEventToTopPageMessage");
                        try {
                            wxaLiteAppWidgetHostPluginApi.publishGlobalEventToTopPage((WxaLiteAppWidgetPublishGlobalEventToTopPageMessage) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel17.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wxa_lite_app_widget.WxaLiteAppWidgetHostPluginApi.publishEventToTopPage", getCodec());
            if (wxaLiteAppWidgetHostPluginApi != null) {
                basicMessageChannel18.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi$Companion$setUp$18$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.liteapp.WxaLiteAppWidgetPublishEventToTopPageMessage");
                        try {
                            wxaLiteAppWidgetHostPluginApi.publishEventToTopPage((WxaLiteAppWidgetPublishEventToTopPageMessage) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = WxaLiteAppWidgetMessagesKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel18.setMessageHandler(null);
            }
        }
    }

    void checkAndGetLiteAppPath(WxaLiteAppWidgetCheckAndGetLiteAppPathMessage wxaLiteAppWidgetCheckAndGetLiteAppPathMessage, l lVar);

    void createStore(WxaLiteAppWidgetCreateStoreMessage wxaLiteAppWidgetCreateStoreMessage);

    void createStoreWithPkgPath(WxaLiteAppWidgetCreateStoreWithPkgPathMessage wxaLiteAppWidgetCreateStoreWithPkgPathMessage);

    void destroyLiteAppView(WxaLiteAppWidgetDestroyMessage wxaLiteAppWidgetDestroyMessage);

    long dispatchStore(WxaLiteAppWidgetDispatchStoreMessage msg);

    void genLiteAppUuid(WxaLiteAppWidgetGenLiteAppUuidMessage wxaLiteAppWidgetGenLiteAppUuidMessage, l lVar);

    long getLiteAppEngineId();

    void init();

    void publishEventToTopPage(WxaLiteAppWidgetPublishEventToTopPageMessage wxaLiteAppWidgetPublishEventToTopPageMessage);

    void publishGlobalEvent(WxaLiteAppWidgetPublishGlobalEventMessage wxaLiteAppWidgetPublishGlobalEventMessage);

    void publishGlobalEventToAll(WxaLiteAppWidgetPublishGlobalEventToAllMessage wxaLiteAppWidgetPublishGlobalEventToAllMessage);

    void publishGlobalEventToAllByAppId(WxaLiteAppWidgetPublishGlobalEventToAllByAppIdMessage wxaLiteAppWidgetPublishGlobalEventToAllByAppIdMessage);

    void publishGlobalEventToTopPage(WxaLiteAppWidgetPublishGlobalEventToTopPageMessage wxaLiteAppWidgetPublishGlobalEventToTopPageMessage);

    void releaseStore(WxaLiteAppWidgetReleaseStoreMessage wxaLiteAppWidgetReleaseStoreMessage);

    void showLiteAppView(WxaLiteAppWidgetShowViewMessage wxaLiteAppWidgetShowViewMessage);

    boolean storeIsAlive(WxaLiteAppWidgetStoreIsAliveMessage msg);

    void subscribeStore(WxaLiteAppWidgetSubscribeStoreMessage wxaLiteAppWidgetSubscribeStoreMessage);

    void unsubscribeStore(WxaLiteAppWidgetUnsubscribeStoreMessage wxaLiteAppWidgetUnsubscribeStoreMessage);
}
