package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.luggage.sdk.config.AppBrandInitWindowConfig;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.AppBrandCloseReasonStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityAndroidMMKernelStartupCostStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityAndroidProcessStartCostStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityAndroidWebViewPreInitCostStruct;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.api.WeAppOpenDeclarePromptBundle;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import com.tencent.mm.plugin.appbrand.ee;
import com.tencent.mm.plugin.appbrand.event.StartActivityFromAppBrandEvent;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandShowToastEvent;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.appbrand.ui.wxa_container.AppBrandContainerFragmentActivity;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.plugin.setting.model.ShowMuteModeToastEvent;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.xweb.WebView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

@tw4.a(71)
/* loaded from: classes8.dex */
public class AppBrandUI extends AppBrandContainerFragmentActivity implements ue.n, com.tencent.mm.plugin.appbrand.platform.window.activity.c, tw4.c {
    public static final boolean X;
    public static final int[] Y;
    public static boolean Z;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public final com.tencent.mm.sdk.platformtools.q3 E;
    public final Runnable F;
    public final Runnable G;
    public final IListener H;
    public final IListener I;

    /* renamed from: J */
    public final IListener f84183J;
    public final yc1.f K;
    public final LayoutInflater[] L;
    public Resources M;
    public int N;
    public ha P;
    public ha Q;
    public int R;
    public String S;
    public com.tencent.mm.ui.widget.dialog.g0 T;
    public final Set U;
    public Boolean V;
    public final com.tencent.mm.plugin.appbrand.task.z0 W;
    private AppBrandRuntimeContainerWC mRuntimeContainer;

    /* renamed from: q */
    public final com.tencent.mm.plugin.appbrand.widget.input.a f84184q = new com.tencent.mm.plugin.appbrand.widget.input.a(this);

    /* renamed from: r */
    public final AppBrandUITranslucentWorkaroundDelegate f84185r = new AppBrandUITranslucentWorkaroundDelegate(this);

    /* renamed from: s */
    public final m8 f84186s;

    /* renamed from: t */
    public r11.h0 f84187t;

    /* renamed from: u */
    public boolean f84188u;

    /* renamed from: v */
    public boolean f84189v;

    /* renamed from: w */
    public Boolean f84190w;

    /* renamed from: x */
    public Configuration f84191x;

    /* renamed from: y */
    public boolean f84192y;

    /* renamed from: z */
    public boolean f84193z;

    /* renamed from: com.tencent.mm.plugin.appbrand.ui.AppBrandUI$1 */
    public class AnonymousClass1 extends IListener<ShowMuteModeToastEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1057688110;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = ((ShowMuteModeToastEvent) iEvent).f150678g;
            AppBrandUI appBrandUI = AppBrandUI.this;
            if (i16 == 1) {
                int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(appBrandUI);
                b4Var.f198353c = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lxa);
                b4Var.b(R.raw.icons_outlined_volume_mute);
                b4Var.c();
                return false;
            }
            if (i16 == 2) {
                int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(appBrandUI);
                b4Var2.f198353c = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lx2);
                b4Var2.b(R.raw.check_mark_regular);
                b4Var2.c();
                return false;
            }
            if (i16 != 3) {
                return false;
            }
            h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
            AppBrandUI appBrandUI2 = AppBrandUI.this;
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lx1);
            String strA = po4.a.a();
            ((g70.f) iVar).getClass();
            RequestFloatWindowPermissionDialog.I6(appBrandUI2, 38, string, null, false, true, strA);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.ui.AppBrandUI$2 */
    public class AnonymousClass2 extends IListener<AppBrandShowToastEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -889553299;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            AppBrandShowToastEvent appBrandShowToastEvent = (AppBrandShowToastEvent) iEvent;
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(AppBrandUI.this);
            b4Var.f198353c = appBrandShowToastEvent.f73955h;
            b4Var.b(appBrandShowToastEvent.f73954g);
            b4Var.c();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.ui.AppBrandUI$3 */
    public class AnonymousClass3 extends IListener<StartActivityFromAppBrandEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 714958866;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            StartActivityFromAppBrandEvent startActivityFromAppBrandEvent = (StartActivityFromAppBrandEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "startActivityFromAppBrandUI", null);
            Intent intent = startActivityFromAppBrandEvent.f73594g;
            if (Build.VERSION.SDK_INT >= 26) {
                intent.removeFlags(268435456);
            } else {
                intent.setFlags(intent.getFlags() & (-268435457));
            }
            startActivityFromAppBrandEvent.f73595h = true;
            intent.setExtrasClassLoader(AppBrandUI.class.getClassLoader());
            AppBrandUI appBrandUI = AppBrandUI.this;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(appBrandUI, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandUI$3", "callback", "(Lcom/tencent/mm/plugin/appbrand/event/StartActivityFromAppBrandEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            appBrandUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(appBrandUI, "com/tencent/mm/plugin/appbrand/ui/AppBrandUI$3", "callback", "(Lcom/tencent/mm/plugin/appbrand/event/StartActivityFromAppBrandEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.ui.AppBrandUI$9 */
    class AnonymousClass9 implements androidx.lifecycle.x {

        /* renamed from: d */
        public final /* synthetic */ AppBrandInitConfigWC f84202d;

        /* renamed from: e */
        public final /* synthetic */ AppBrandStatObject f84203e;

        public AnonymousClass9(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
            appBrandInitConfigWC = appBrandInitConfigWC;
            appBrandStatObject = appBrandStatObject;
        }

        @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
        public void onPaused() {
            AppBrandUI.this.getLifecycle().c(this);
        }

        @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
        public void onResumed() {
            AppBrandInitConfigWC appBrandInitConfigWC = appBrandInitConfigWC;
            AppBrandStatObject appBrandStatObject = appBrandStatObject;
            AppBrandUI appBrandUI = AppBrandUI.this;
            appBrandUI.k7(appBrandInitConfigWC, appBrandStatObject);
            appBrandUI.getLifecycle().c(this);
        }
    }

    static {
        X = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_move_task_to_back_android12_workaround, 1) == 1;
        ee.f73589d = 1 == ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_rm_event_refer_from_native_page, 0);
        ee.f73590e = 1 == ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_use_new_scene_from_native_page, 0);
        Y = new int[]{0, 11, 6, 8};
        Z = false;
    }

    public AppBrandUI() {
        this.f84186s = (!X || Build.VERSION.SDK_INT < 31 || mt4.d.a()) ? null : new m8();
        boolean z16 = false;
        this.f84188u = false;
        this.f84189v = false;
        this.f84190w = null;
        this.f84191x = null;
        this.f84192y = false;
        this.f84193z = false;
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.F = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandUI$$a
            @Override // java.lang.Runnable
            public final void run() {
                boolean z17 = AppBrandUI.X;
                AppBrandUI appBrandUI = this.f84194d;
                appBrandUI.getClass();
                com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(appBrandUI, "onEnterAnimationCompleteEventCompensation");
                appBrandUI.s7();
            }
        };
        this.G = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandUI$$b
            @Override // java.lang.Runnable
            public final void run() {
                boolean z17 = AppBrandUI.X;
                AppBrandUI appBrandUI = this.f84195d;
                appBrandUI.getClass();
                nh5.a.f(Looper.getMainLooper(), Looper.myLooper());
                appBrandUI.e7();
            }
        };
        this.H = new IListener<ShowMuteModeToastEvent>(this) { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandUI.1
            public AnonymousClass1(final androidx.lifecycle.y this) {
                super(this);
                this.__eventId = -1057688110;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = ((ShowMuteModeToastEvent) iEvent).f150678g;
                AppBrandUI appBrandUI = AppBrandUI.this;
                if (i16 == 1) {
                    int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                    com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(appBrandUI);
                    b4Var.f198353c = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lxa);
                    b4Var.b(R.raw.icons_outlined_volume_mute);
                    b4Var.c();
                    return false;
                }
                if (i16 == 2) {
                    int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                    com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(appBrandUI);
                    b4Var2.f198353c = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lx2);
                    b4Var2.b(R.raw.check_mark_regular);
                    b4Var2.c();
                    return false;
                }
                if (i16 != 3) {
                    return false;
                }
                h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
                AppBrandUI appBrandUI2 = AppBrandUI.this;
                String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lx1);
                String strA = po4.a.a();
                ((g70.f) iVar).getClass();
                RequestFloatWindowPermissionDialog.I6(appBrandUI2, 38, string, null, false, true, strA);
                return false;
            }
        };
        this.I = new IListener<AppBrandShowToastEvent>(this) { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandUI.2
            public AnonymousClass2(final androidx.lifecycle.y this) {
                super(this);
                this.__eventId = -889553299;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AppBrandShowToastEvent appBrandShowToastEvent = (AppBrandShowToastEvent) iEvent;
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(AppBrandUI.this);
                b4Var.f198353c = appBrandShowToastEvent.f73955h;
                b4Var.b(appBrandShowToastEvent.f73954g);
                b4Var.c();
                return false;
            }
        };
        this.f84183J = new IListener<StartActivityFromAppBrandEvent>(this) { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandUI.3
            public AnonymousClass3(final androidx.lifecycle.y this) {
                super(this);
                this.__eventId = 714958866;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StartActivityFromAppBrandEvent startActivityFromAppBrandEvent = (StartActivityFromAppBrandEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "startActivityFromAppBrandUI", null);
                Intent intent = startActivityFromAppBrandEvent.f73594g;
                if (Build.VERSION.SDK_INT >= 26) {
                    intent.removeFlags(268435456);
                } else {
                    intent.setFlags(intent.getFlags() & (-268435457));
                }
                startActivityFromAppBrandEvent.f73595h = true;
                intent.setExtrasClassLoader(AppBrandUI.class.getClassLoader());
                AppBrandUI appBrandUI = AppBrandUI.this;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(appBrandUI, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandUI$3", "callback", "(Lcom/tencent/mm/plugin/appbrand/event/StartActivityFromAppBrandEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                appBrandUI.startActivity((Intent) arrayList.get(0));
                ie0.a.f(appBrandUI, "com/tencent/mm/plugin/appbrand/ui/AppBrandUI$3", "callback", "(Lcom/tencent/mm/plugin/appbrand/event/StartActivityFromAppBrandEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return true;
            }
        };
        this.K = new d8(this);
        this.L = new LayoutInflater[]{null};
        this.T = null;
        this.U = new HashSet();
        this.W = new a8(this);
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int length = stackTrace.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i16];
            if ("android.app.Instrumentation".equals(stackTraceElement.getClassName()) && "newActivity".equals(stackTraceElement.getMethodName())) {
                z16 = true;
                break;
            }
            i16++;
        }
        if (z16) {
            com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, "<init>");
            AtomicBoolean atomicBoolean = com.tencent.mm.plugin.appbrand.app.l0.f70817h;
            if (!atomicBoolean.get()) {
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                if (context instanceof Application) {
                    ((Application) context).registerActivityLifecycleCallbacks(com.tencent.mm.plugin.appbrand.app.l0.f70818i);
                    atomicBoolean.set(true);
                }
            }
            com.tencent.mm.plugin.appbrand.app.l0 l0Var = com.tencent.mm.plugin.appbrand.app.l0.f70818i;
            if (((HashSet) l0Var.f70821f).add(this)) {
                l0Var.f70819d.incrementAndGet();
            }
            this.f84190w = Boolean.valueOf(!com.tencent.mm.plugin.appbrand.app.i0.f70786c);
        }
    }

    public static void X6(AppBrandUI appBrandUI) {
        AppBrandRuntime activeRuntime = appBrandUI.mRuntimeContainer.getActiveRuntime();
        if (activeRuntime != null) {
            activeRuntime.M.f341413a.t(r11.u.ON_SYSTEM_SCREEN_OFF, null);
        }
    }

    public static Configuration g7(Activity activity) {
        Resources resources;
        if (activity instanceof MMFragmentActivity) {
            return ((MMFragmentActivity) activity).getOriginalResources().getConfiguration();
        }
        if (activity instanceof MMBaseActivity) {
            return ((MMBaseActivity) activity).getOriginalResources().getConfiguration();
        }
        try {
            resources = activity.getResources();
        } catch (NullPointerException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "getIntrinsicActivityConfiguration(%s) getResources npe %s", activity, e16);
            resources = null;
        }
        if (resources == null) {
            resources = com.tencent.mm.sdk.platformtools.a3.f181964e;
        }
        return resources.getConfiguration();
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher
    public boolean N6() {
        return com.tencent.mm.minigame.r.f65076i;
    }

    public final void W6() {
        getIntent().removeExtra("android.view.autofill.extra.RESTORE_SESSION_TOKEN");
        super.finishAndRemoveTask();
    }

    public final void b7(AppBrandStatObject appBrandStatObject) {
        if (appBrandStatObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "adjustWindowFlag, statObj is null", null);
            return;
        }
        if (1225 == appBrandStatObject.f82713f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WMPFVoip.WmpfVoipWindowFlags", "add, activity: " + this, null);
            Window window = getWindow();
            if (window != null) {
                window.addFlags(6815744);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WMPFVoip.WmpfVoipWindowFlags", "clear, activity: " + this, null);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.clearFlags(6815744);
        }
    }

    public final void c7() {
        yc1.f fVar = this.K;
        if (fVar != null) {
            this.f85093o.remove(fVar);
        }
        this.E.removeCallbacks(this.F);
    }

    public final void d7() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
        int stackSize = appBrandRuntimeContainerWC == null ? -1 : appBrandRuntimeContainerWC.getStackSize();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "%s.closeIfNoActiveRuntimes %d,", getLocalClassName(), Integer.valueOf(stackSize));
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC2 = this.mRuntimeContainer;
        if (appBrandRuntimeContainerWC2 instanceof AppBrandRuntimeContainerWC) {
            appBrandRuntimeContainerWC2.T();
        } else if (stackSize <= 0) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AppBrandRuntime activeRuntime;
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
        if (appBrandRuntimeContainerWC != null && (activeRuntime = appBrandRuntimeContainerWC.getActiveRuntime()) != null) {
            Set<com.tencent.mm.plugin.appbrand.ec> set = (Set) activeRuntime.J1.get(keyEvent.getKeyCode());
            boolean zA = false;
            if (set != null) {
                for (com.tencent.mm.plugin.appbrand.ec ecVar : set) {
                    int i16 = ecVar.f73587b;
                    if (i16 == -1 || i16 == keyEvent.getAction()) {
                        zA |= ecVar.a(keyEvent);
                    }
                }
            }
            if (zA) {
                return true;
            }
        }
        keyEvent.getKeyCode();
        keyEvent.getAction();
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // tw4.c
    public final void e2() {
        this.f84185r.f84216e = true;
    }

    public void e7() {
        AppBrandRuntime activeRuntime;
        if (!com.tencent.mm.plugin.appbrand.utils.s4.a()) {
            this.E.post(this.G);
            return;
        }
        int i16 = c8.f84396b[getLifecycle().b().ordinal()];
        if (i16 == 1 || i16 == 2) {
            if (this.C) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandUI", "forceMoveTaskToBack, hash:%d, name:%s, state:%s, skip.", Integer.valueOf(hashCode()), getLocalClassName(), getLifecycle().b());
            return;
        }
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
        if (appBrandRuntimeContainerWC == null || (activeRuntime = appBrandRuntimeContainerWC.getActiveRuntime()) == null || activeRuntime.q0() || activeRuntime.R) {
            finish();
            return;
        }
        int i17 = activeRuntime instanceof com.tencent.mm.plugin.appbrand.k6 ? ((com.tencent.mm.plugin.appbrand.k6) activeRuntime).H1().f82713f : 0;
        if (i17 == 1225) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandUI", "forceMoveTaskToBack, hash:%d, name:%s, appId:%s, scene:%d, skip.", Integer.valueOf(hashCode()), getLocalClassName(), activeRuntime.f70470m, Integer.valueOf(i17));
            return;
        }
        if (x7(false)) {
            activeRuntime.M.f341413a.t(r11.u.ON_CONTAINER_FORCED_MOVE_TO_BACK, null);
            com.tencent.mm.plugin.appbrand.xb xbVar = activeRuntime.f70464e;
            if (xbVar == null || xbVar.getActiveRuntime() != activeRuntime) {
                return;
            }
            activeRuntime.K();
        }
    }

    public final AppBrandInitConfigWC f7() {
        try {
            return (AppBrandInitConfigWC) v7(getIntent()).first;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        String str;
        AppBrandLaunchReferrer appBrandLaunchReferrer;
        int i16;
        if (isFinishing() || isDestroyed()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandUI$$c
            @Override // java.lang.Runnable
            public final void run() {
                boolean z16 = AppBrandUI.X;
                AppBrandUI appBrandUI = this.f84196d;
                appBrandUI.getClass();
                try {
                    AppBrandRuntimeContainerWC.B.delete(appBrandUI.hashCode());
                } catch (Exception unused) {
                }
            }
        });
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
        AppBrandInitConfigWC appBrandInitConfigWC = null;
        com.tencent.mm.plugin.appbrand.k6 k6Var = appBrandRuntimeContainerWC == null ? null : (com.tencent.mm.plugin.appbrand.k6) appBrandRuntimeContainerWC.getActiveRuntime();
        boolean z16 = false;
        if (k6Var != null) {
            com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = k6Var.f79175w2;
            yd1.h hVar = j0Var.f85929e;
            hVar.d(hVar.h(), 0, 100L);
            if (j0Var.e().c()) {
                if (j0Var.p()) {
                    j0Var.f85926b = false;
                    j0Var.f85927c = false;
                }
                if (j0Var.f85925a.f70493y != null) {
                    j0Var.l();
                }
            }
        }
        com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, "finish");
        u9.c(this);
        try {
            try {
                try {
                    AppBrandRuntimeContainerWC appBrandRuntimeContainerWC2 = this.mRuntimeContainer;
                    if (appBrandRuntimeContainerWC2 != null) {
                        try {
                            AppBrandInitConfigWC appBrandInitConfigWC2 = (AppBrandInitConfigWC) ((ge.n) appBrandRuntimeContainerWC2.getActiveRuntime()).a0();
                            if (appBrandInitConfigWC2 != null && (appBrandLaunchReferrer = appBrandInitConfigWC2.D) != null && !this.A && (8 == (i16 = appBrandLaunchReferrer.f72894d) || 4 == i16)) {
                                if (m8.b(getIntent(), this) || this.C) {
                                    m8 m8Var = this.f84186s;
                                    if (m8Var != null) {
                                        if ((!(this instanceof AppBrandPluginUI) && m8Var.a(this, appBrandInitConfigWC2)) ? AppBrandUIMoveTaskToBackStubUI.f84208h.b(this, w9.f85081f) : false) {
                                            z16 = true;
                                        }
                                    }
                                } else {
                                    try {
                                        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
                                        if (launchIntentForPackage != null) {
                                            launchIntentForPackage.addFlags(268435456);
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add(launchIntentForPackage);
                                            Collections.reverse(arrayList);
                                            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandUI", "finish", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                            startActivity((Intent) arrayList.get(0));
                                            ie0.a.f(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandUI", "finish", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                        }
                                    } catch (Exception e16) {
                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "finish() try back to LauncherUI get exception %s", e16);
                                    }
                                }
                            }
                            appBrandInitConfigWC = appBrandInitConfigWC2;
                        } catch (Exception unused) {
                        }
                        this.mRuntimeContainer.b0();
                        this.mRuntimeContainer.d0(com.tencent.mm.plugin.appbrand.r5.Finish, this.C);
                    }
                } finally {
                    try {
                        a9.a(com.tencent.mm.sdk.platformtools.z9.f182649a, getClass().getCanonicalName());
                        String str2 = ((AppBrandInitConfigWC) v7(getIntent()).first).W1;
                        if (!TextUtils.isEmpty(str2)) {
                            a9.a(str2, getClass().getCanonicalName());
                        }
                    } catch (Exception unused2) {
                    }
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "finish e = %s", e17);
                a9.a(com.tencent.mm.sdk.platformtools.z9.f182649a, getClass().getCanonicalName());
                str = ((AppBrandInitConfigWC) v7(getIntent()).first).W1;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
            }
            if (z16) {
                try {
                    a9.a(com.tencent.mm.sdk.platformtools.z9.f182649a, getClass().getCanonicalName());
                    String str3 = ((AppBrandInitConfigWC) v7(getIntent()).first).W1;
                    if (TextUtils.isEmpty(str3)) {
                        return;
                    }
                    a9.a(str3, getClass().getCanonicalName());
                    return;
                } catch (Exception unused3) {
                    return;
                }
            }
            if (this.A) {
                getIntent().removeExtra("android.view.autofill.extra.RESTORE_SESSION_TOKEN");
                super.finish();
            } else {
                W6();
            }
            if (!this.B) {
                j7(appBrandInitConfigWC);
            }
            a9.a(com.tencent.mm.sdk.platformtools.z9.f182649a, getClass().getCanonicalName());
            str = ((AppBrandInitConfigWC) v7(getIntent()).first).W1;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            a9.a(str, getClass().getCanonicalName());
        } catch (Exception unused4) {
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ContentResolver getContentResolver() {
        return getApplicationContext() != null ? getApplicationContext().getContentResolver() : super.getContentResolver();
    }

    @Override // android.app.Activity
    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflaterP7;
        LayoutInflater[] layoutInflaterArr = this.L;
        LayoutInflater layoutInflater = layoutInflaterArr[0];
        if (layoutInflater != null) {
            return layoutInflater;
        }
        synchronized (layoutInflaterArr) {
            LayoutInflater[] layoutInflaterArr2 = this.L;
            layoutInflaterP7 = layoutInflaterArr2[0];
            if (layoutInflaterP7 == null) {
                layoutInflaterP7 = p7();
                layoutInflaterArr2[0] = layoutInflaterP7;
            }
        }
        return layoutInflaterP7;
    }

    @Override // android.app.Activity
    public final String getLocalClassName() {
        if (getComponentName() != null) {
            return super.getLocalClassName();
        }
        String str = com.tencent.mm.sdk.platformtools.a3.f181961b;
        String name = getClass().getName();
        int length = str.length();
        return (name.startsWith(str) && name.length() > length && name.charAt(length) == '.') ? name.substring(length + 1) : name;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.M == null) {
            this.M = super.getResources();
        }
        return this.M;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.wxa_container.AppBrandContainerFragmentActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        LayoutInflater layoutInflaterP7;
        if (!"layout_inflater".equals(str)) {
            return super.getSystemService(str);
        }
        LayoutInflater[] layoutInflaterArr = this.L;
        LayoutInflater layoutInflater = layoutInflaterArr[0];
        if (layoutInflater != null) {
            return layoutInflater;
        }
        synchronized (layoutInflaterArr) {
            LayoutInflater[] layoutInflaterArr2 = this.L;
            layoutInflaterP7 = layoutInflaterArr2[0];
            if (layoutInflaterP7 == null) {
                layoutInflaterP7 = p7();
                layoutInflaterArr2[0] = layoutInflaterP7;
            }
        }
        return layoutInflaterP7;
    }

    public final com.tencent.mm.plugin.appbrand.xb h7() {
        return this.mRuntimeContainer;
    }

    public final void i7(WeAppOpenDeclarePromptBundle weAppOpenDeclarePromptBundle, String str, HalfScreenConfig halfScreenConfig) {
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
        AppBrandRuntime activeRuntime = appBrandRuntimeContainerWC != null ? appBrandRuntimeContainerWC.getActiveRuntime() : null;
        if (activeRuntime == null || !com.tencent.mm.sdk.platformtools.x8.D0(activeRuntime.f70470m, str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "handleDeclarePrompt: try dismiss last dialog, activeRuntime(%s) newAppId(%s)", activeRuntime, str);
            com.tencent.mm.ui.widget.dialog.g0 g0Var = this.T;
            if (g0Var != null) {
                g0Var.dismiss();
            }
        }
        if (weAppOpenDeclarePromptBundle == null) {
            Object[] objArr = new Object[1];
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "handleDeclarePrompt with null bundle: appid(%s) try dismiss last dialog", objArr);
            com.tencent.mm.ui.widget.dialog.g0 g0Var2 = this.T;
            if (g0Var2 != null) {
                g0Var2.dismiss();
                return;
            }
            return;
        }
        Object[] objArr2 = new Object[2];
        objArr2[0] = weAppOpenDeclarePromptBundle;
        if (str == null) {
            str = "";
        }
        objArr2[1] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "handleDeclarePrompt bundle:%s appid:%s", objArr2);
        com.tencent.mm.ui.widget.dialog.g0 g0Var3 = this.T;
        if (g0Var3 != null) {
            g0Var3.dismiss();
        }
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = weAppOpenDeclarePromptBundle.f70642f;
        aVar.f198335s = weAppOpenDeclarePromptBundle.f70643g;
        String string = weAppOpenDeclarePromptBundle.f70644h;
        if (TextUtils.isEmpty(string)) {
            string = getString(R.string.x1);
        }
        aVar.f198338v = string;
        aVar.E = new u7(this, weAppOpenDeclarePromptBundle, halfScreenConfig);
        aVar.A = weAppOpenDeclarePromptBundle.f70645i;
        aVar.G = new w7(this, weAppOpenDeclarePromptBundle, halfScreenConfig);
        com.tencent.mm.ui.widget.dialog.g0 g0Var4 = new com.tencent.mm.ui.widget.dialog.g0(this, R.style.wd);
        g0Var4.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var4.f198412r);
        }
        this.T = g0Var4;
        g0Var4.setOnShowListener(new x7(this, halfScreenConfig));
        g0Var4.show();
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return new b8(this, super.importUIComponents());
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public final void initActivityCloseAnimation() {
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public final void initActivityOpenAnimation(Intent intent) throws ClassNotFoundException {
        if (intent == null || intent.getComponent() == null || !intent.getComponent().equals(getComponentName())) {
            super.initActivityOpenAnimation(intent);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isCallSuperOnSaveInstanceState() {
        return true;
    }

    public void j7(AppBrandInitConfigWC appBrandInitConfigWC) {
        t8.INSTANCE.j(this, appBrandInitConfigWC);
    }

    public void k7(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        appBrandInitConfigWC.R1 = appBrandStatObject;
        if (com.tencent.mm.plugin.appbrand.utils.t.b(appBrandInitConfigWC.X1)) {
            overridePendingTransition(0, 0);
        } else {
            t8.INSTANCE.k(this, appBrandInitConfigWC);
        }
    }

    public final boolean l7() {
        return this.f84185r.f84216e;
    }

    public boolean m7() {
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public final boolean moveTaskToBack(boolean z16) {
        int i16;
        com.tencent.mm.plugin.appbrand.task.c1 c1Var = com.tencent.mm.plugin.appbrand.task.c1.f83801a;
        c1Var.a(this, String.format(Locale.ENGLISH, "moveTaskToBack(%b)", Boolean.valueOf(z16)));
        AppBrandInitConfigWC appBrandInitConfigWC = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "moveTaskToBack stack:" + Log.getStackTraceString(new Throwable()), null);
        u9.c(this);
        try {
            appBrandInitConfigWC = (AppBrandInitConfigWC) this.mRuntimeContainer.getActiveRuntime().a0();
        } catch (Exception unused) {
        }
        try {
            if (appBrandInitConfigWC != null) {
                try {
                    AppBrandLaunchReferrer appBrandLaunchReferrer = appBrandInitConfigWC.D;
                    if (appBrandLaunchReferrer != null && ((8 == (i16 = appBrandLaunchReferrer.f72894d) || 4 == i16) && !m8.b(getIntent(), this))) {
                        try {
                            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
                            if (launchIntentForPackage != null) {
                                launchIntentForPackage.addFlags(268435456);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(launchIntentForPackage);
                                Collections.reverse(arrayList);
                                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandUI", "moveTaskToBack", "(Z)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                startActivity((Intent) arrayList.get(0));
                                ie0.a.f(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandUI", "moveTaskToBack", "(Z)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            }
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "moveTaskToBack() try back to LauncherUI get exception %s", e16);
                        }
                        boolean zMoveTaskToBack = super.moveTaskToBack(z16);
                        if (!isFinishing() && !this.B) {
                            j7(appBrandInitConfigWC);
                        }
                        return zMoveTaskToBack;
                    }
                } catch (NullPointerException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "moveTaskToBack() get exception %s, invoke finish()", e17);
                    finish();
                    if (!isFinishing() && !this.B && appBrandInitConfigWC != null) {
                        j7(appBrandInitConfigWC);
                    }
                    return true;
                }
            }
            if (appBrandInitConfigWC != null && com.tencent.mm.plugin.appbrand.appusage.d.f72001a.a(this, appBrandInitConfigWC)) {
                if (!isFinishing() && !this.B) {
                    j7(appBrandInitConfigWC);
                }
                return true;
            }
            m8 m8Var = this.f84186s;
            if (m8Var != null) {
                if (m8Var.a(this, appBrandInitConfigWC) ? AppBrandUIMoveTaskToBackStubUI.f84208h.b(this, w9.f85080e) : false) {
                    c1Var.a(this, "moveTaskToBack use android12 workaround");
                    if (!isFinishing() && !this.B && appBrandInitConfigWC != null) {
                        j7(appBrandInitConfigWC);
                    }
                    return true;
                }
            }
            boolean zMoveTaskToBack2 = super.moveTaskToBack(z16);
            if (!isFinishing() && !this.B && appBrandInitConfigWC != null) {
                j7(appBrandInitConfigWC);
            }
            return zMoveTaskToBack2;
        } catch (Throwable th6) {
            if (!isFinishing() && !this.B && appBrandInitConfigWC != null) {
                j7(appBrandInitConfigWC);
            }
            throw th6;
        }
    }

    public boolean n7(AppBrandRuntime appBrandRuntime) {
        if (appBrandRuntime instanceof com.tencent.mm.plugin.appbrand.k6) {
            return h21.e3.DISABLED == ((com.tencent.mm.plugin.appbrand.k6) appBrandRuntime).a0().l();
        }
        return false;
    }

    public ha o7(boolean z16) {
        if (z16) {
            if (this.P == null) {
                this.P = new ha(this);
            }
            return this.P;
        }
        if (this.Q == null) {
            this.Q = new ha(getApplicationContext(), this.N);
        }
        return this.Q;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        ue.h.a(this).g(i16, i17, intent);
        if (intent != null && "jsapi_pay_onActivityResult".equals(intent.getStringExtra("key_jsapi_pay_onActivityResult")) && i17 == 5) {
            tw4.e1.D(this, intent.getStringExtra("key_jsapi_pay_err_msg"), "", intent.getStringExtra("key_jsapi_pay_err_dialog_confirm"), false, new z7(this));
        }
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, "onBackPressed");
        super.onBackPressed();
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0050  */
    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onConfigurationChanged(android.content.res.Configuration r7) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ui.AppBrandUI.onConfigurationChanged(android.content.res.Configuration):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.wxa_container.AppBrandContainerFragmentActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        r93.c cVarDa;
        boolean z16;
        String str;
        try {
            String stringExtra = getIntent().getStringExtra("key_app_id");
            this.S = stringExtra;
            jc1.l.d(stringExtra, getIntent().getBooleanExtra("key_remote_debug", false));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "appId: %s start", this.S);
            this.R = jc1.l.f(this.S, "public:prepare", "\u8d44\u6e90\u51c6\u5907");
            jc1.l.i(this.S, "public:prepare", "(\u5b89\u5353)Activity\u521d\u59cb\u5316");
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            com.tencent.mm.plugin.appbrand.task.c1 c1Var = com.tencent.mm.plugin.appbrand.task.c1.f83801a;
            Locale locale = Locale.ENGLISH;
            Object[] objArr = new Object[1];
            objArr[0] = bundle == null ? "null" : Integer.valueOf(bundle.hashCode());
            c1Var.a(this, String.format(locale, "onCreate(%s)", objArr));
            com.tencent.mm.plugin.appbrand.app.h0 h0Var = com.tencent.mm.plugin.appbrand.app.i0.f70784a;
            h0Var.f70769b.put(hashCode(), 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessProfileInit[applaunch][PreloadProfile][preload]", "setSkipMiscPreload %b", Boolean.TRUE);
            com.tencent.mm.plugin.appbrand.app.i0.f70785b = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessProfileInit[applaunch][PreloadProfile][preload]", "alive activity count %d", Integer.valueOf(h0Var.f70769b.size()));
            if (com.tencent.mm.sdk.platformtools.c2.c(getIntent(), "key_disable_animation", false) || mt4.d.a()) {
                setTheme(ia.a(false));
            } else {
                setTheme(ia.a(w7()));
            }
            if (!DebuggerShell.f73159d) {
                com.tencent.mm.sdk.platformtools.b.c();
            }
            try {
                AppBrandRuntimeContainerWC.B.put(hashCode(), getTaskId());
            } catch (Exception unused) {
            }
            try {
                je.g.b("[AppBrandUILifeCycleSpeedProfile] AppBrandUI.super.onCreate", new f8(this, bundle));
                if (bundle != null && bundle.containsKey("com.tencent.mm.plugin.appbrand.ui.AppBrandUI.SAVED_INSTANCE_STATE_KEY_OVERRIDE_INTENT")) {
                    try {
                        Intent intent = (Intent) bundle.getParcelable("com.tencent.mm.plugin.appbrand.ui.AppBrandUI.SAVED_INSTANCE_STATE_KEY_OVERRIDE_INTENT");
                        if (intent != null) {
                            if (!w7()) {
                                str = "!runInStandaloneTask";
                                z16 = false;
                            } else if (getIntent() == null) {
                                str = "NULL==getIntent()";
                                z16 = true;
                            } else {
                                z16 = ((AppBrandInitConfigWC) v7(intent).first).I > ((AppBrandInitConfigWC) v7(getIntent()).first).I;
                                str = "override.clickTimestamp() > original.clickTimestamp()";
                            }
                            if (z16) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "onCreate %d, overrideIntent is applied, reason:%s", Integer.valueOf(hashCode()), str);
                                setIntent(intent);
                            }
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "onCreate %d, try use overrideIntent, exception:%s", Integer.valueOf(hashCode()), e16);
                    }
                }
                if (getIntent() == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "onCreate %d, null intent", Integer.valueOf(hashCode()));
                    finish();
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "[AppBrandUILifeCycleSpeedProfile] onCreate %d, intent.flags = %d, super.onCreate() cost %dms", Integer.valueOf(hashCode()), Integer.valueOf(getIntent().getFlags()), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                this.f84188u = true;
                je.g.b("[AppBrandUILifeCycleSpeedProfile] onCreate stuffs " + getLocalClassName(), new h8(this));
                View view = this.f85090i;
                if (view instanceof yc1.e) {
                    ((yc1.e) view).setRuntimeContainer(this.mRuntimeContainer);
                }
                u9.b(this);
                if (fa1.b.f227593b) {
                    View decorView = getWindow().getDecorView();
                    if ((decorView instanceof ViewGroup) && ((ViewGroup) decorView).getChildCount() > 0 && (cVarDa = ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).da(this)) != null) {
                        ((MultiTaskUIC) cVarDa).E3(this.f85090i, new e8(this), true);
                    }
                }
                r7(getIntent(), "onCreate");
                m8 m8Var = this.f84186s;
                if (m8Var != null) {
                    m8Var.c(this, getIntent());
                }
                getLifecycle().a(this.f84185r);
                com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) this.mRuntimeContainer.getActiveRuntime();
                if (k6Var != null) {
                    com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = k6Var.f79175w2;
                    j0Var.f85929e.reset();
                    j0Var.s(100L);
                    if (j0Var.e().c() && j0Var.p()) {
                        j0Var.f85926b = true;
                        Object parent = j0Var.f85925a.f70478r.getParent();
                        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
                        View view2 = (View) parent;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(4);
                        Collections.reverse(arrayList);
                        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger", "onActivityCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger", "onActivityCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
                AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
                String str2 = (appBrandRuntimeContainerWC == null || appBrandRuntimeContainerWC.getActiveRuntime() == null) ? "" : ((ge.n) this.mRuntimeContainer.getActiveRuntime()).f70470m;
                kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.AppBrandUI);
                aVar.sd(this, qq1.a.MiniProgram);
                aVar.Wd(this, "wa_appid", str2);
                oc0.t tVar = (oc0.t) bv4.n0.c(oc0.t.class);
                ((nc0.y) tVar).getClass();
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (vs4.c.a()) {
                    com.tencent.mm.plugin.appbrand.t9.c(new i8(this, tVar));
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandUI", th6, "%s.onCreate", getLocalClassName());
                try {
                    Field declaredField = Activity.class.getDeclaredField("mCalled");
                    declaredField.setAccessible(true);
                    if (!((Boolean) declaredField.get(this)).booleanValue()) {
                        super.onCreate(bundle);
                    }
                } catch (Exception unused2) {
                }
                finish();
            }
        } catch (BadParcelableException | IllegalStateException e17) {
            try {
                super.onCreate(bundle);
            } catch (Exception unused3) {
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "appId: %s onCreate exception:%s finish", this.S, e17);
            finish();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.wxa_container.AppBrandContainerFragmentActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        Activity activity = this.f84184q.f86016a;
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        activity.getWindow().setSoftInputMode(16);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.wxa_container.AppBrandContainerFragmentActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.plugin.appbrand.report.model.t0 t0Var;
        long jLongValue;
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC;
        com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, "onDestroy");
        try {
            AppBrandRuntimeContainerWC.B.delete(hashCode());
        } catch (Exception unused) {
        }
        com.tencent.mm.plugin.appbrand.app.h0.a(com.tencent.mm.plugin.appbrand.app.i0.f70784a, this);
        u9.c(this);
        x9 x9Var = AppBrandUIMoveTaskToBackStubUI.f84208h;
        int iHashCode = hashCode();
        Bitmap bitmap = (Bitmap) com.tencent.mm.plugin.appbrand.utils.h1.a(AppBrandUIMoveTaskToBackStubUI.f84209i, iHashCode);
        if (bitmap != null) {
            bitmap.recycle();
        }
        AppBrandUIMoveTaskToBackStubUI.f84210m.remove(iHashCode);
        c7();
        if (!this.f84192y && !isChangingConfigurations() && (appBrandRuntimeContainerWC = this.mRuntimeContainer) != null) {
            appBrandRuntimeContainerWC.d0(com.tencent.mm.plugin.appbrand.r5.OnDestroy, this.C);
        }
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC2 = this.mRuntimeContainer;
        if (appBrandRuntimeContainerWC2 != null) {
            LinkedList linkedList = appBrandRuntimeContainerWC2.f70514r;
            Iterator it = new LinkedList(linkedList).iterator();
            while (it.hasNext()) {
                ge.n nVar = (ge.n) it.next();
                if ((nVar instanceof com.tencent.mm.plugin.appbrand.k6) && (t0Var = ((com.tencent.mm.plugin.appbrand.k6) nVar).B2) != null) {
                    AppBrandCloseReasonStruct appBrandCloseReasonStruct = new AppBrandCloseReasonStruct();
                    Long l16 = t0Var.f83015a;
                    appBrandCloseReasonStruct.f52463e = l16 != null ? l16.longValue() : -1L;
                    appBrandCloseReasonStruct.f52462d = appBrandCloseReasonStruct.b("appId", t0Var.f83016b, true);
                    appBrandCloseReasonStruct.f52466h = appBrandCloseReasonStruct.b("flags", com.tencent.mm.plugin.appbrand.report.quality.b.f83064a.a(), true);
                    appBrandCloseReasonStruct.f52465g = 1L;
                    appBrandCloseReasonStruct.f52467i = appBrandCloseReasonStruct.b("sessionId", t0Var.f83017c, true);
                    if (t0Var.f83018d == null) {
                        jLongValue = 0;
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Long l17 = t0Var.f83018d;
                        kotlin.jvm.internal.o.d(l17);
                        jLongValue = jCurrentTimeMillis - l17.longValue();
                    }
                    appBrandCloseReasonStruct.f52464f = jLongValue;
                    appBrandCloseReasonStruct.n();
                    appBrandCloseReasonStruct.k();
                }
            }
            LinkedList linkedList2 = new LinkedList();
            linkedList2.addAll(linkedList);
            linkedList2.addAll(appBrandRuntimeContainerWC2.f70515s.values());
            appBrandRuntimeContainerWC2.D(null);
            Iterator it5 = linkedList2.iterator();
            while (it5.hasNext()) {
                AppBrandRuntime appBrandRuntime = (AppBrandRuntime) it5.next();
                appBrandRuntime.f70469l1 = false;
                appBrandRuntimeContainerWC2.n(appBrandRuntime);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "cleanup", null);
            appBrandRuntimeContainerWC2.L();
            Context context = appBrandRuntimeContainerWC2.f82549d;
            if (context instanceof y6) {
                ((y6) context).setBaseContext(com.tencent.mm.sdk.platformtools.a3.f181960a);
            }
            appBrandRuntimeContainerWC2.y(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        r11.h0 h0Var = this.f84187t;
        if (h0Var != null) {
            try {
                com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(h0Var.f341417a);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseAppBrandUIHomePressReceiver", "unregister screen off receiver e = " + e16, null);
            }
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.T;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        super.onDestroy();
        View view = this.f85090i;
        if (view != null) {
            ((ViewGroup) view).removeAllViews();
        }
        s35.m mVarC = s35.m.c(this);
        if (mVarC != null) {
            mVarC.a();
        }
        ue.h.b(this);
        mt4.a.b(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onEnterAnimationComplete() {
        com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, "onEnterAnimationComplete");
        v8 v8Var = (v8) d05.z.f207384a.a(this).a(v8.class);
        com.tencent.mm.sdk.platformtools.q3 q3Var = v8Var.f85057f;
        Runnable runnable = v8Var.f85058g;
        q3Var.removeCallbacks(runnable);
        ((u8) runnable).run();
        c7();
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
        if (appBrandRuntimeContainerWC != null && appBrandRuntimeContainerWC.getStackSize() == 1) {
            ((com.tencent.mm.plugin.appbrand.k6) appBrandRuntimeContainerWC.getActiveRuntime()).B2();
        }
        ArraySet arraySet = AppBrandUIMoveTaskToBackStubUI.f84211n;
        Iterator it = arraySet.iterator();
        while (it.hasNext()) {
            ((AppBrandUIMoveTaskToBackStubUI) it.next()).K6();
        }
        arraySet.clear();
        s7();
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "onNewIntent %s, %d, isFinishing:%b", intent, Integer.valueOf(hashCode()), Boolean.valueOf(isFinishing()));
        com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, "onNewIntent");
        com.tencent.mm.plugin.appbrand.app.h0 h0Var = com.tencent.mm.plugin.appbrand.app.i0.f70784a;
        h0Var.f70769b.put(hashCode(), 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessProfileInit[applaunch][PreloadProfile][preload]", "setSkipMiscPreload %b", Boolean.TRUE);
        com.tencent.mm.plugin.appbrand.app.i0.f70785b = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessProfileInit[applaunch][PreloadProfile][preload]", "alive activity count %d", Integer.valueOf(h0Var.f70769b.size()));
        if (isFinishing() || isDestroyed() || intent == null) {
            return;
        }
        this.f84189v = true;
        if (intent.getBooleanExtra("key_appbrand_bring_ui_to_front", false)) {
            d7();
            return;
        }
        u9.b(this);
        if (intent.getParcelableExtra("key_appbrand_init_config") != null) {
            try {
                super.onNewIntent(intent);
                tw4.f.b(this);
                r7(intent, "onNewIntent");
                m8 m8Var = this.f84186s;
                if (m8Var != null) {
                    m8Var.c(this, intent);
                    return;
                }
                return;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandUI", th6, "%s.onNewIntent", getLocalClassName());
                d7();
                return;
            }
        }
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
        AppBrandRuntime activeRuntime = appBrandRuntimeContainerWC == null ? null : appBrandRuntimeContainerWC.getActiveRuntime();
        if (activeRuntime != null) {
            Set setC = com.tencent.mm.plugin.appbrand.x0.f86864e.c(activeRuntime.f70470m);
            if (setC != null) {
                Iterator it = setC.iterator();
                if (it.hasNext()) {
                    s.e.a(it.next());
                    throw null;
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, "onPause");
        c7();
        super.onPause();
        com.tencent.mm.sdk.platformtools.x3.h(new na(this, new y7(this)));
        this.f84188u = false;
        this.f84189v = false;
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
        appBrandRuntimeContainerWC.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "onPause tid = %d", Long.valueOf(Thread.currentThread().getId()));
        appBrandRuntimeContainerWC.R(new com.tencent.mm.plugin.appbrand.v4(appBrandRuntimeContainerWC));
        this.f84183J.dead();
        com.tencent.mm.plugin.appbrand.platform.window.activity.e0 e0VarB = com.tencent.mm.plugin.appbrand.platform.window.activity.e0.b(this);
        synchronized (e0VarB.f82488d) {
            com.tencent.mm.plugin.appbrand.utils.g4 g4Var = e0VarB.f82489e;
            if (g4Var != null) {
                g4Var.disable();
            }
        }
        AppBrandRuntime activeRuntime = this.mRuntimeContainer.getActiveRuntime();
        Map map = g11.j.f235055a;
        if ((activeRuntime instanceof com.tencent.mm.plugin.appbrand.k6) && activeRuntime.y0()) {
            com.tencent.mm.plugin.appbrand.ad.jsapi.k kVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.k();
            kVar.f70595i = "launch";
            kVar.x((com.tencent.mm.plugin.appbrand.service.c0) ((com.tencent.mm.plugin.appbrand.k6) activeRuntime).f70473p);
        }
        AppBrandRuntimeWCAccessible.isGame(this.mRuntimeContainer.getActiveRuntime());
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        Iterator it = this.mRuntimeContainer.f70514r.iterator();
        while (it.hasNext()) {
            ib1.e1.d(((AppBrandRuntime) it.next()).f70470m, i16, strArr, iArr, false);
        }
        ue.h.a(this).h(i16, strArr, iArr);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, "onRestoreInstanceState");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        com.tencent.mm.plugin.appbrand.task.c1 c1Var = com.tencent.mm.plugin.appbrand.task.c1.f83801a;
        c1Var.a(this, "onResume");
        try {
            je.g.b("[AppBrandUILifeCycleSpeedProfile] AppBrandUI.super.onResume()", new Runnable() { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandUI$$e
                @Override // java.lang.Runnable
                public final void run() {
                    super/*com.tencent.mm.ui.MMFragmentActivity*/.onResume();
                }
            });
            this.E.removeCallbacks(this.G);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "onResume %d", Integer.valueOf(hashCode()));
            int i16 = (!w7() || this.f84188u || this.f84189v) ? 0 : 2;
            com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) this.mRuntimeContainer.getActiveRuntime();
            if (k6Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "onResume, appId = %s, systemRecentsReason = %d", k6Var.f70470m, Integer.valueOf(i16));
                k6Var.a0().f28804u = i16;
            }
            this.f84189v = false;
            this.f84188u = false;
            this.D = false;
            this.mRuntimeContainer.I();
            this.f84183J.alive();
            com.tencent.mm.plugin.appbrand.platform.window.activity.e0.b(this).a(false);
            AppBrandRuntime activeRuntime = this.mRuntimeContainer.getActiveRuntime();
            Map map = g11.j.f235055a;
            if (activeRuntime instanceof com.tencent.mm.plugin.appbrand.k6) {
                com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) ((com.tencent.mm.plugin.appbrand.k6) activeRuntime).f70473p;
                if (activeRuntime.y0() && c0Var != null) {
                    com.tencent.mm.plugin.appbrand.ad.jsapi.m mVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.m();
                    mVar.f70599i = "launch";
                    mVar.x(c0Var);
                }
            }
            AppBrandRuntimeWCAccessible.isGame(this.mRuntimeContainer.getActiveRuntime());
            d7();
            c1Var.a(this, "onResumed");
        } catch (BadParcelableException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "onResume BadParcelableException occurs, just finish", null);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, "onSaveInstanceState");
        try {
            v7(getIntent());
            bundle.putParcelable("com.tencent.mm.plugin.appbrand.ui.AppBrandUI.SAVED_INSTANCE_STATE_KEY_OVERRIDE_INTENT", getIntent());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "onSaveInstanceState override intent is saved, instance:%d", Integer.valueOf(hashCode()));
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com.tencent.mm.plugin.appbrand.task.c1 c1Var = com.tencent.mm.plugin.appbrand.task.c1.f83801a;
        c1Var.a(this, "onStart");
        this.E.removeCallbacks(this.G);
        super.onStart();
        this.C = false;
        this.D = false;
        ArraySet arraySet = AppBrandUIMoveTaskToBackStubUI.f84211n;
        Iterator it = arraySet.iterator();
        while (it.hasNext()) {
            ((AppBrandUIMoveTaskToBackStubUI) it.next()).K6();
        }
        arraySet.clear();
        try {
            AppBrandRuntimeContainerWC.B.put(hashCode(), getTaskId());
        } catch (Exception unused) {
        }
        d7();
        this.H.alive();
        this.I.alive();
        c1Var.a(this, "onStarted");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        com.tencent.mm.plugin.appbrand.k6 k6VarA;
        com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, "onStop");
        com.tencent.mm.plugin.appbrand.app.h0.a(com.tencent.mm.plugin.appbrand.app.i0.f70784a, this);
        super.onStop();
        this.C = true;
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
        AppBrandRuntime activeRuntime = appBrandRuntimeContainerWC.getActiveRuntime();
        if (activeRuntime != null && activeRuntime.o0() && !activeRuntime.R && !activeRuntime.q0()) {
            activeRuntime.c("reportContainerActivityStopped", new Object[0]);
            if (activeRuntime.k0() instanceof com.tencent.mm.plugin.appbrand.platform.window.activity.r0) {
                activeRuntime.M.f341413a.t(r11.u.ON_CONTAINER_ACTIVITY_STOPPED, null);
            }
        }
        ge.n nVar = (ge.n) appBrandRuntimeContainerWC.getActiveRuntime();
        if (nVar != null) {
            com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) nVar;
            s31.a aVar = s31.b.f351673a;
            if (aVar.b(k6Var) && (k6VarA = aVar.a(k6Var)) != null) {
                com.tencent.mm.plugin.appbrand.da daVar = k6VarA.f79177y2;
                daVar.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmbedHalfScreenWxaManager", "[onStop] mark down embedded wxa appid for re-show when host back to the front", null);
                daVar.b(k6Var);
            }
        }
        if (nVar != null && nVar.M != null) {
            long j16 = nVar.i0() == null ? 0L : (r1.f258275p * 1000) + 500;
            r11.f0 f0Var = nVar.M.f341413a;
            r11.u uVar = r11.u.CHECK_PROCESS_IMPORTANCE;
            if (j16 <= 0) {
                f0Var.t(uVar, null);
            } else {
                f0Var.f255857e.postDelayed(new r11.s(f0Var, uVar, null), j16);
            }
        }
        this.H.dead();
        this.I.dead();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        super.onWindowAttributesChanged(layoutParams);
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
        if (appBrandRuntimeContainerWC != null) {
            appBrandRuntimeContainerWC.f82550e.b(layoutParams);
            appBrandRuntimeContainerWC.X(layoutParams);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.wxa_container.AppBrandContainerFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, "onWindowFocusChanged:" + z16);
    }

    public LayoutInflater p7() {
        Context applicationContext = getApplicationContext();
        Object obj = u3.j.f369215a;
        LayoutInflater layoutInflater = (LayoutInflater) u3.f.b(applicationContext, LayoutInflater.class);
        Objects.requireNonNull(layoutInflater);
        return com.tencent.mm.ui.ad.a(layoutInflater, this);
    }

    public void q7(AppBrandRuntime appBrandRuntime) {
        if (fa1.b.f227592a && n7(appBrandRuntime)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "onRuntimeLoaded, appId:%s, disableEnterAnimation && !keepOpaque, convertActivityToTranslucent", appBrandRuntime.f70470m);
            tw4.f.c(this, null);
        }
    }

    @Override // tw4.c
    public final void r4() {
        this.f84185r.f84216e = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    public final void r7(Intent intent, String str) throws Throwable {
        String str2;
        ?? r17;
        int i16;
        jc1.b bVar;
        String str3 = "performLoadRuntime(%s) cost:%dms";
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        setIntent(intent);
        try {
            try {
                Pair pairV7 = v7(intent);
                final AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) pairV7.first;
                AppBrandStatObject appBrandStatObject = (AppBrandStatObject) pairV7.second;
                if (appBrandInitConfigWC != null && appBrandStatObject != null && appBrandInitConfigWC.D != null) {
                    intent.setExtrasClassLoader(getClassLoader());
                    b7(appBrandStatObject);
                    AppBrandInitWindowConfig appBrandInitWindowConfig = appBrandInitConfigWC.f28803t1;
                    if (appBrandInitWindowConfig != null && appBrandInitWindowConfig.f28818d) {
                        AppBrandContainerFragmentActivity.U6(this, appBrandInitWindowConfig.f28819e);
                    } else if (appBrandInitConfigWC.D1.f72940h) {
                        AppBrandContainerFragmentActivity.U6(this, getResources().getColor(R.color.an));
                    } else {
                        AppBrandContainerFragmentActivity.U6(this, getResources().getColor(R.color.b));
                    }
                    if (com.tencent.mm.plugin.appbrand.l.b(appBrandInitConfigWC.f72848d) == null) {
                        String str4 = appBrandInitConfigWC.f28808w;
                        String str5 = appBrandInitConfigWC.f72848d;
                        String str6 = appBrandInitConfigWC.f28810x;
                        str2 = appBrandInitConfigWC.f72849e;
                        com.tencent.mm.plugin.appbrand.report.quality.r0.b(str4, str5, str6, str2, String.valueOf(appBrandInitConfigWC.L), CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL, appBrandInitConfigWC.k());
                        com.tencent.mm.plugin.appbrand.y5.a(1, appBrandInitConfigWC);
                    }
                    appBrandInitConfigWC.R1 = appBrandStatObject;
                    try {
                        com.tencent.mm.plugin.appbrand.report.model.n.a(this, appBrandInitConfigWC, str);
                        int iG = com.tencent.mm.sdk.platformtools.c2.g(intent, "key_launch_app_client_version", com.tencent.mm.sdk.platformtools.z.f182623h);
                        int i17 = com.tencent.mm.sdk.platformtools.z.f182623h;
                        if (i17 != iG) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "load(intent) mismatch client_version now_version[%d], intent_version[%d]", Integer.valueOf(i17), Integer.valueOf(iG));
                            com.tencent.mm.plugin.appbrand.y5.a(5, appBrandInitConfigWC);
                            com.tencent.mm.plugin.appbrand.y5.a(3, appBrandInitConfigWC);
                            finish();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "performLoadRuntime(%s) cost:%dms", str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                            return;
                        }
                        appBrandInitConfigWC.f72859r = this.R;
                        int iH = com.tencent.mm.sdk.platformtools.a3.q() ? rg0.j1.a() ? rg0.j1.b().h() : 0 : rg0.m.i();
                        if (iH == 0) {
                            co.a.makeText(this, R.string.is, 1).show();
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1294L, 0);
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "load() recreate by system history, nowUin==INVALID_UIN, just finish, config.appId:%s", appBrandInitConfigWC.f72848d);
                            finish();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "performLoadRuntime(%s) cost:%dms", str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                            return;
                        }
                        if (iH != appBrandInitConfigWC.f28811x0) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1294L, 1);
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "load() recreate by system history, nowUin[%s] != config.uin[%s], reset config appId:%s", rj.v.a(iH), rj.v.a(appBrandInitConfigWC.f28811x0), appBrandInitConfigWC.f72848d);
                            finish();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "performLoadRuntime(%s) cost:%dms", str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                            return;
                        }
                        try {
                            if ((intent.getFlags() & 1048576) > 0) {
                                try {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "load() recreate by system history, old initConfig[%s]", appBrandInitConfigWC.toString());
                                    appBrandInitConfigWC.I = System.currentTimeMillis();
                                    appBrandInitConfigWC.V1 = System.currentTimeMillis();
                                    appBrandInitConfigWC.f28804u = 1;
                                    str2 = "performLoadRuntime(%s) cost:%dms";
                                    r17 = 1;
                                    i16 = 2;
                                    appBrandInitConfigWC.f72862a2 = new QualitySession(com.tencent.mm.plugin.appbrand.utils.t.a(appBrandInitConfigWC.f28811x0), appBrandInitConfigWC, appBrandStatObject, 0L);
                                    appBrandInitConfigWC.h();
                                } catch (Throwable th6) {
                                    th = th6;
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", str3, str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                                    throw th;
                                }
                            } else {
                                str2 = "performLoadRuntime(%s) cost:%dms";
                                r17 = 1;
                                i16 = 2;
                                appBrandInitConfigWC.f28804u = 0;
                            }
                            if (TextUtils.isEmpty(appBrandInitConfigWC.f28808w) && appBrandInitConfigWC.f72862a2 != null) {
                                appBrandInitConfigWC.g(appBrandInitConfigWC.f72862a2.f83042d);
                            }
                            try {
                                if (appBrandInitConfigWC.f72862a2 != null) {
                                    com.tencent.mm.plugin.appbrand.report.quality.u1.f83278a.g(appBrandInitConfigWC.f72848d, appBrandInitConfigWC.f72862a2.f83042d);
                                }
                                u7(appBrandInitConfigWC, appBrandStatObject);
                            } catch (Throwable th7) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandUI", "reportProcessColdStart %s", th7);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "load() config %s , stat %s", appBrandInitConfigWC, appBrandStatObject);
                            com.tencent.mm.plugin.appbrand.keylogger.w.e(appBrandInitConfigWC.f72848d, KSProcessWeAppLaunch.stepContainerUILaunch);
                            if (com.tencent.mm.plugin.appbrand.l.b(appBrandInitConfigWC.f72848d) == null) {
                                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_appbrand_preload_before_runtime_init_early, com.tencent.mm.sdk.platformtools.z.f182623h <= 671097855 ? r17 : false)) {
                                    ((rd5.t0) rd5.t0.f344539d).a(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandUI$$d
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z17 = AppBrandUI.X;
                                            AppBrandInitConfigWC appBrandInitConfigWC2 = appBrandInitConfigWC;
                                            com.tencent.mm.plugin.appbrand.task.v0 v0Var = appBrandInitConfigWC2.k() ? com.tencent.mm.plugin.appbrand.task.v0.WAGAME : com.tencent.mm.plugin.appbrand.task.v0.WASERVICE;
                                            com.tencent.mm.plugin.appbrand.task.z zVar = com.tencent.mm.plugin.appbrand.task.q.f83951a;
                                            com.tencent.mm.plugin.appbrand.task.q.k(v0Var, null, false, null, com.tencent.mm.plugin.appbrand.service.r5.Q, 1, new com.tencent.luggage.sdk.jsapi.component.service.u1(appBrandInitConfigWC2.D1.c() || appBrandInitConfigWC2.n() == h21.f3.TRANSPARENT || appBrandInitConfigWC2.U1 || !g11.j.a(appBrandInitConfigWC2), !appBrandInitConfigWC2.d()));
                                        }
                                    });
                                }
                            }
                            try {
                                i7(appBrandInitConfigWC.f72876o2, appBrandInitConfigWC.f72848d, appBrandInitConfigWC.D1);
                            } catch (Throwable th8) {
                                Object[] objArr = new Object[i16];
                                objArr[0] = appBrandInitConfigWC.f72848d;
                                objArr[r17] = th8;
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "handleDeclarePrompt appId:%s, exception:%s", objArr);
                                com.tencent.mm.ui.widget.dialog.g0 g0Var = this.T;
                                if (g0Var != null) {
                                    g0Var.dismiss();
                                }
                            }
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(appBrandInitConfigWC.P1)) {
                                tw4.u7.i(com.tencent.mm.sdk.platformtools.a3.f181960a, appBrandInitConfigWC.P1, -1);
                            }
                            String str7 = this.S;
                            double d16 = appBrandInitConfigWC.K;
                            if (jc1.l.f279090b && (bVar = (jc1.b) jc1.l.f279091c.get(str7)) != null) {
                                bVar.f("public:prepare", "\u70b9\u51fb\u542f\u52a8", d16, 1000.0d + d16);
                            }
                            AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
                            appBrandRuntimeContainerWC.getClass();
                            appBrandRuntimeContainerWC.r().runOnUiThread(new ge.h(appBrandRuntimeContainerWC, null, appBrandInitConfigWC, appBrandStatObject));
                            q7(this.mRuntimeContainer.getActiveRuntime());
                            if ("onNewIntent".equals(str)) {
                                getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandUI.9

                                    /* renamed from: d */
                                    public final /* synthetic */ AppBrandInitConfigWC f84202d;

                                    /* renamed from: e */
                                    public final /* synthetic */ AppBrandStatObject f84203e;

                                    public AnonymousClass9(final AppBrandInitConfigWC appBrandInitConfigWC2, AppBrandStatObject appBrandStatObject2) {
                                        appBrandInitConfigWC = appBrandInitConfigWC2;
                                        appBrandStatObject = appBrandStatObject2;
                                    }

                                    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
                                    public void onPaused() {
                                        AppBrandUI.this.getLifecycle().c(this);
                                    }

                                    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
                                    public void onResumed() {
                                        AppBrandInitConfigWC appBrandInitConfigWC2 = appBrandInitConfigWC;
                                        AppBrandStatObject appBrandStatObject2 = appBrandStatObject;
                                        AppBrandUI appBrandUI = AppBrandUI.this;
                                        appBrandUI.k7(appBrandInitConfigWC2, appBrandStatObject2);
                                        appBrandUI.getLifecycle().c(this);
                                    }
                                });
                            } else {
                                k7(appBrandInitConfigWC2, appBrandStatObject2);
                            }
                            c7();
                            yc1.f fVar = this.K;
                            if (fVar != null) {
                                this.f85093o.add(fVar);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", str2, str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                            return;
                        } catch (Throwable th9) {
                            th = th9;
                            str3 = str2;
                        }
                    } catch (com.tencent.mm.plugin.appbrand.report.model.a unused) {
                        com.tencent.mm.plugin.appbrand.y5.a(35, appBrandInitConfigWC2);
                        com.tencent.mm.plugin.appbrand.report.model.n.b();
                        finish();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "performLoadRuntime(%s) cost:%dms", str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                        return;
                    }
                }
                AppBrandRuntimeContainerWC appBrandRuntimeContainerWC2 = this.mRuntimeContainer;
                if (appBrandRuntimeContainerWC2 == null || appBrandRuntimeContainerWC2.getActiveRuntime() == null) {
                    finish();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "performLoadRuntime(%s) cost:%dms", str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "performLoadRuntime-retrieveLaunchParams get exception %s", e16);
                finish();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "performLoadRuntime(%s) cost:%dms", str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        } catch (Throwable th10) {
            th = th10;
        }
    }

    @Override // android.app.Activity
    public void recreate() {
        com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, "recreate");
        super.recreate();
    }

    public final void s7() {
        com.tencent.mm.plugin.appbrand.app.h0 h0Var = com.tencent.mm.plugin.appbrand.app.i0.f70784a;
        if (h0Var.f70768a) {
            com.tencent.mm.plugin.appbrand.app.h0.a(h0Var, this);
        }
        try {
            String str = ((AppBrandInitConfigWC) v7(getIntent()).first).W1;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            y8 y8Var = y8.f85122a;
            if (!zIsEmpty) {
                y8Var.a(str, getClass().getCanonicalName());
            }
            if (!ym5.l.c(com.tencent.mm.sdk.platformtools.a3.f181961b, str)) {
                y8Var.a(com.tencent.mm.sdk.platformtools.a3.f181961b, getClass().getCanonicalName());
            }
        } catch (Throwable unused) {
        }
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.mRuntimeContainer;
        com.tencent.mm.plugin.appbrand.k6 k6Var = appBrandRuntimeContainerWC == null ? null : (com.tencent.mm.plugin.appbrand.k6) appBrandRuntimeContainerWC.getActiveRuntime();
        if (k6Var != null) {
            com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = k6Var.f79175w2;
            if (j0Var.e().c() && j0Var.p() && j0Var.f85926b) {
                j0Var.f85926b = false;
                com.tencent.mm.plugin.appbrand.widget.halfscreen.u uVar = new com.tencent.mm.plugin.appbrand.widget.halfscreen.u(j0Var);
                com.tencent.mm.plugin.appbrand.widget.f0 f0Var = j0Var.f85928d;
                if (f0Var != null) {
                    com.tencent.mm.plugin.appbrand.widget.f0.w(f0Var, com.tencent.mm.plugin.appbrand.widget.c0.f85811e, uVar, false, 4, null);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x00e7  */
    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setRequestedOrientation(int r10) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ui.AppBrandUI.setRequestedOrientation(int):void");
    }

    @Override // android.app.Activity
    public final void setTaskDescription(ActivityManager.TaskDescription taskDescription) {
        if (w7()) {
            try {
                super.setTaskDescription(taskDescription);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandUI", e16, "setTaskDescription ", new Object[0]);
                if (taskDescription != null) {
                    try {
                        super.setTaskDescription(new ActivityManager.TaskDescription(taskDescription.getLabel(), (Bitmap) null, taskDescription.getPrimaryColor()));
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i16) {
        super.setTheme(i16);
        this.N = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0093  */
    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void startActivityForResult(android.content.Intent r10, int r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ui.AppBrandUI.startActivityForResult(android.content.Intent, int, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataFragmentActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        if (fa1.b.f227593b) {
            ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).aa(this, hashSet);
        }
    }

    public void t7(String str, int i16) {
        if (this.f84192y || this.f84193z) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "has recreateProcess!", null);
            return;
        }
        try {
            if (i16 == 1) {
                this.f84193z = true;
            } else if (i16 == 0) {
                this.f84192y = true;
            }
            Pair pairV7 = v7(getIntent());
            AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) pairV7.first;
            Parcelable parcelable = (AppBrandStatObject) pairV7.second;
            appBrandInitConfigWC.V1 = System.currentTimeMillis();
            appBrandInitConfigWC.I = System.currentTimeMillis();
            Intent intent = getIntent();
            intent.putExtra("key_appbrand_init_config", appBrandInitConfigWC);
            intent.putExtra("key_appbrand_stat_object", parcelable);
            setIntent(intent);
            AtomicBoolean atomicBoolean = com.tencent.mm.plugin.appbrand.app.l0.f70817h;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessSuicideLogic", "markActivityRecreateByConfigurationChanged %s", this);
            com.tencent.mm.plugin.appbrand.app.l0.f70818i.f70820e.set(true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "recreate Activity[%s] by %s", getClass().getSimpleName(), str);
            recreate();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandUI", e16, "recreate Activity exception", new Object[0]);
            finish();
        }
    }

    public final void u7(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        if (this.f84190w == null) {
            this.f84190w = Boolean.FALSE;
        }
        if (!this.f84190w.booleanValue() || Z || appBrandInitConfigWC.f72862a2 == null || appBrandInitConfigWC.Y1) {
            return;
        }
        Z = true;
        vg0.b bVarA = rg0.j1.p().a();
        WeAppQualityAndroidProcessStartCostStruct weAppQualityAndroidProcessStartCostStruct = new WeAppQualityAndroidProcessStartCostStruct();
        weAppQualityAndroidProcessStartCostStruct.f59479d = weAppQualityAndroidProcessStartCostStruct.b("InstanceId", appBrandInitConfigWC.f72862a2.f83042d, true);
        weAppQualityAndroidProcessStartCostStruct.f59480e = weAppQualityAndroidProcessStartCostStruct.b("AppId", appBrandInitConfigWC.f72848d, true);
        weAppQualityAndroidProcessStartCostStruct.f59481f = appBrandInitConfigWC.L;
        int i16 = appBrandInitConfigWC.f72851g + 1;
        fl.n nVar = null;
        weAppQualityAndroidProcessStartCostStruct.f59482g = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.q.demo : fl.q.debug : fl.q.release;
        weAppQualityAndroidProcessStartCostStruct.f59483h = appBrandInitConfigWC.f28816z + 1000;
        weAppQualityAndroidProcessStartCostStruct.f59485j = appBrandStatObject.f82713f;
        long j16 = appBrandInitConfigWC.V1;
        weAppQualityAndroidProcessStartCostStruct.f59486k = j16;
        long j17 = bVarA.f381492e.f381482a;
        weAppQualityAndroidProcessStartCostStruct.f59487l = j17;
        weAppQualityAndroidProcessStartCostStruct.f59484i = j17 - j16;
        weAppQualityAndroidProcessStartCostStruct.f59488m = appBrandInitConfigWC.f28804u;
        weAppQualityAndroidProcessStartCostStruct.k();
        WeAppQualityAndroidWebViewPreInitCostStruct weAppQualityAndroidWebViewPreInitCostStruct = new WeAppQualityAndroidWebViewPreInitCostStruct();
        weAppQualityAndroidWebViewPreInitCostStruct.f59489d = weAppQualityAndroidWebViewPreInitCostStruct.b("InstanceId", appBrandInitConfigWC.f72862a2.f83042d, true);
        weAppQualityAndroidWebViewPreInitCostStruct.f59490e = weAppQualityAndroidWebViewPreInitCostStruct.b("AppId", appBrandInitConfigWC.f72848d, true);
        weAppQualityAndroidWebViewPreInitCostStruct.f59491f = appBrandInitConfigWC.L;
        int i17 = appBrandInitConfigWC.f72851g + 1;
        weAppQualityAndroidWebViewPreInitCostStruct.f59492g = i17 != 1 ? i17 != 2 ? i17 != 3 ? null : fl.r.demo : fl.r.debug : fl.r.release;
        weAppQualityAndroidWebViewPreInitCostStruct.f59493h = appBrandInitConfigWC.f28816z + 1000;
        weAppQualityAndroidWebViewPreInitCostStruct.f59495j = appBrandStatObject.f82713f;
        long j18 = j11.a.f275921a;
        weAppQualityAndroidWebViewPreInitCostStruct.f59496k = j18;
        long j19 = j11.a.f275922b;
        weAppQualityAndroidWebViewPreInitCostStruct.f59497l = j19;
        weAppQualityAndroidWebViewPreInitCostStruct.f59494i = j19 - j18;
        int iOrdinal = WebView.getCurrentModuleWebCoreType().ordinal();
        if (iOrdinal == 1) {
            weAppQualityAndroidWebViewPreInitCostStruct.f59498m = 3L;
        } else if (iOrdinal == 2) {
            weAppQualityAndroidWebViewPreInitCostStruct.f59498m = 2L;
        } else if (iOrdinal == 3) {
            weAppQualityAndroidWebViewPreInitCostStruct.f59498m = 4L;
        } else if (iOrdinal == 4) {
            weAppQualityAndroidWebViewPreInitCostStruct.f59498m = 3L;
        }
        weAppQualityAndroidWebViewPreInitCostStruct.k();
        WeAppQualityAndroidMMKernelStartupCostStruct weAppQualityAndroidMMKernelStartupCostStruct = new WeAppQualityAndroidMMKernelStartupCostStruct();
        weAppQualityAndroidMMKernelStartupCostStruct.f59450d = weAppQualityAndroidMMKernelStartupCostStruct.b("InstanceId", appBrandInitConfigWC.f72862a2.f83042d, true);
        weAppQualityAndroidMMKernelStartupCostStruct.f59451e = weAppQualityAndroidMMKernelStartupCostStruct.b("AppId", appBrandInitConfigWC.f72848d, true);
        weAppQualityAndroidMMKernelStartupCostStruct.f59452f = appBrandInitConfigWC.L;
        int i18 = appBrandInitConfigWC.f72851g + 1;
        if (i18 == 1) {
            nVar = fl.n.release;
        } else if (i18 == 2) {
            nVar = fl.n.debug;
        } else if (i18 == 3) {
            nVar = fl.n.demo;
        }
        weAppQualityAndroidMMKernelStartupCostStruct.f59453g = nVar;
        weAppQualityAndroidMMKernelStartupCostStruct.f59454h = appBrandInitConfigWC.f28816z + 1000;
        weAppQualityAndroidMMKernelStartupCostStruct.f59456j = appBrandStatObject.f82713f;
        vg0.a aVar = bVarA.f381492e;
        long j26 = aVar.f381482a;
        weAppQualityAndroidMMKernelStartupCostStruct.f59457k = j26;
        long j27 = aVar.f381487f;
        weAppQualityAndroidMMKernelStartupCostStruct.f59458l = j27;
        weAppQualityAndroidMMKernelStartupCostStruct.f59455i = j27 - j26;
        weAppQualityAndroidMMKernelStartupCostStruct.f59459m = j11.a.f275923c ? 1L : 0L;
        weAppQualityAndroidMMKernelStartupCostStruct.k();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unbindService(ServiceConnection serviceConnection) {
        try {
            super.unbindService(serviceConnection);
        } catch (IllegalArgumentException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "unbindService IllegalArgumentException %s", e16);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        try {
            super.unregisterReceiver(broadcastReceiver);
        } catch (IllegalArgumentException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "unregisterReceiver IllegalArgumentException %s", e16);
        }
    }

    public Pair v7(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            throw new NullPointerException("intent.getExtras() returns NULL");
        }
        extras.setClassLoader(AppBrandInitConfigWC.class.getClassLoader());
        AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) extras.getParcelable("key_appbrand_init_config");
        extras.setClassLoader(AppBrandStatObject.class.getClassLoader());
        AppBrandStatObject appBrandStatObject = (AppBrandStatObject) extras.getParcelable("key_appbrand_stat_object");
        if (appBrandInitConfigWC == null || appBrandStatObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "retrieveLaunchParams, config:(%b)%s, stat:(%b)%s", Boolean.valueOf(extras.containsKey("key_appbrand_init_config")), appBrandInitConfigWC, Boolean.valueOf(extras.containsKey("key_appbrand_stat_object")), appBrandStatObject);
        }
        if (appBrandInitConfigWC == null) {
            throw new NullPointerException("config is NULL");
        }
        if (appBrandStatObject != null) {
            return Pair.create(appBrandInitConfigWC, appBrandStatObject);
        }
        throw new NullPointerException("stat is NULL");
    }

    public boolean w7() throws PackageManager.NameNotFoundException {
        ActivityInfo activityInfo;
        Boolean bool = this.V;
        if (bool != null) {
            return bool.booleanValue();
        }
        PackageManager packageManager = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager();
        try {
            ComponentName componentName = getComponentName();
            if (componentName == null) {
                componentName = new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181960a, getClass());
            }
            activityInfo = packageManager.getActivityInfo(componentName, 128);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUI", "runInStandaloneTask, resolve info e = %s", e16);
            activityInfo = null;
        }
        if (activityInfo == null) {
            return true;
        }
        Boolean boolValueOf = Boolean.valueOf(!com.tencent.mm.sdk.platformtools.a3.f181961b.equals(activityInfo.taskAffinity));
        this.V = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public final boolean x7(boolean z16) {
        com.tencent.mm.plugin.appbrand.task.c1.f83801a.a(this, String.format(Locale.ENGLISH, "super_moveTaskToBack(%b)", Boolean.valueOf(z16)));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "super_moveTaskToBack stack:" + Log.getStackTraceString(new Throwable()), null);
        return super.moveTaskToBack(z16);
    }

    public void y7(Intent intent, int i16, Bundle bundle) {
        super.startActivityForResult(intent, i16, bundle);
    }
}
