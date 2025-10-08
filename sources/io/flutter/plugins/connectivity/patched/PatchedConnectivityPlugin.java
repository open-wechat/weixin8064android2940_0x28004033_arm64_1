package io.flutter.plugins.connectivity.patched;

import android.content.Context;
import android.net.ConnectivityManager;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import th5.m;
import uh5.a;
import vh5.f;
import vh5.l;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0002\u001c\u001dB\u0007\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u00a8\u0006\u001e"}, d2 = {"Lio/flutter/plugins/connectivity/patched/PatchedConnectivityPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Loh5/f0;", "teardownChannels", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "binding", "onAttachedToEngine", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "call", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", "onMethodCall", "Lio/flutter/plugin/common/MethodChannel;", "methodChannel", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/EventChannel;", "eventChannel", "Lio/flutter/plugin/common/EventChannel;", "Lkotlinx/coroutines/x0;", "coroutineScope", "Lkotlinx/coroutines/x0;", "Lio/flutter/plugins/connectivity/patched/PatchedConnectivity;", "connectivity", "Lio/flutter/plugins/connectivity/patched/PatchedConnectivity;", "<init>", "()V", "Companion", "SafeStreamHandler", "flutter-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class PatchedConnectivityPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static final String TAG = "MicroMsg.PatchedConnectivityPlugin";
    private PatchedConnectivity connectivity;
    private x0 coroutineScope = y0.a(m.f364638d);
    private EventChannel eventChannel;
    private MethodChannel methodChannel;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0001\u00a2\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\t\u0010\n\u00a8\u0006\r"}, d2 = {"Lio/flutter/plugins/connectivity/patched/PatchedConnectivityPlugin$SafeStreamHandler;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "", "arguments", "Lio/flutter/plugin/common/EventChannel$EventSink;", "events", "Loh5/f0;", "onListen", "onCancel", "impl", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "<init>", "(Lio/flutter/plugin/common/EventChannel$StreamHandler;)V", "flutter-lib_release"}, k = 1, mv = {1, 9, 0})
    public static final class SafeStreamHandler implements EventChannel.StreamHandler {
        private final EventChannel.StreamHandler impl;

        public SafeStreamHandler(EventChannel.StreamHandler impl) {
            o.g(impl, "impl");
            this.impl = impl;
        }

        @Override // io.flutter.plugin.common.EventChannel.StreamHandler
        public void onCancel(Object obj) {
            try {
                this.impl.onCancel(obj);
            } catch (Throwable th6) {
                m2.n(PatchedConnectivityPlugin.TAG, th6, "onCancel() occurs an exception: " + th6, new Object[0]);
            }
        }

        @Override // io.flutter.plugin.common.EventChannel.StreamHandler
        public void onListen(Object obj, EventChannel.EventSink eventSink) {
            try {
                m2.j(PatchedConnectivityPlugin.TAG, "onListen, arguments:" + obj + ", event:" + eventSink, null);
                this.impl.onListen(obj, eventSink);
            } catch (Throwable th6) {
                m2.n(PatchedConnectivityPlugin.TAG, th6, "onListen() occurs an exception: " + th6, new Object[0]);
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "io.flutter.plugins.connectivity.patched.PatchedConnectivityPlugin$onMethodCall$1", f = "PatchedConnectivityPlugin.kt", l = {47}, m = "invokeSuspend")
    /* renamed from: io.flutter.plugins.connectivity.patched.PatchedConnectivityPlugin$onMethodCall$1, reason: invalid class name */
    public static final class AnonymousClass1 extends l implements p {
        final /* synthetic */ MethodCall $call;
        final /* synthetic */ MethodChannel.Result $result;
        Object L$0;
        int label;
        final /* synthetic */ PatchedConnectivityPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MethodCall methodCall, MethodChannel.Result result, PatchedConnectivityPlugin patchedConnectivityPlugin, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$call = methodCall;
            this.$result = result;
            this.this$0 = patchedConnectivityPlugin;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$call, this.$result, this.this$0, continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            MethodChannel.Result result;
            MethodChannel.Result result2;
            String str;
            a aVar = a.f373049d;
            int i16 = this.label;
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!o.b(this.$call.method, "check")) {
                    this.$result.notImplemented();
                    return f0.f319900a;
                }
                result = this.$result;
                PatchedConnectivity patchedConnectivity = this.this$0.connectivity;
                if (patchedConnectivity != null) {
                    this.L$0 = result;
                    this.label = 1;
                    Object objNetworkType = patchedConnectivity.networkType(this);
                    if (objNetworkType == aVar) {
                        return aVar;
                    }
                    result2 = result;
                    obj = objNetworkType;
                }
                result2 = result;
                str = LiteAppCenter.FRAMEWORK_TYPE_NONE;
                result2.success(str);
                return f0.f319900a;
            }
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            result2 = (MethodChannel.Result) this.L$0;
            ResultKt.throwOnFailure(obj);
            str = (String) obj;
            if (str == null) {
                result = result2;
                result2 = result;
                str = LiteAppCenter.FRAMEWORK_TYPE_NONE;
            }
            result2.success(str);
            return f0.f319900a;
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
            return ((AnonymousClass1) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    private final void teardownChannels() {
        MethodChannel methodChannel = this.methodChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        EventChannel eventChannel = this.eventChannel;
        if (eventChannel != null) {
            eventChannel.setStreamHandler(null);
        }
        this.methodChannel = null;
        this.eventChannel = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        Object systemService = binding.getApplicationContext().getSystemService("connectivity");
        o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivity = new PatchedConnectivity((ConnectivityManager) systemService);
        this.coroutineScope = y0.b();
        MethodChannel methodChannel = new MethodChannel(binding.getBinaryMessenger(), "plugins.flutter.io/connectivity");
        methodChannel.setMethodCallHandler(this);
        this.methodChannel = methodChannel;
        EventChannel eventChannel = new EventChannel(binding.getBinaryMessenger(), "plugins.flutter.io/connectivity_status");
        Context applicationContext = binding.getApplicationContext();
        o.f(applicationContext, "getApplicationContext(...)");
        PatchedConnectivity patchedConnectivity = this.connectivity;
        o.d(patchedConnectivity);
        eventChannel.setStreamHandler(new SafeStreamHandler(new PatchedConnectivityBroadcastReceiver(applicationContext, patchedConnectivity, this.coroutineScope)));
        this.eventChannel = eventChannel;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        y0.e(this.coroutineScope, null, 1, null);
        teardownChannels();
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        o.g(call, "call");
        o.g(result, "result");
        x0 x0Var = this.coroutineScope;
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0Var, ((yk5.a) b0.f293133a).f437514h, null, new AnonymousClass1(call, result, this, null), 2, null);
    }
}
