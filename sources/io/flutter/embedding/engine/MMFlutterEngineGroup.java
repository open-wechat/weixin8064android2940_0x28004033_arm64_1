package io.flutter.embedding.engine;

import android.content.Context;
import bd0.q1;
import bd0.z0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import di5.l;
import di5.p;
import io.flutter.FlutterInjector;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineGroup;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.loader.FlutterLoader;
import io.flutter.embedding.engine.plugins.util.GeneratedPluginRegister;
import io.flutter.plugin.platform.PlatformViewsController;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.n0;
import uh5.a;
import vh5.d;
import vh5.f;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001;B#\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u00a2\u0006\u0004\b9\u0010:J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086@\u00a2\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0004\b\r\u0010\u000eJR\u0010\r\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0086@\u00a2\u0006\u0004\b\r\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0004\b\u001a\u0010\u000eJ\"\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0003H\u0007J\u000e\u0010\r\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020 R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006\u00a2\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00038\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b$\u0010%R(\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0&8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010,\u001a\u0004\b)\u0010*R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b7\u00108\u00a8\u0006<"}, d2 = {"Lio/flutter/embedding/engine/MMFlutterEngineGroup;", "", "", "", "dartVmArgs", "Lio/flutter/embedding/engine/FlutterShellArgs;", "createFlutterShellArgs", "([Ljava/lang/String;)Lio/flutter/embedding/engine/FlutterShellArgs;", "Lbd0/z0;", "createAndRunDefaultEngine", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/flutter/embedding/engine/MMFlutterEngineGroup$Options;", "options", "createAndRunEngine", "(Lio/flutter/embedding/engine/MMFlutterEngineGroup$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/flutter/embedding/engine/dart/DartExecutor$DartEntrypoint;", "dartEntrypoint", "Lbd0/q1;", "initialRoute", "", "automaticallyRegisterPlugins", "autoRunEngine", "Lkotlin/Function1;", "Loh5/f0;", "engineSetup", "(Lio/flutter/embedding/engine/dart/DartExecutor$DartEntrypoint;Lbd0/q1;ZZLdi5/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAndRunEngineAsync", "Landroid/content/Context;", "context", "plugin", "Lio/flutter/embedding/engine/FlutterEngine;", "createEngine", "Lio/flutter/embedding/engine/FlutterEngineGroup$Options;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "TAG", "Ljava/lang/String;", "", "activeEngines", "Ljava/util/List;", "getActiveEngines", "()Ljava/util/List;", "getActiveEngines$annotations", "()V", "", "destroyEngineCount", "I", "getDestroyEngineCount", "()I", "setDestroyEngineCount", "(I)V", "rootEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "Lkotlinx/coroutines/x0;", "mainScope", "Lkotlinx/coroutines/x0;", "<init>", "(Landroid/content/Context;[Ljava/lang/String;)V", "Options", "mm_foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MMFlutterEngineGroup {
    private final String TAG;
    private final List<FlutterEngine> activeEngines;
    private final Context context;
    private int destroyEngineCount;
    private x0 mainScope;
    private FlutterEngine rootEngine;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b;\u0010<J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u001c\u0010\u0013\u001a\u00020\u00002\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fR\u0017\u0010\u0015\u001a\u00020\u00148\u0006\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R(\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR(\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR*\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\r\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00028\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b0\u00101R\"\u00102\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u0010/\u001a\u0004\b3\u00101\"\u0004\b4\u00105R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010/\u001a\u0004\b6\u00101\"\u0004\b\u0004\u00105R@\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\u0012\u00107\u001a\u0004\b8\u00109R$\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00028\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b:\u00101\u00a8\u0006="}, d2 = {"Lio/flutter/embedding/engine/MMFlutterEngineGroup$Options;", "", "", "shareIsolateMode", "setShareIsolateMode", "autoRunEngine", "setAutoRunEngine", "Lio/flutter/embedding/engine/dart/DartExecutor$DartEntrypoint;", "dartEntrypoint", "setDartEntrypoint", "Lbd0/q1;", "initialRoute", "setInitialRoute", "automaticallyRegisterPlugins", "setAutomaticallyRegisterPlugins", "Lkotlin/Function1;", "Lbd0/z0;", "Loh5/f0;", "engineSetup", "setEngineSetup", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "<set-?>", "Lio/flutter/embedding/engine/dart/DartExecutor$DartEntrypoint;", "getDartEntrypoint", "()Lio/flutter/embedding/engine/dart/DartExecutor$DartEntrypoint;", "Lbd0/q1;", "getInitialRoute", "()Lbd0/q1;", "", "", "dartEntrypointArgs", "Ljava/util/List;", "getDartEntrypointArgs", "()Ljava/util/List;", "setDartEntrypointArgs", "(Ljava/util/List;)V", "Lio/flutter/plugin/platform/PlatformViewsController;", "platformViewsController", "Lio/flutter/plugin/platform/PlatformViewsController;", "getPlatformViewsController", "()Lio/flutter/plugin/platform/PlatformViewsController;", "setPlatformViewsController", "(Lio/flutter/plugin/platform/PlatformViewsController;)V", "Z", "getAutomaticallyRegisterPlugins", "()Z", "waitForRestorationData", "getWaitForRestorationData", "setWaitForRestorationData", "(Z)V", "getShareIsolateMode", "Ldi5/l;", "getEngineSetup", "()Ldi5/l;", "getAutoRunEngine", "<init>", "(Landroid/content/Context;)V", "mm_foundation_release"}, k = 1, mv = {1, 9, 0})
    public static final class Options {
        private boolean autoRunEngine;
        private boolean automaticallyRegisterPlugins;
        private final Context context;
        private DartExecutor.DartEntrypoint dartEntrypoint;
        private List<String> dartEntrypointArgs;
        private l engineSetup;
        private q1 initialRoute;
        private PlatformViewsController platformViewsController;
        private boolean shareIsolateMode;
        private boolean waitForRestorationData;

        public Options(Context context) {
            o.g(context, "context");
            this.context = context;
            this.autoRunEngine = true;
        }

        public final boolean getAutoRunEngine() {
            return this.autoRunEngine;
        }

        public final boolean getAutomaticallyRegisterPlugins() {
            return this.automaticallyRegisterPlugins;
        }

        public final Context getContext() {
            return this.context;
        }

        public final DartExecutor.DartEntrypoint getDartEntrypoint() {
            return this.dartEntrypoint;
        }

        public final List<String> getDartEntrypointArgs() {
            return this.dartEntrypointArgs;
        }

        public final l getEngineSetup() {
            return this.engineSetup;
        }

        public final q1 getInitialRoute() {
            return this.initialRoute;
        }

        public final PlatformViewsController getPlatformViewsController() {
            return this.platformViewsController;
        }

        public final boolean getShareIsolateMode() {
            return this.shareIsolateMode;
        }

        public final boolean getWaitForRestorationData() {
            return this.waitForRestorationData;
        }

        public final Options setAutoRunEngine(boolean autoRunEngine) {
            this.autoRunEngine = autoRunEngine;
            return this;
        }

        public final Options setAutomaticallyRegisterPlugins(boolean automaticallyRegisterPlugins) {
            this.automaticallyRegisterPlugins = automaticallyRegisterPlugins;
            return this;
        }

        public final Options setDartEntrypoint(DartExecutor.DartEntrypoint dartEntrypoint) {
            this.dartEntrypoint = dartEntrypoint;
            return this;
        }

        public final void setDartEntrypointArgs(List<String> list) {
            this.dartEntrypointArgs = list;
        }

        public final Options setEngineSetup(l lVar) {
            this.engineSetup = lVar;
            return this;
        }

        public final Options setInitialRoute(q1 initialRoute) {
            this.initialRoute = initialRoute;
            return this;
        }

        public final void setPlatformViewsController(PlatformViewsController platformViewsController) {
            this.platformViewsController = platformViewsController;
        }

        /* renamed from: setShareIsolateMode */
        public final void m309setShareIsolateMode(boolean z16) {
            this.shareIsolateMode = z16;
        }

        public final void setWaitForRestorationData(boolean z16) {
            this.waitForRestorationData = z16;
        }

        public final Options setShareIsolateMode(boolean shareIsolateMode) {
            this.shareIsolateMode = shareIsolateMode;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016\u00a8\u0006\u0005"}, d2 = {"io/flutter/embedding/engine/MMFlutterEngineGroup$createAndRunEngine$3", "Lio/flutter/embedding/engine/FlutterEngine$EngineLifecycleListener;", "Loh5/f0;", "onPreEngineRestart", "onEngineWillDestroy", "mm_foundation_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: io.flutter.embedding.engine.MMFlutterEngineGroup$createAndRunEngine$3 */
    public static final class AnonymousClass3 implements FlutterEngine.EngineLifecycleListener {
        final /* synthetic */ FlutterEngine $engineToCleanUpOnDestroy;

        public AnonymousClass3(FlutterEngine flutterEngine) {
            flutterEngine = flutterEngine;
        }

        @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
        public void onEngineWillDestroy() {
            MMFlutterEngineGroup.this.getActiveEngines().remove(flutterEngine);
            if (MMFlutterEngineGroup.this.getActiveEngines().size() == 0) {
                MMFlutterEngineGroup.this.rootEngine = null;
            }
        }

        @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
        public void onPreEngineRestart() {
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @f(c = "io.flutter.embedding.engine.MMFlutterEngineGroup", f = "MMFlutterEngineGroup.kt", l = {136, u1.CTRL_INDEX, ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS}, m = "createAndRunEngineAsync")
    /* renamed from: io.flutter.embedding.engine.MMFlutterEngineGroup$createAndRunEngineAsync$1 */
    public static final class AnonymousClass1 extends d {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MMFlutterEngineGroup.this.createAndRunEngineAsync(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "io.flutter.embedding.engine.MMFlutterEngineGroup$createAndRunEngineAsync$2", f = "MMFlutterEngineGroup.kt", l = {}, m = "invokeSuspend")
    /* renamed from: io.flutter.embedding.engine.MMFlutterEngineGroup$createAndRunEngineAsync$2 */
    public static final class AnonymousClass2 extends vh5.l implements p {
        final /* synthetic */ h0 $dartEntrypoint;
        final /* synthetic */ List<String> $dartEntrypointArgs;
        final /* synthetic */ h0 $engine;
        final /* synthetic */ q1 $initialRoute;
        final /* synthetic */ z0 $mmEngine;
        final /* synthetic */ Options $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(h0 h0Var, Options options, z0 z0Var, q1 q1Var, List<String> list, h0 h0Var2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$engine = h0Var;
            this.$options = options;
            this.$mmEngine = z0Var;
            this.$initialRoute = q1Var;
            this.$dartEntrypointArgs = list;
            this.$dartEntrypoint = h0Var2;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return MMFlutterEngineGroup.this.new AnonymousClass2(this.$engine, this.$options, this.$mmEngine, this.$initialRoute, this.$dartEntrypointArgs, this.$dartEntrypoint, continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) throws JSONException {
            a aVar = a.f373049d;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Log.i(MMFlutterEngineGroup.this.TAG, "start GeneratedPluginRegister");
            Object obj2 = this.$engine.f292782d;
            o.d(obj2);
            GeneratedPluginRegister.registerGeneratedPlugins((FlutterEngine) obj2);
            Log.i(MMFlutterEngineGroup.this.TAG, "do start engineSetup");
            long jCurrentTimeMillis = System.currentTimeMillis();
            l engineSetup = this.$options.getEngineSetup();
            if (engineSetup != null) {
                engineSetup.invoke(this.$mmEngine);
            }
            Log.i(MMFlutterEngineGroup.this.TAG, "engineSetup cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            q1 q1Var = this.$initialRoute;
            if (q1Var != null) {
                List<String> list = this.$dartEntrypointArgs;
                q1Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    if (q1Var.f14418g != null) {
                        jSONObject.put("initParams", new JSONObject(q1Var.f14418g));
                    }
                } catch (JSONException unused) {
                }
                String string = jSONObject.toString();
                o.f(string, "getEmojiParams(...)");
                list.add(string);
                this.$initialRoute.f14415d = this.$mmEngine.f14453a;
                Log.i(MMFlutterEngineGroup.this.TAG, "start setInitialRoute");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Log.i(MMFlutterEngineGroup.this.TAG, "do start setInitialRoute");
                Object obj3 = this.$engine.f292782d;
                o.d(obj3);
                ((FlutterEngine) obj3).getNavigationChannel().setInitialRoute(this.$initialRoute.a());
                Log.i(MMFlutterEngineGroup.this.TAG, "setInitialRoute cost:" + (System.currentTimeMillis() - jCurrentTimeMillis2));
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            Log.i(MMFlutterEngineGroup.this.TAG, "do start executeDartEntrypoint");
            Object obj4 = this.$engine.f292782d;
            o.d(obj4);
            ((FlutterEngine) obj4).getDartExecutor().executeDartEntrypoint((DartExecutor.DartEntrypoint) this.$dartEntrypoint.f292782d, n0.Q0(this.$dartEntrypointArgs));
            Log.i(MMFlutterEngineGroup.this.TAG, "executeDartEntrypoint cost:" + (System.currentTimeMillis() - jCurrentTimeMillis3));
            return f0.f319900a;
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
            return ((AnonymousClass2) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Lio/flutter/embedding/engine/FlutterEngine;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "io.flutter.embedding.engine.MMFlutterEngineGroup$createAndRunEngineAsync$3", f = "MMFlutterEngineGroup.kt", l = {}, m = "invokeSuspend")
    /* renamed from: io.flutter.embedding.engine.MMFlutterEngineGroup$createAndRunEngineAsync$3 */
    public static final class C02613 extends vh5.l implements p {
        final /* synthetic */ di5.a $spawnEngine;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02613(di5.a aVar, Continuation<? super C02613> continuation) {
            super(2, continuation);
            this.$spawnEngine = aVar;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return new C02613(this.$spawnEngine, continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f373049d;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$spawnEngine.invoke();
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super FlutterEngine> continuation) {
            return ((C02613) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "io.flutter.embedding.engine.MMFlutterEngineGroup$createAndRunEngineAsync$4", f = "MMFlutterEngineGroup.kt", l = {}, m = "invokeSuspend")
    /* renamed from: io.flutter.embedding.engine.MMFlutterEngineGroup$createAndRunEngineAsync$4 */
    public static final class AnonymousClass4 extends vh5.l implements p {
        final /* synthetic */ z0 $mmEngine;
        final /* synthetic */ Options $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Options options, z0 z0Var, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$options = options;
            this.$mmEngine = z0Var;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$options, this.$mmEngine, continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f373049d;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            l engineSetup = this.$options.getEngineSetup();
            if (engineSetup == null) {
                return null;
            }
            engineSetup.invoke(this.$mmEngine);
            return f0.f319900a;
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
            return ((AnonymousClass4) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "io.flutter.embedding.engine.MMFlutterEngineGroup$createAndRunEngineAsync$5", f = "MMFlutterEngineGroup.kt", l = {}, m = "invokeSuspend")
    /* renamed from: io.flutter.embedding.engine.MMFlutterEngineGroup$createAndRunEngineAsync$5 */
    public static final class AnonymousClass5 extends vh5.l implements p {
        final /* synthetic */ h0 $dartEntrypoint;
        final /* synthetic */ List<String> $dartEntrypointArgs;
        final /* synthetic */ h0 $engine;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(h0 h0Var, h0 h0Var2, List<String> list, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$engine = h0Var;
            this.$dartEntrypoint = h0Var2;
            this.$dartEntrypointArgs = list;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$engine, this.$dartEntrypoint, this.$dartEntrypointArgs, continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f373049d;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((FlutterEngine) this.$engine.f292782d).getDartExecutor().executeDartEntrypointForce((DartExecutor.DartEntrypoint) this.$dartEntrypoint.f292782d, n0.Q0(this.$dartEntrypointArgs));
            return f0.f319900a;
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
            return ((AnonymousClass5) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016\u00a8\u0006\u0005"}, d2 = {"io/flutter/embedding/engine/MMFlutterEngineGroup$createAndRunEngineAsync$6", "Lio/flutter/embedding/engine/FlutterEngine$EngineLifecycleListener;", "Loh5/f0;", "onPreEngineRestart", "onEngineWillDestroy", "mm_foundation_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: io.flutter.embedding.engine.MMFlutterEngineGroup$createAndRunEngineAsync$6 */
    public static final class AnonymousClass6 implements FlutterEngine.EngineLifecycleListener {
        final /* synthetic */ h0 $engine;

        public AnonymousClass6(h0 h0Var) {
            h0Var = h0Var;
        }

        @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
        public void onEngineWillDestroy() {
            MMFlutterEngineGroup.this.getActiveEngines().remove(h0Var.f292782d);
            if (MMFlutterEngineGroup.this.getActiveEngines().size() == 0) {
                MMFlutterEngineGroup.this.rootEngine = null;
            }
            MMFlutterEngineGroup mMFlutterEngineGroup = MMFlutterEngineGroup.this;
            mMFlutterEngineGroup.setDestroyEngineCount(mMFlutterEngineGroup.getDestroyEngineCount() + 1);
        }

        @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
        public void onPreEngineRestart() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MMFlutterEngineGroup(Context context) {
        this(context, null, 2, null);
        o.g(context, "context");
    }

    public static /* synthetic */ Object createAndRunEngine$default(MMFlutterEngineGroup mMFlutterEngineGroup, DartExecutor.DartEntrypoint dartEntrypoint, q1 q1Var, boolean z16, boolean z17, l lVar, Continuation continuation, int i16, Object obj) {
        return mMFlutterEngineGroup.createAndRunEngine(dartEntrypoint, (i16 & 2) != 0 ? null : q1Var, (i16 & 4) != 0 ? true : z16, (i16 & 8) != 0 ? true : z17, (i16 & 16) != 0 ? null : lVar, continuation);
    }

    private final FlutterShellArgs createFlutterShellArgs(String[] dartVmArgs) {
        if (dartVmArgs == null) {
            dartVmArgs = new String[0];
        }
        return new FlutterShellArgs(dartVmArgs);
    }

    public static /* synthetic */ void getActiveEngines$annotations() {
    }

    public final Object createAndRunDefaultEngine(Continuation<? super z0> continuation) {
        return createAndRunEngine$default(this, null, null, false, false, null, continuation, 30, null);
    }

    public final Object createAndRunEngine(Options options, Continuation<? super z0> continuation) {
        return createAndRunEngineAsync(options, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object createAndRunEngineAsync(io.flutter.embedding.engine.MMFlutterEngineGroup.Options r31, kotlin.coroutines.Continuation<? super bd0.z0> r32) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.MMFlutterEngineGroup.createAndRunEngineAsync(io.flutter.embedding.engine.MMFlutterEngineGroup$Options, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final FlutterEngine createEngine(Context context, boolean automaticallyRegisterPlugins, String plugin) {
        o.g(plugin, "plugin");
        Log.i(this.TAG, "start create engine");
        long jCurrentTimeMillis = System.currentTimeMillis();
        o.d(context);
        FlutterEngine flutterEngine = new FlutterEngine(context, null, FlutterInjector.instance().getFlutterJNIFactory().provideFlutterJNI(), new PlatformViewsController(), null, automaticallyRegisterPlugins, false, plugin);
        Log.i(this.TAG, "create engine cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return flutterEngine;
    }

    public final List<FlutterEngine> getActiveEngines() {
        return this.activeEngines;
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getDestroyEngineCount() {
        return this.destroyEngineCount;
    }

    public final void setDestroyEngineCount(int i16) {
        this.destroyEngineCount = i16;
    }

    public MMFlutterEngineGroup(Context context, String[] strArr) {
        o.g(context, "context");
        this.context = context;
        this.TAG = "MicroMsg.MMFlutterEngineGroup";
        o0 o0Var = p1.f293214a;
        this.mainScope = y0.a(b0.f293133a);
        this.activeEngines = new ArrayList();
        FlutterLoader flutterLoader = FlutterInjector.instance().flutterLoader();
        o.f(flutterLoader, "flutterLoader(...)");
        if (flutterLoader.initialized()) {
            return;
        }
        FlutterShellArgs flutterShellArgsCreateFlutterShellArgs = createFlutterShellArgs(strArr);
        flutterLoader.startInitialization(context.getApplicationContext());
        flutterLoader.ensureInitializationComplete(context.getApplicationContext(), flutterShellArgsCreateFlutterShellArgs.toArray());
    }

    public final Object createAndRunEngine(DartExecutor.DartEntrypoint dartEntrypoint, q1 q1Var, boolean z16, boolean z17, l lVar, Continuation<? super z0> continuation) {
        return createAndRunEngineAsync(new Options(this.context).setDartEntrypoint(dartEntrypoint).setInitialRoute(q1Var).setAutomaticallyRegisterPlugins(z16).setEngineSetup(lVar).setAutoRunEngine(z17).setShareIsolateMode(true), continuation);
    }

    public final FlutterEngine createAndRunEngine(FlutterEngineGroup.Options options) {
        FlutterEngine flutterEngineSpawn;
        o.g(options, "options");
        Context context = options.getContext();
        DartExecutor.DartEntrypoint dartEntrypoint = options.getDartEntrypoint();
        String initialRoute = options.getInitialRoute();
        List<String> dartEntrypointArgs = options.getDartEntrypointArgs();
        PlatformViewsController platformViewsController = options.getPlatformViewsController();
        if (platformViewsController == null) {
            platformViewsController = new PlatformViewsController();
        }
        PlatformViewsController platformViewsController2 = platformViewsController;
        boolean automaticallyRegisterPlugins = options.getAutomaticallyRegisterPlugins();
        boolean waitForRestorationData = options.getWaitForRestorationData();
        DartExecutor.DartEntrypoint dartEntrypointCreateDefault = dartEntrypoint == null ? DartExecutor.DartEntrypoint.createDefault() : dartEntrypoint;
        if (this.activeEngines.size() == 0) {
            o.d(context);
            flutterEngineSpawn = new FlutterEngine(context, null, FlutterInjector.instance().getFlutterJNIFactory().provideFlutterJNI(), new PlatformViewsController(), null, automaticallyRegisterPlugins, false, initialRoute);
            if (initialRoute != null) {
                flutterEngineSpawn.getNavigationChannel().setInitialRoute(initialRoute);
            }
            flutterEngineSpawn.getDartExecutor().executeDartEntrypoint(dartEntrypointCreateDefault, dartEntrypointArgs);
            this.rootEngine = flutterEngineSpawn;
        } else {
            FlutterEngine flutterEngine = this.activeEngines.get(0);
            o.d(flutterEngine);
            flutterEngineSpawn = flutterEngine.spawn(context, dartEntrypointCreateDefault, initialRoute, dartEntrypointArgs, platformViewsController2, automaticallyRegisterPlugins, waitForRestorationData);
        }
        this.activeEngines.add(flutterEngineSpawn);
        flutterEngineSpawn.addEngineLifecycleListener(new FlutterEngine.EngineLifecycleListener() { // from class: io.flutter.embedding.engine.MMFlutterEngineGroup.createAndRunEngine.3
            final /* synthetic */ FlutterEngine $engineToCleanUpOnDestroy;

            public AnonymousClass3(FlutterEngine flutterEngineSpawn2) {
                flutterEngine = flutterEngineSpawn2;
            }

            @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
            public void onEngineWillDestroy() {
                MMFlutterEngineGroup.this.getActiveEngines().remove(flutterEngine);
                if (MMFlutterEngineGroup.this.getActiveEngines().size() == 0) {
                    MMFlutterEngineGroup.this.rootEngine = null;
                }
            }

            @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
            public void onPreEngineRestart() {
            }
        });
        return flutterEngineSpawn2;
    }

    public /* synthetic */ MMFlutterEngineGroup(Context context, String[] strArr, int i16, i iVar) {
        this(context, (i16 & 2) != 0 ? null : strArr);
    }
}
