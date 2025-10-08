package uf5;

import android.content.Intent;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import qf5.n;

/* loaded from: classes12.dex */
public class a {

    /* renamed from: a */
    public int f372716a;

    /* renamed from: b */
    public final LiteAppReporter f372717b;

    /* renamed from: c */
    public final l f372718c;

    /* renamed from: d */
    public FlutterView f372719d;

    /* renamed from: e */
    public PlatformPlugin f372720e;

    /* renamed from: f */
    public final sf5.c f372721f;

    /* renamed from: g */
    public final j f372722g = new j(this);

    /* renamed from: h */
    public final FlutterUiDisplayListener f372723h = new b(this);

    /* renamed from: i */
    public k f372724i = null;

    public a(l lVar, int i16, LiteAppReporter liteAppReporter) {
        FlutterEngine flutterEngineH;
        boolean z16;
        this.f372717b = null;
        this.f372718c = lVar;
        this.f372717b = liteAppReporter;
        this.f372716a = i16;
        n nVarI = n.i();
        int i17 = this.f372716a;
        nVarI.getClass();
        if (i17 == 0 || (flutterEngineH = n.i().h(i17)) == null) {
            z16 = false;
        } else {
            if (nVarI.f336582c == flutterEngineH) {
                nVarI.f336582c = null;
                nVarI.f336587h = Boolean.FALSE;
            }
            z16 = true;
        }
        if (!z16) {
            tf5.c.c("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "Setting up FlutterEngine. engineId:%d", Integer.valueOf(this.f372716a));
            a();
            this.f372716a = n.i().p(false, liteAppReporter);
            if (b() != null) {
                tf5.c.c("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "flutter engine is not null. engineId:%d", Integer.valueOf(this.f372716a));
                if (liteAppReporter != null) {
                    liteAppReporter.logStart(StartAction.LOAD_FLUTTER_ENGINE_SUCCESS);
                }
            } else {
                tf5.c.b("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "flutter engine is null. engineId:%d", Integer.valueOf(this.f372716a));
                if (liteAppReporter != null) {
                    liteAppReporter.logStart(StartAction.LOAD_FLUTTER_ENGINE_FAILED);
                }
            }
        }
        this.f372721f = new sf5.a(lVar.getFlutterActivity(), this.f372716a);
    }

    public final void a() {
        if (this.f372718c == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    public FlutterEngine b() {
        return n.i().h(this.f372716a);
    }

    public void c(int i16, int i17, Intent intent) {
        a();
        FlutterEngine flutterEngineB = b();
        if (flutterEngineB == null) {
            tf5.c.e("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.", new Object[0]);
            return;
        }
        tf5.c.d("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "Forwarding onActivityResult() to FlutterEngine:\nrequestCode: " + i16 + "\nresultCode: " + i17 + "\ndata: " + intent, new Object[0]);
        flutterEngineB.getActivityControlSurface().onActivityResult(i16, i17, intent);
    }

    public void d(boolean z16, boolean z17) {
        tf5.c.c("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onBackPressed", new Object[0]);
        FlutterEngine flutterEngineB = b();
        a();
        if (flutterEngineB == null) {
            tf5.c.e("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.", new Object[0]);
            l lVar = this.f372718c;
            if (lVar.getActivity() != null) {
                lVar.getActivity().finish();
                return;
            }
            return;
        }
        tf5.c.d("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "Forwarding onBackPressed() to FlutterEngine.", new Object[0]);
        sf5.c cVar = this.f372721f;
        i iVar = new i(this);
        sf5.a aVar = (sf5.a) cVar;
        aVar.getClass();
        tf5.c.c("WxaRouter.DefaultFlutterViewLifecycle", "onBackPressed", new Object[0]);
        HashMap map = new HashMap();
        map.put("activityId", aVar.f355724a.getFlutterViewId());
        map.put("animation", Boolean.valueOf(z16));
        map.put("popPage", Boolean.valueOf(z17));
        n.i().l(aVar.f355725b, "onBackPressed", map, iVar);
    }

    public void e() {
        tf5.c.c("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onCreate. engineId:%d", Integer.valueOf(this.f372716a));
        a();
        l lVar = this.f372718c;
        this.f372720e = lVar.providePlatformPlugin(lVar.getActivity(), b());
        lVar.configureFlutterEngine(b());
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View f(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uf5.a.f(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    public void g(final boolean z16) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(this.f372716a);
        objArr[1] = z16 ? "true" : "false";
        tf5.c.c("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onDestroy() engineId:%d closeView:%s", objArr);
        sf5.c cVar = this.f372721f;
        final Map mapA = ((sf5.a) cVar).a();
        final int i16 = this.f372716a;
        Runnable runnable = new Runnable() { // from class: uf5.a$$a
            @Override // java.lang.Runnable
            public final void run() {
                n nVarI = n.i();
                int i17 = i16;
                Map map = mapA;
                nVarI.k(i17, "onDestroyView", map);
                if (z16) {
                    n.i().k(i17, "closeView", map);
                }
                n.i().q(i17);
            }
        };
        l lVar = this.f372718c;
        boolean zA0 = lVar.a0(runnable);
        if (zA0) {
            sf5.a aVar = (sf5.a) cVar;
            aVar.getClass();
            n.i().k(aVar.f355725b, "keepAlive", aVar.a());
        }
        Object[] objArr2 = new Object[2];
        objArr2[0] = Integer.valueOf(this.f372716a);
        objArr2[1] = zA0 ? "true" : "false";
        tf5.c.d("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onDestroyView. engineId:%d onlyDetach:%s", objArr2);
        if (!zA0) {
            sf5.a aVar2 = (sf5.a) cVar;
            aVar2.getClass();
            n.i().k(aVar2.f355725b, "onDestroyView", aVar2.a());
        }
        a();
        if (z16) {
            tf5.c.d("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onCloseView()", new Object[0]);
            if (!zA0) {
                sf5.a aVar3 = (sf5.a) cVar;
                aVar3.getClass();
                n.i().k(aVar3.f355725b, "closeView", aVar3.a());
            }
        }
        PlatformPlugin platformPlugin = this.f372720e;
        if (platformPlugin != null) {
            platformPlugin.destroy();
            this.f372720e = null;
        }
        n nVarI = n.i();
        sf5.b flutterActivity = lVar.getFlutterActivity();
        FlutterView flutterView = this.f372719d;
        int i17 = this.f372716a;
        nVarI.getClass();
        tf5.c.c("WxaRouter.WxaRouter", "destroy activityId:%s engineId:%d", flutterActivity.getFlutterViewId(), Integer.valueOf(i17));
        if (nVarI.f336586g.indexOfKey(i17) < 0) {
            tf5.c.b("WxaRouter.WxaRouter", "destroy fail", new Object[0]);
            return;
        }
        if (flutterView != null) {
            flutterView.detachFromFlutterEngine();
        } else {
            tf5.c.b("WxaRouter.WxaRouter", "destroy view is null", new Object[0]);
        }
        FlutterEngine flutterEngineH = nVarI.h(i17);
        if (lVar.shouldAttachEngineToActivity()) {
            tf5.c.a("WxaRouter.WxaRouter", "detachFromActivity", new Object[0]);
            if (lVar.getActivity().isChangingConfigurations()) {
                flutterEngineH.getActivityControlSurface().detachFromActivityForConfigChanges();
            } else {
                flutterEngineH.getActivityControlSurface().detachFromActivity();
            }
        }
        if (!zA0) {
            nVarI.q(i17);
        }
        nVarI.f336585f.remove(flutterActivity.getFlutterViewId());
        sf5.b bVar = nVarI.f336584e;
        if (bVar == null || bVar != flutterActivity) {
            return;
        }
        tf5.c.c("WxaRouter.WxaRouter", "detach current activity. set CurrentActivity null", new Object[0]);
        nVarI.f336584e = null;
    }

    public void h(Intent intent) {
        a();
        FlutterEngine flutterEngineB = b();
        if (flutterEngineB == null) {
            tf5.c.e("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.", new Object[0]);
        } else {
            tf5.c.d("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "Forwarding onNewIntent() to FlutterEngine.", new Object[0]);
            flutterEngineB.getActivityControlSurface().onNewIntent(intent);
        }
    }

    public void i() {
        tf5.c.c("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onPause. engineId:%d", Integer.valueOf(this.f372716a));
        b();
        sf5.a aVar = (sf5.a) this.f372721f;
        aVar.getClass();
        n.i().k(aVar.f355725b, "onPauseView", aVar.a());
        n nVarI = n.i();
        FlutterView flutterView = this.f372719d;
        int i16 = this.f372716a;
        nVarI.getClass();
        tf5.c.c("WxaRouter.WxaRouter", "appIsInactive view:%d engineId:%d", Integer.valueOf(flutterView.hashCode()), Integer.valueOf(i16));
        FlutterEngine flutterEngineH = nVarI.h(i16);
        if (flutterEngineH == null) {
            tf5.c.b("WxaRouter.WxaRouter", "engine is nil", new Object[0]);
        } else {
            flutterEngineH.getLifecycleChannel().appIsInactive();
        }
        a();
    }

    public void j() {
        tf5.c.c("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onPostResume. engineId:%d", Integer.valueOf(this.f372716a));
        FlutterEngine flutterEngineB = b();
        a();
        if (flutterEngineB == null) {
            tf5.c.e("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.", new Object[0]);
            return;
        }
        PlatformPlugin platformPlugin = this.f372720e;
        if (platformPlugin != null) {
            platformPlugin.updateSystemUiOverlays();
        }
    }

    public void k(int i16, String[] strArr, int[] iArr) {
        a();
        FlutterEngine flutterEngineB = b();
        if (flutterEngineB == null) {
            tf5.c.e("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.", new Object[0]);
            return;
        }
        tf5.c.d("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "Forwarding onRequestPermissionsResult() to FlutterEngine:\nrequestCode: " + i16 + "\npermissions: " + Arrays.toString(strArr) + "\ngrantResults: " + Arrays.toString(iArr), new Object[0]);
        flutterEngineB.getActivityControlSurface().onRequestPermissionsResult(i16, strArr, iArr);
    }

    public void l() {
        tf5.c.c("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onResume. engineId:%d", Integer.valueOf(this.f372716a));
        n nVarI = n.i();
        FlutterView flutterView = this.f372719d;
        int i16 = this.f372716a;
        nVarI.getClass();
        tf5.c.c("WxaRouter.WxaRouter", "appIsResumed view:%d engineId:%d", Integer.valueOf(flutterView.hashCode()), Integer.valueOf(i16));
        FlutterEngine flutterEngineH = nVarI.h(i16);
        if (flutterEngineH == null) {
            tf5.c.b("WxaRouter.WxaRouter", "engine is nil", new Object[0]);
        } else {
            flutterEngineH.getLifecycleChannel().appIsResumed();
        }
        sf5.a aVar = (sf5.a) this.f372721f;
        aVar.getClass();
        n.i().k(aVar.f355725b, "onResumeView", aVar.a());
        a();
    }

    public void m() {
        FlutterEngine flutterEngineB;
        tf5.c.c("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onStart. engineId:%d", Integer.valueOf(this.f372716a));
        a();
        l lVar = this.f372718c;
        if (lVar.getCachedEngineId() != null || (flutterEngineB = b()) == null || flutterEngineB.getDartExecutor().isExecutingDart()) {
            return;
        }
        tf5.c.a("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "Executing Dart entrypoint: " + lVar.getDartEntrypointFunctionName() + ", and sending initial route: " + lVar.getInitialRoute(), new Object[0]);
        if (lVar.getInitialRoute() != null) {
            flutterEngineB.getNavigationChannel().setInitialRoute(lVar.getInitialRoute());
        }
        flutterEngineB.getDartExecutor().executeDartEntrypoint(new DartExecutor.DartEntrypoint(lVar.getAppBundlePath(), lVar.getDartEntrypointFunctionName()));
    }

    public void n() {
        tf5.c.c("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onStop. engineId:%d", Integer.valueOf(this.f372716a));
        b();
        a();
        n nVarI = n.i();
        FlutterView flutterView = this.f372719d;
        int i16 = this.f372716a;
        nVarI.getClass();
        tf5.c.c("WxaRouter.WxaRouter", "appIsPause view:%d engineId:%d", Integer.valueOf(flutterView.hashCode()), Integer.valueOf(i16));
        FlutterEngine flutterEngineH = nVarI.h(i16);
        if (flutterEngineH == null) {
            tf5.c.b("WxaRouter.WxaRouter", "engine is nil", new Object[0]);
        } else {
            flutterEngineH.getLifecycleChannel().appIsPaused();
        }
    }

    public void o(int i16) {
        a();
        FlutterEngine flutterEngineB = b();
        if (flutterEngineB == null) {
            tf5.c.e("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onTrimMemory() invoked before FlutterFragment was attached to an Activity.", new Object[0]);
        } else if (i16 == 10) {
            tf5.c.d("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "Forwarding onTrimMemory() to FlutterEngine. Level: " + i16, new Object[0]);
            flutterEngineB.getSystemChannel().sendMemoryPressureWarning();
        }
    }

    public void p() {
        a();
        FlutterEngine flutterEngineB = b();
        if (flutterEngineB == null) {
            tf5.c.e("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.", new Object[0]);
        } else {
            tf5.c.d("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "Forwarding onUserLeaveHint() to FlutterEngine.", new Object[0]);
            flutterEngineB.getActivityControlSurface().onUserLeaveHint();
        }
    }
}
