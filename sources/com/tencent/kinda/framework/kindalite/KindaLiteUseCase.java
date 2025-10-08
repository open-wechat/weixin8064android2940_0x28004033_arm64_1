package com.tencent.kinda.framework.kindalite;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import bv4.n0;
import com.tencent.kinda.framework.boot.KindaApp;
import com.tencent.kinda.framework.kindalite.LiteEvent;
import com.tencent.kinda.framework.module.impl.ReportServiceImpl;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KJSEvent;
import com.tencent.kinda.gen.UseCase;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.f2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.a;
import dl.si;
import eo.r0;
import ht4.b1;
import i40.f0;
import i40.g0;
import iw1.c0;
import iw1.e0;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import kc.c;
import kc.d;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oa.b;
import org.json.JSONException;
import org.json.JSONObject;
import oy1.e;
import rd5.t0;
import rd5.u0;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 K2\u00020\u00012\u00020\u0002:\u0001KB\u0007\u00a2\u0006\u0004\bI\u0010JJ\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0002J\b\u0010\u0011\u001a\u00020\u0007H\u0002J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0012\u0010\u0016\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\u0017\u001a\u00020\u0007H\u0002J\b\u0010\u0018\u001a\u00020\u0007H\u0002J\u0006\u0010\u0019\u001a\u00020\u0007J\u0006\u0010\u001b\u001a\u00020\u001aJ(\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001aJ\u0014\u0010\"\u001a\u00020\u00072\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070 J\b\u0010#\u001a\u00020\u0003H\u0016J\u0012\u0010$\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010%\u001a\u00020\u0007H\u0016J*\u0010*\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0013H\u0016R\u0018\u0010+\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b9\u00105R\u001e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b@\u0010AR\u001c\u0010C\u001a\b\u0012\u0002\b\u0003\u0018\u00010B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bC\u0010DR\u0011\u0010H\u001a\u00020E8F\u00a2\u0006\u0006\u001a\u0004\bF\u0010G\u00a8\u0006L"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/KindaLiteUseCase;", "Lcom/tencent/kinda/gen/UseCase;", "Lcom/tencent/kinda/framework/kindalite/KindaLiteStoreCallback;", "", "url", "Lcom/tencent/kinda/gen/ITransmitKvData;", "data", "Loh5/f0;", "startLiteApp", "stopLiteApp", "", "appUuid", "onLiteAppCreate", "onLiteAppStopped", "onLiteAppRunning", "onLiteAppPaying", "onLiteAppPaySucceed", "cleanup", "routeInfo", "", "delayInMs", "startNativeRoute", "reportNativeStartUseCase", "reportStopKindaLiteUseCaseTimeout", "reportStopKindaLiteUseCaseSuccess", "markDiscardedBeforeStart", "", "wasDiscardedBeforeStart", "Lcom/tencent/kinda/gen/UseCaseCallback;", "callback", "isDuplicate", "start", "Lkotlin/Function0;", "completion", "stop", "toString", "notify", "preStepDidDestory", "instanceId", "actionName", "Lorg/json/JSONObject;", "callbackId", "onStoreDispatch", "callbackBlock", "Lcom/tencent/kinda/gen/UseCaseCallback;", "Lcom/tencent/kinda/gen/KJSEvent;", "jsEvent", "Lcom/tencent/kinda/gen/KJSEvent;", "sessionId", "Ljava/lang/String;", "liteAppUuid", "J", "hasInvokedCallback", "Z", "Lcom/tencent/kinda/framework/kindalite/KindaLiteStateMachine;", "fsm", "Lcom/tencent/kinda/framework/kindalite/KindaLiteStateMachine;", "discardedBeforeStart", "stopUseCaseCompletion", "Ldi5/a;", "Ljava/lang/Runnable;", "stopTimeoutRunnable", "Ljava/lang/Runnable;", "Landroid/os/Handler;", "stopTimeoutHandler", "Landroid/os/Handler;", "Lcom/tencent/mm/sdk/event/IListener;", "liteAppClosedListener", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/kinda/framework/kindalite/KindaLiteAppState;", "getLiteAppState", "()Lcom/tencent/kinda/framework/kindalite/KindaLiteAppState;", "liteAppState", "<init>", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class KindaLiteUseCase extends UseCase implements KindaLiteStoreCallback {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "KindaLiteUseCase";
    private UseCaseCallback callbackBlock;
    private boolean discardedBeforeStart;
    private boolean hasInvokedCallback;
    private KJSEvent jsEvent;
    private IListener<?> liteAppClosedListener;
    private long liteAppUuid;
    private String sessionId;
    private Runnable stopTimeoutRunnable;
    private a stopUseCaseCompletion;
    private final KindaLiteStateMachine fsm = new KindaLiteStateMachine(new KindaLiteUseCase$fsm$1(this), new KindaLiteEffects() { // from class: com.tencent.kinda.framework.kindalite.KindaLiteUseCase$fsm$2
        @Override // com.tencent.kinda.framework.kindalite.KindaLiteEffects
        public void effectOnLiteAppPaySucceed() {
            this.this$0.onLiteAppPaySucceed();
        }

        @Override // com.tencent.kinda.framework.kindalite.KindaLiteEffects
        public void effectOnLiteAppPaying() {
            this.this$0.onLiteAppPaying();
        }

        @Override // com.tencent.kinda.framework.kindalite.KindaLiteEffects
        public void effectOnLiteAppRunning() {
            this.this$0.onLiteAppRunning();
        }

        @Override // com.tencent.kinda.framework.kindalite.KindaLiteEffects
        public void effectOnLiteAppStopped() {
            this.this$0.onLiteAppStopped();
        }

        @Override // com.tencent.kinda.framework.kindalite.KindaLiteEffects
        public void effectPublishStop() throws JSONException {
            this.this$0.stopLiteApp();
        }

        @Override // com.tencent.kinda.framework.kindalite.KindaLiteEffects
        public void effectStartLiteApp(String url, ITransmitKvData iTransmitKvData) throws UnsupportedEncodingException {
            o.g(url, "url");
            this.this$0.startLiteApp(url, iTransmitKvData);
        }
    });
    private final Handler stopTimeoutHandler = new Handler(Looper.getMainLooper());

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\b\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/KindaLiteUseCase$Companion;", "", "Landroid/content/Context;", "context", "Loh5/f0;", "preload", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final void preload(final Context context) {
            o.g(context, "context");
            if (!((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_kinda_lite_app_preload_android, false)) {
                m2.j(KindaLiteUseCase.TAG, "preload cashier liteapp not open", null);
                return;
            }
            u0 u0Var = t0.f344539d;
            Runnable runnable = new Runnable() { // from class: com.tencent.kinda.framework.kindalite.KindaLiteUseCase$Companion$preload$1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        m2.j(KindaLiteUseCase.TAG, "preload cashier liteapp start (delayed 5 minutes on UI thread)", null);
                        i40.e0 e0Var = new i40.e0();
                        e0Var.f266646a = "wxalite2264f3d3bd4efb9d089e6893879d404f@pay";
                        e0Var.f266647b = "pages/index/entry";
                        e0Var.f266649d = true;
                        e0Var.f266650e = true;
                        ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).jd(context, e0Var);
                        m2.j(KindaLiteUseCase.TAG, "preload cashier liteapp end", null);
                    } catch (Exception e16) {
                        m2.e(KindaLiteUseCase.TAG, "preload cashier liteapp failed, " + e16.getMessage(), null);
                    }
                }
            };
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(runnable, 300000L, false);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KindaLiteAppState.values().length];
            try {
                iArr[KindaLiteAppState.Running.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KindaLiteAppState.Paying.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KindaLiteAppState.PaySucceeded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0004"}, d2 = {"com/tencent/kinda/framework/kindalite/KindaLiteUseCase$onStoreDispatch$1", "Lcom/tencent/kinda/gen/VoidCallback;", "Loh5/f0;", "call", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.kinda.framework.kindalite.KindaLiteUseCase$onStoreDispatch$1 */
    public static final class AnonymousClass1 extends VoidCallback {
        @Override // com.tencent.kinda.gen.VoidCallback
        public void call() {
            m2.j(KindaLiteUseCase.TAG, "webView closed", null);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0004"}, d2 = {"com/tencent/kinda/framework/kindalite/KindaLiteUseCase$onStoreDispatch$2", "Lcom/tencent/kinda/gen/VoidCallback;", "Loh5/f0;", "call", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.kinda.framework.kindalite.KindaLiteUseCase$onStoreDispatch$2 */
    public static final class AnonymousClass2 extends VoidCallback {
        @Override // com.tencent.kinda.gen.VoidCallback
        public void call() {
            m2.j(KindaLiteUseCase.TAG, "webView closed", null);
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\tH\u0016\u00a8\u0006\u000b"}, d2 = {"com/tencent/kinda/framework/kindalite/KindaLiteUseCase$startLiteApp$1", "Li40/f0;", "Loh5/f0;", b.SUCCESS, "fail", "cancel", "", "appUuid", "onCreate", "", "listenOnCreate", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.kinda.framework.kindalite.KindaLiteUseCase$startLiteApp$1 */
    public static final class C00771 implements f0 {
        public C00771() {
        }

        @Override // i40.f0
        public void cancel() {
            com.tencent.liteapp.framework.dynamic_module.b.f27513a.a(false);
            m2.e(KindaLiteUseCase.TAG, "start liteapp cancel, sessionId=" + KindaLiteUseCase.this.sessionId, null);
            KindaLiteUseCase.this.fsm.dispatch(LiteEvent.StartCancelled.INSTANCE);
        }

        @Override // i40.f0
        public void fail() {
            com.tencent.liteapp.framework.dynamic_module.b.f27513a.a(false);
            m2.e(KindaLiteUseCase.TAG, "start liteapp fail, sessionId=" + KindaLiteUseCase.this.sessionId, null);
            KindaLiteUseCase.this.fsm.dispatch(LiteEvent.StartFailed.INSTANCE);
        }

        @Override // i40.f0
        public boolean listenOnCreate() {
            return true;
        }

        @Override // i40.f0
        public void onCreate(long j16) {
            KindaLiteUseCase.this.onLiteAppCreate(j16);
        }

        @Override // i40.f0
        public void success() {
            m2.j(KindaLiteUseCase.TAG, "start liteapp success", null);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.kinda.framework.kindalite.KindaLiteUseCase$startNativeRoute$1 */
    public static final class RunnableC00781 implements Runnable {
        final /* synthetic */ String $routeInfo;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tencent/kinda/gen/ITransmitKvData;", "kotlin.jvm.PlatformType", "it", "Loh5/f0;", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        /* renamed from: com.tencent.kinda.framework.kindalite.KindaLiteUseCase$startNativeRoute$1$1 */
        public static final class C00061 implements UseCaseCallback {
            public static final C00061 INSTANCE = ;

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public final void call(ITransmitKvData iTransmitKvData) {
            }
        }

        public RunnableC00781(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            byte[] bArrDecode = Base64.decode(str, 0);
            o.f(bArrDecode, "decode(...)");
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putBinary("route_info", bArrDecode);
            KindaApp.appKinda().startUseCase("commonRoute", iTransmitKvDataCreate, C00061.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.kinda.framework.kindalite.KindaLiteUseCase$stop$1 */
    public static final class RunnableC00791 implements Runnable {
        final /* synthetic */ kotlin.jvm.internal.g0 $timeout;

        public RunnableC00791(kotlin.jvm.internal.g0 g0Var) {
            g0Var = g0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m2.e(KindaLiteUseCase.TAG, KindaLiteUseCase.this + ", stop timeout, " + g0Var.f292780d + "ms, stopUseCaseCompletion:" + KindaLiteUseCase.this.stopUseCaseCompletion, null);
            if (KindaLiteUseCase.this.liteAppUuid != 0) {
                m2.j(KindaLiteUseCase.TAG, "stop timeout: close liteapp directly, appUuid=" + KindaLiteUseCase.this.liteAppUuid, null);
                LiteAppCenter.closeWindow(KindaLiteUseCase.this.liteAppUuid, new Intent());
            }
            KindaLiteUseCase.this.fsm.dispatch(LiteEvent.LiteAppDestroyed.INSTANCE);
            KindaLiteUseCase.this.reportStopKindaLiteUseCaseTimeout();
        }
    }

    public KindaLiteUseCase() {
        final b0 b0Var = b0.f50648d;
        IListener<LiteAppLifeCycleEvent> iListener = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.kinda.framework.kindalite.KindaLiteUseCase$liteAppClosedListener$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(LiteAppLifeCycleEvent event) {
                o.g(event, "event");
                si siVar = event.f51815g;
                if (siVar.f214096a != 3) {
                    return false;
                }
                Long l16 = siVar.f214099d;
                long j16 = this.this$0.liteAppUuid;
                if (l16 == null || l16.longValue() != j16) {
                    return false;
                }
                m2.j(KindaLiteUseCase.TAG, "LiteAppLifeCycle_OnDestroy captured, appUuid=" + this.this$0.liteAppUuid + "; dispatch LiteAppDestroyed", null);
                this.this$0.fsm.dispatch(LiteEvent.LiteAppDestroyed.INSTANCE);
                return false;
            }
        };
        this.liteAppClosedListener = iListener;
        iListener.alive();
        this.sessionId = UUID.randomUUID().toString();
    }

    private final void cleanup() {
        IListener<?> iListener = this.liteAppClosedListener;
        if (iListener != null) {
            iListener.dead();
        }
        this.liteAppClosedListener = null;
        Runnable runnable = this.stopTimeoutRunnable;
        if (runnable != null) {
            this.stopTimeoutHandler.removeCallbacks(runnable);
        }
        this.stopTimeoutRunnable = null;
        this.liteAppUuid = 0L;
    }

    public final void onLiteAppCreate(long j16) {
        m2.j(TAG, this + ", on liteapp create, appUuid: " + j16 + ", sessionId=" + this.sessionId, null);
        this.liteAppUuid = j16;
        ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Md(j16, "kindaLiteUseCase", this);
        String str = this.sessionId;
        if (str != null) {
            KindaLiteStore.INSTANCE.getInstance().addStoreCallback(str, this);
        }
        KindaLiteStore.INSTANCE.getInstance().initStore();
    }

    public final void onLiteAppPaySucceed() {
        m2.j(TAG, this + ", on liteapp pay succeed, appUuid=" + this.liteAppUuid, null);
    }

    public final void onLiteAppPaying() {
        m2.j(TAG, this + ", on liteapp paying, appUuid=" + this.liteAppUuid, null);
    }

    public final void onLiteAppRunning() {
        m2.j(TAG, this + ", on liteapp running, appUuid=" + this.liteAppUuid + ", sessionId=" + this.sessionId, null);
    }

    public final void onLiteAppStopped() {
        m2.j(TAG, this + ", on liteapp stopped, current=" + this.fsm.getState() + ", hasInvokedCallback=" + this.hasInvokedCallback, null);
        boolean z16 = b1.f264818a;
        b1.f264823f = false;
        if (!this.hasInvokedCallback) {
            m2.j(TAG, this + ", fallback callback on stop (empty data)", null);
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            UseCaseCallback useCaseCallback = this.callbackBlock;
            if (useCaseCallback != null) {
                useCaseCallback.call(iTransmitKvDataCreate);
            }
            this.hasInvokedCallback = true;
        }
        a aVar = this.stopUseCaseCompletion;
        if (aVar != null) {
            aVar.invoke();
        }
        this.stopUseCaseCompletion = null;
        cleanup();
    }

    private final void reportNativeStartUseCase(ITransmitKvData iTransmitKvData) {
        String string;
        String string2;
        try {
            ReportServiceImpl reportServiceImpl = new ReportServiceImpl();
            WxaLiteAppInfo wxaLiteAppInfoZb = ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Zb("wxalite2264f3d3bd4efb9d089e6893879d404f@pay");
            WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoDb = ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Db();
            String str = wxaLiteAppInfoZb != null ? wxaLiteAppInfoZb.version : null;
            if (str == null) {
                str = "";
            }
            String str2 = wxaLiteAppBaselibInfoDb != null ? wxaLiteAppBaselibInfoDb.version : null;
            if (str2 == null) {
                str2 = "";
            }
            String strValueOf = String.valueOf(reportServiceImpl.svrTimeMs());
            String strValueOf2 = String.valueOf(System.currentTimeMillis());
            if (iTransmitKvData == null || (string = Integer.valueOf(iTransmitKvData.getInt("payScene")).toString()) == null) {
                string = "";
            }
            if (iTransmitKvData == null || (string2 = Integer.valueOf(iTransmitKvData.getInt("payChannel")).toString()) == null) {
                string2 = "";
            }
            String string3 = iTransmitKvData != null ? iTransmitKvData.getString("nativeReportSessionId") : null;
            if (string3 == null) {
                string3 = "";
            }
            String str3 = "app_id=wxalite2264f3d3bd4efb9d089e6893879d404f@pay&liteapp_version=" + str + "&baselib_version=" + str2;
            ArrayList arrayList = new ArrayList();
            arrayList.add("1");
            String str4 = this.sessionId;
            if (str4 == null) {
                str4 = "";
            }
            arrayList.add(str4);
            arrayList.add("0");
            arrayList.add("nativeStartUseCase");
            arrayList.add(strValueOf);
            arrayList.add("1");
            arrayList.add("");
            arrayList.add(string);
            arrayList.add(string2);
            arrayList.add(string3);
            arrayList.add(strValueOf2);
            arrayList.add(str3);
            String strA = f2.a(arrayList, ",");
            m2.j(TAG, "reportNativeStartUseCase: %s", strA);
            reportServiceImpl.kvStat(15582, strA);
            String str5 = this.sessionId + ",1,0,0,0,0,0,0,0,0,59";
            m2.j(TAG, "reportNativeStartUseCase35975: %s", str5);
            reportServiceImpl.kvStat(35075, str5);
        } catch (Exception e16) {
            m2.e(TAG, "reportNativeStartUseCase error: %s", e16.getMessage());
        }
    }

    private final void reportStopKindaLiteUseCaseSuccess() {
        try {
            ReportServiceImpl reportServiceImpl = new ReportServiceImpl();
            String str = this.sessionId + ",2,0,0,0,0,0,0,0,0,59,35,41";
            m2.j(TAG, "reportStopKindaLiteUseCaseSuccess: %s", str);
            reportServiceImpl.kvStat(35075, str);
        } catch (Exception e16) {
            m2.e(TAG, "reportStopKindaLiteUseCaseSuccess error: %s", e16.getMessage());
        }
    }

    public final void reportStopKindaLiteUseCaseTimeout() {
        try {
            ReportServiceImpl reportServiceImpl = new ReportServiceImpl();
            String str = this.sessionId + ",2,0,0,0,0,0,0,0,0,59,35,42";
            m2.j(TAG, "reportStopKindaLiteUseCaseTimeout: %s", str);
            reportServiceImpl.kvStat(35075, str);
        } catch (Exception e16) {
            m2.e(TAG, "reportStopKindaLiteUseCaseTimeout error: %s", e16.getMessage());
        }
    }

    public static /* synthetic */ void start$default(KindaLiteUseCase kindaLiteUseCase, String str, ITransmitKvData iTransmitKvData, UseCaseCallback useCaseCallback, boolean z16, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        kindaLiteUseCase.start(str, iTransmitKvData, useCaseCallback, z16);
    }

    public final void startLiteApp(String str, ITransmitKvData iTransmitKvData) throws UnsupportedEncodingException {
        String str2;
        String json;
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalite2264f3d3bd4efb9d089e6893879d404f@pay");
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "pages/index/entry");
        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, true);
        String string = r4.H("mmkv_id_uat").getString("uat_script_id", null);
        m2.j(TAG, "uatScriptId: " + string, null);
        if (string == null || string.length() == 0) {
            str2 = "use_case=" + str + "&session_id=" + this.sessionId + "&native_start_time=" + System.currentTimeMillis();
        } else {
            str2 = "use_case=" + str + "&session_id=" + this.sessionId + "&uat_script_id=" + string + "&native_start_time=" + System.currentTimeMillis();
        }
        if (iTransmitKvData != null && (json = iTransmitKvData.toJson()) != null) {
            String str3 = str2 + "&entry_data=" + r0.b(json, rv.f32703b);
            if (str3 != null) {
                str2 = str3;
            }
        }
        bundle.putString("query", str2);
        m2.j(TAG, "openLiteAppInfo " + bundle, null);
        if (!o.b(str, "scanQRCodePay")) {
            com.tencent.liteapp.framework.dynamic_module.b.f27513a.a(true);
        }
        Context context = KindaContext.get();
        if (context == null) {
            context = a3.f181960a;
        }
        ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Zd(context, bundle, true, false, null, new f0() { // from class: com.tencent.kinda.framework.kindalite.KindaLiteUseCase.startLiteApp.1
            public C00771() {
            }

            @Override // i40.f0
            public void cancel() {
                com.tencent.liteapp.framework.dynamic_module.b.f27513a.a(false);
                m2.e(KindaLiteUseCase.TAG, "start liteapp cancel, sessionId=" + KindaLiteUseCase.this.sessionId, null);
                KindaLiteUseCase.this.fsm.dispatch(LiteEvent.StartCancelled.INSTANCE);
            }

            @Override // i40.f0
            public void fail() {
                com.tencent.liteapp.framework.dynamic_module.b.f27513a.a(false);
                m2.e(KindaLiteUseCase.TAG, "start liteapp fail, sessionId=" + KindaLiteUseCase.this.sessionId, null);
                KindaLiteUseCase.this.fsm.dispatch(LiteEvent.StartFailed.INSTANCE);
            }

            @Override // i40.f0
            public boolean listenOnCreate() {
                return true;
            }

            @Override // i40.f0
            public void onCreate(long j16) {
                KindaLiteUseCase.this.onLiteAppCreate(j16);
            }

            @Override // i40.f0
            public void success() {
                m2.j(KindaLiteUseCase.TAG, "start liteapp success", null);
            }
        });
    }

    private final void startNativeRoute(String str, int i16) {
        t0 t0Var = (t0) t0.f344539d;
        t0Var.getClass();
        t0Var.z(new Runnable() { // from class: com.tencent.kinda.framework.kindalite.KindaLiteUseCase.startNativeRoute.1
            final /* synthetic */ String $routeInfo;

            /*  JADX ERROR: Failed to generate init code
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0002: CONSTRUCTOR  A[DECLARE_VAR, DONT_GENERATE, MD:():void (m), REMOVE, WRAPPED] call: com.tencent.kinda.framework.kindalite.KindaLiteUseCase.startNativeRoute.1.1.<init>():void type: CONSTRUCTOR in method: com.tencent.kinda.framework.kindalite.KindaLiteUseCase.startNativeRoute.1.1.<clinit>():void, file: classes10.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.ClassGen.addInsnBody(ClassGen.java:547)
                	at jadx.core.codegen.ClassGen.addField(ClassGen.java:453)
                	at jadx.core.codegen.ClassGen.addFields(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:285)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:310)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: com.tencent.kinda.framework.kindalite.KindaLiteUseCase.startNativeRoute.1.1
                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:813)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:286)
                	... 12 more
                */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tencent/kinda/gen/ITransmitKvData;", "kotlin.jvm.PlatformType", "it", "Loh5/f0;", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
            /* renamed from: com.tencent.kinda.framework.kindalite.KindaLiteUseCase$startNativeRoute$1$1 */
            public static final class C00061 implements UseCaseCallback {
                public static final C00061 INSTANCE = new C00061();

                @Override // com.tencent.kinda.gen.UseCaseCallback
                public final void call(ITransmitKvData iTransmitKvData) {
                }
            }

            public RunnableC00781(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte[] bArrDecode = Base64.decode(str, 0);
                o.f(bArrDecode, "decode(...)");
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                iTransmitKvDataCreate.putBinary("route_info", bArrDecode);
                KindaApp.appKinda().startUseCase("commonRoute", iTransmitKvDataCreate, C00061.INSTANCE);
            }
        }, i16, false);
    }

    public final void stopLiteApp() throws JSONException {
        m2.j(TAG, this + ", execute stop liteapp, publish notify event, state=" + this.fsm.getState(), null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("notifyType", "stopUseCase");
        ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).xd(this.liteAppUuid, 0L, "pay.kindaNotify", jSONObject);
    }

    public final KindaLiteAppState getLiteAppState() {
        return this.fsm.getState();
    }

    public final void markDiscardedBeforeStart() {
        if (this.discardedBeforeStart) {
            return;
        }
        this.discardedBeforeStart = true;
        m2.s(TAG, this + " discarded before start; will not run", null);
    }

    @Override // com.tencent.kinda.gen.UseCase
    public void notify(ITransmitKvData iTransmitKvData) {
        m2.j(TAG, "notify " + iTransmitKvData, null);
    }

    @Override // com.tencent.kinda.framework.kindalite.KindaLiteStoreCallback
    public boolean onStoreDispatch(long instanceId, String actionName, JSONObject data, int callbackId) throws JSONException {
        String lowerCase;
        KJSEvent kJSEvent;
        o.g(data, "data");
        m2.j(TAG, "storeCallback instanceId: " + instanceId + " actionName: " + actionName + " data: " + data + " callbackId: " + callbackId, null);
        if (actionName != null) {
            lowerCase = actionName.toLowerCase(Locale.ROOT);
            o.f(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        Locale locale = Locale.ROOT;
        String lowerCase2 = "jsEventEndWithResult".toLowerCase(locale);
        o.f(lowerCase2, "toLowerCase(...)");
        if (x8.D0(lowerCase, lowerCase2) && this.jsEvent != null) {
            String strOptString = data.optString("result");
            JSONObject jSONObjectOptJSONObject = data.optJSONObject(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO);
            boolean zOptBoolean = data.optBoolean("closeWebView");
            String strOptString2 = data.optString("routeInfo");
            int iOptInt = data.optInt("routeDelayInMs");
            HashMap mapC = jSONObjectOptJSONObject != null ? d.f288290a.c(jSONObjectOptJSONObject) : new HashMap();
            KJSEvent kJSEvent2 = this.jsEvent;
            if (kJSEvent2 != null) {
                kJSEvent2.kindaEndWithResult(strOptString, mapC);
            }
            if (zOptBoolean && (kJSEvent = this.jsEvent) != null) {
                kJSEvent.kindaCloseWebViewImpl(true, new VoidCallback() { // from class: com.tencent.kinda.framework.kindalite.KindaLiteUseCase.onStoreDispatch.1
                    @Override // com.tencent.kinda.gen.VoidCallback
                    public void call() {
                        m2.j(KindaLiteUseCase.TAG, "webView closed", null);
                    }
                });
            }
            o.d(strOptString2);
            if (strOptString2.length() > 0) {
                startNativeRoute(strOptString2, iOptInt);
            }
            return false;
        }
        String lowerCase3 = "jsEventCloseWebView".toLowerCase(locale);
        o.f(lowerCase3, "toLowerCase(...)");
        if (x8.D0(lowerCase, lowerCase3) && this.jsEvent != null) {
            boolean zOptBoolean2 = data.optBoolean("animated");
            KJSEvent kJSEvent3 = this.jsEvent;
            if (kJSEvent3 != null) {
                kJSEvent3.kindaCloseWebViewImpl(zOptBoolean2, new VoidCallback() { // from class: com.tencent.kinda.framework.kindalite.KindaLiteUseCase.onStoreDispatch.2
                    @Override // com.tencent.kinda.gen.VoidCallback
                    public void call() {
                        m2.j(KindaLiteUseCase.TAG, "webView closed", null);
                    }
                });
            }
            return false;
        }
        String lowerCase4 = "useCaseCallback".toLowerCase(locale);
        o.f(lowerCase4, "toLowerCase(...)");
        if (x8.D0(lowerCase, lowerCase4) && this.callbackBlock != null) {
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            c cVar = d.f288290a;
            o.d(iTransmitKvDataCreate);
            cVar.b(data, iTransmitKvDataCreate);
            m2.j(TAG, "UseCaseCallback invoked by store (useCaseCallback), marking hasInvokedCallback=true", null);
            UseCaseCallback useCaseCallback = this.callbackBlock;
            if (useCaseCallback != null) {
                useCaseCallback.call(iTransmitKvDataCreate);
            }
            this.hasInvokedCallback = true;
            return false;
        }
        String lowerCase5 = "updateLiteAppState".toLowerCase(locale);
        o.f(lowerCase5, "toLowerCase(...)");
        if (x8.D0(lowerCase, lowerCase5)) {
            KindaLiteAppState kindaLiteAppStateFromCode = KindaLiteAppState.INSTANCE.fromCode(data.optInt("liteAppState"));
            m2.j(TAG, "updateLiteAppState reported=" + kindaLiteAppStateFromCode + " current=" + this.fsm.getState(), null);
            int i16 = kindaLiteAppStateFromCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kindaLiteAppStateFromCode.ordinal()];
            if (i16 == 1) {
                this.fsm.dispatch(LiteEvent.JsRunning.INSTANCE);
            } else if (i16 == 2) {
                this.fsm.dispatch(LiteEvent.JsPaying.INSTANCE);
            } else if (i16 != 3) {
                m2.s(TAG, "updateLiteAppState invalid state: " + kindaLiteAppStateFromCode, null);
            } else {
                this.fsm.dispatch(LiteEvent.JsPaySucceeded.INSTANCE);
            }
        }
        return false;
    }

    @Override // com.tencent.kinda.gen.UseCase
    public void preStepDidDestory() {
        m2.j(TAG, "preStepDidDestory", null);
    }

    public final void start(String url, ITransmitKvData data, UseCaseCallback callback, boolean z16) {
        o.g(url, "url");
        o.g(data, "data");
        o.g(callback, "callback");
        m2.j(TAG, "start useCase " + url + " isDuplicate=" + z16 + " sessionId=" + this.sessionId, null);
        boolean z17 = b1.f264818a;
        b1.f264823f = true;
        this.hasInvokedCallback = false;
        if (z16) {
            reportStopKindaLiteUseCaseSuccess();
        }
        this.jsEvent = data.getJSEvent("JSEvent");
        this.callbackBlock = callback;
        reportNativeStartUseCase(data);
        this.fsm.dispatch(new LiteEvent.StartRequested(url, data));
    }

    public final void stop(a completion) {
        o.g(completion, "completion");
        m2.j(TAG, this + ", stop useCase, current=" + this.fsm.getState(), null);
        this.stopUseCaseCompletion = completion;
        if (this.fsm.getState() == KindaLiteAppState.Idle) {
            m2.j(TAG, this + ", stop while Idle -> immediate cleanup & onLiteAppStopped", null);
            this.fsm.dispatch(LiteEvent.StopRequested.INSTANCE);
            return;
        }
        kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        g0Var.f292780d = 10000L;
        String strJ = qy1.d.g().j("clicfg_kinda_lite_usecase_stop_timeout_android", "", false, false);
        o.d(strJ);
        if (strJ.length() > 0) {
            g0Var.f292780d = Long.parseLong(strJ);
        }
        RunnableC00791 runnableC00791 = new Runnable() { // from class: com.tencent.kinda.framework.kindalite.KindaLiteUseCase.stop.1
            final /* synthetic */ kotlin.jvm.internal.g0 $timeout;

            public RunnableC00791(kotlin.jvm.internal.g0 g0Var2) {
                g0Var = g0Var2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                m2.e(KindaLiteUseCase.TAG, KindaLiteUseCase.this + ", stop timeout, " + g0Var.f292780d + "ms, stopUseCaseCompletion:" + KindaLiteUseCase.this.stopUseCaseCompletion, null);
                if (KindaLiteUseCase.this.liteAppUuid != 0) {
                    m2.j(KindaLiteUseCase.TAG, "stop timeout: close liteapp directly, appUuid=" + KindaLiteUseCase.this.liteAppUuid, null);
                    LiteAppCenter.closeWindow(KindaLiteUseCase.this.liteAppUuid, new Intent());
                }
                KindaLiteUseCase.this.fsm.dispatch(LiteEvent.LiteAppDestroyed.INSTANCE);
                KindaLiteUseCase.this.reportStopKindaLiteUseCaseTimeout();
            }
        };
        this.stopTimeoutHandler.postDelayed(runnableC00791, g0Var2.f292780d);
        this.stopTimeoutRunnable = runnableC00791;
        this.fsm.dispatch(LiteEvent.StopRequested.INSTANCE);
    }

    public String toString() {
        return "KindaLiteUseCase(sessionId:" + this.sessionId + ", liteAppUuid:" + this.liteAppUuid + ", liteAppState:" + getLiteAppState() + ", discarded:" + this.discardedBeforeStart + ')';
    }

    /* renamed from: wasDiscardedBeforeStart, reason: from getter */
    public final boolean getDiscardedBeforeStart() {
        return this.discardedBeforeStart;
    }
}
