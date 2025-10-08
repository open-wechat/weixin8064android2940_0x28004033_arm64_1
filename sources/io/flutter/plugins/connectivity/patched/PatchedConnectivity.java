package io.flutter.plugins.connectivity.patched;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import di5.p;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import uh5.a;
import vh5.f;
import vh5.l;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\bH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b"}, d2 = {"Lio/flutter/plugins/connectivity/patched/PatchedConnectivity;", "", "connectivityManager", "Landroid/net/ConnectivityManager;", "(Landroid/net/ConnectivityManager;)V", "getConnectivityManager", "()Landroid/net/ConnectivityManager;", "networkType", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "networkTypeLegacy", "flutter-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class PatchedConnectivity {
    private final ConnectivityManager connectivityManager;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "io.flutter.plugins.connectivity.patched.PatchedConnectivity$networkType$2", f = "PatchedConnectivity.kt", l = {}, m = "invokeSuspend")
    /* renamed from: io.flutter.plugins.connectivity.patched.PatchedConnectivity$networkType$2, reason: invalid class name */
    public static final class AnonymousClass2 extends l implements p {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return PatchedConnectivity.this.new AnonymousClass2(continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f373049d;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                NetworkCapabilities networkCapabilities = PatchedConnectivity.this.getConnectivityManager().getNetworkCapabilities(PatchedConnectivity.this.getConnectivityManager().getActiveNetwork());
                return networkCapabilities == null ? LiteAppCenter.FRAMEWORK_TYPE_NONE : (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3)) ? "wifi" : networkCapabilities.hasTransport(0) ? "mobile" : PatchedConnectivity.this.networkTypeLegacy();
            } catch (Exception unused) {
                return LiteAppCenter.FRAMEWORK_TYPE_NONE;
            }
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    public PatchedConnectivity(ConnectivityManager connectivityManager) {
        o.g(connectivityManager, "connectivityManager");
        this.connectivityManager = connectivityManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String networkTypeLegacy() {
        NetworkInfo activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return LiteAppCenter.FRAMEWORK_TYPE_NONE;
        }
        int type = activeNetworkInfo.getType();
        if (type != 0) {
            if (type != 1) {
                if (type != 4 && type != 5) {
                    if (type != 6 && type != 9) {
                        return LiteAppCenter.FRAMEWORK_TYPE_NONE;
                    }
                }
            }
            return "wifi";
        }
        return "mobile";
    }

    public final ConnectivityManager getConnectivityManager() {
        return this.connectivityManager;
    }

    public final Object networkType(Continuation<? super String> continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new AnonymousClass2(null), continuation);
    }
}
