package io.flutter.plugins.connectivity.patched;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import uh5.a;
import vh5.f;
import vh5.l;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B\u001f\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u001a\u0010\t\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u00a8\u0006!"}, d2 = {"Lio/flutter/plugins/connectivity/patched/PatchedConnectivityBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "Loh5/f0;", "sendEvent", "", "arguments", "Lio/flutter/plugin/common/EventChannel$EventSink;", "events", "onListen", "onCancel", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "onReceive", "Landroid/content/Context;", "Lio/flutter/plugins/connectivity/patched/PatchedConnectivity;", "connectivity", "Lio/flutter/plugins/connectivity/patched/PatchedConnectivity;", "Lkotlinx/coroutines/x0;", "coroutineScope", "Lkotlinx/coroutines/x0;", "", "TAG", "Ljava/lang/String;", "Lio/flutter/plugin/common/EventChannel$EventSink;", "Landroid/net/ConnectivityManager$NetworkCallback;", "networkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "<init>", "(Landroid/content/Context;Lio/flutter/plugins/connectivity/patched/PatchedConnectivity;Lkotlinx/coroutines/x0;)V", "Companion", "flutter-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class PatchedConnectivityBroadcastReceiver extends BroadcastReceiver implements EventChannel.StreamHandler {
    public static final String CONNECTIVITY_ACTION = "android.net.conn.CONNECTIVITY_CHANGE";
    private final String TAG;
    private final PatchedConnectivity connectivity;
    private final Context context;
    private final x0 coroutineScope;
    private EventChannel.EventSink events;
    private final ConnectivityManager.NetworkCallback networkCallback;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "io.flutter.plugins.connectivity.patched.PatchedConnectivityBroadcastReceiver$sendEvent$1", f = "PatchedConnectivityBroadcastReceiver.kt", l = {71, 72}, m = "invokeSuspend")
    /* renamed from: io.flutter.plugins.connectivity.patched.PatchedConnectivityBroadcastReceiver$sendEvent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends l implements p {
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return PatchedConnectivityBroadcastReceiver.this.new AnonymousClass1(continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            StringBuilder sb6;
            String str;
            EventChannel.EventSink eventSink;
            a aVar = a.f373049d;
            int i16 = this.label;
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                String str2 = PatchedConnectivityBroadcastReceiver.this.TAG;
                sb6 = new StringBuilder();
                sb6.append("sendEvent, networkType:");
                PatchedConnectivity patchedConnectivity = PatchedConnectivityBroadcastReceiver.this.connectivity;
                this.L$0 = str2;
                this.L$1 = sb6;
                this.label = 1;
                Object objNetworkType = patchedConnectivity.networkType(this);
                if (objNetworkType == aVar) {
                    return aVar;
                }
                str = str2;
                obj = objNetworkType;
            } else {
                if (i16 != 1) {
                    if (i16 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eventSink = (EventChannel.EventSink) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    eventSink.success(obj);
                    return f0.f319900a;
                }
                sb6 = (StringBuilder) this.L$1;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            sb6.append((String) obj);
            m2.j(str, sb6.toString(), null);
            EventChannel.EventSink eventSink2 = PatchedConnectivityBroadcastReceiver.this.events;
            if (eventSink2 != null) {
                PatchedConnectivity patchedConnectivity2 = PatchedConnectivityBroadcastReceiver.this.connectivity;
                this.L$0 = eventSink2;
                this.L$1 = null;
                this.label = 2;
                Object objNetworkType2 = patchedConnectivity2.networkType(this);
                if (objNetworkType2 == aVar) {
                    return aVar;
                }
                eventSink = eventSink2;
                obj = objNetworkType2;
                eventSink.success(obj);
            }
            return f0.f319900a;
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
            return ((AnonymousClass1) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    public PatchedConnectivityBroadcastReceiver(Context context, PatchedConnectivity connectivity, x0 coroutineScope) {
        o.g(context, "context");
        o.g(connectivity, "connectivity");
        o.g(coroutineScope, "coroutineScope");
        this.context = context;
        this.connectivity = connectivity;
        this.coroutineScope = coroutineScope;
        this.TAG = "MicroMsg.PatchedConnectivityBroadcastReceiver";
        this.networkCallback = new ConnectivityManager.NetworkCallback() { // from class: io.flutter.plugins.connectivity.patched.PatchedConnectivityBroadcastReceiver$networkCallback$1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                o.g(network, "network");
                m2.j(this.this$0.TAG, "onAvailable:" + network, null);
                this.this$0.sendEvent();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                o.g(network, "network");
                m2.j(this.this$0.TAG, "onLost:" + network, null);
                this.this$0.sendEvent();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent() {
        kotlinx.coroutines.l.d(this.coroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        this.connectivity.getConnectivityManager().unregisterNetworkCallback(this.networkCallback);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink events) {
        o.g(events, "events");
        this.events = events;
        this.connectivity.getConnectivityManager().registerDefaultNetworkCallback(this.networkCallback);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        o.g(context, "context");
        o.g(intent, "intent");
        sendEvent();
    }
}
