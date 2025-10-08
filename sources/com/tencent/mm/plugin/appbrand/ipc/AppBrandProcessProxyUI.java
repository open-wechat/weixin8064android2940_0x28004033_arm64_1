package com.tencent.mm.plugin.appbrand.ipc;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.os.ResultReceiver;
import android.util.Log;
import android.view.Window;
import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.c2;
import com.tencent.mm.ui.n9;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import tw4.e1;

@c2
@tw4.a(7)
/* loaded from: classes8.dex */
public class AppBrandProcessProxyUI extends MMActivity implements d0, ue.n {

    /* renamed from: q */
    public static final /* synthetic */ int f73934q = 0;

    /* renamed from: f */
    public v f73936f;

    /* renamed from: g */
    public AppBrandProxyUIProcessTask$ProcessRequest f73937g;

    /* renamed from: o */
    public com.tencent.mm.ui.widget.dialog.g0 f73942o;

    /* renamed from: p */
    public m f73943p;

    /* renamed from: e */
    public int f73935e = 0;

    /* renamed from: h */
    public boolean f73938h = false;

    /* renamed from: i */
    public boolean f73939i = false;

    /* renamed from: m */
    public volatile boolean f73940m = false;

    /* renamed from: n */
    public volatile boolean f73941n = false;

    /* renamed from: com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI$1 */
    class AnonymousClass1 extends ResultReceiver {

        /* renamed from: g */
        public final /* synthetic */ u f73944g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Handler handler, u uVar) {
            super(handler);
            uVar = uVar;
        }

        @Override // android.support.v4.os.ResultReceiver
        public void a(int i16, Bundle bundle) {
            u uVar = uVar;
            if (bundle == null) {
                uVar.onReceiveResult(null);
            } else {
                bundle.setClassLoader(AppBrandProcessProxyUI.class.getClassLoader());
                uVar.onReceiveResult((AppBrandProxyUIProcessTask$ProcessResult) bundle.getParcelable("key_result_parcel"));
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI$3 */
    class AnonymousClass3 extends ResultReceiver {

        /* renamed from: g */
        public final /* synthetic */ DialogInterface.OnClickListener f73945g;

        /* renamed from: h */
        public final /* synthetic */ DialogInterface.OnClickListener f73946h;

        /* renamed from: i */
        public final /* synthetic */ DialogInterface.OnClickListener f73947i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Handler handler, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnClickListener onClickListener3) {
            super(handler);
            onClickListener = onClickListener;
            onClickListener = onClickListener2;
            onClickListener = onClickListener3;
        }

        @Override // android.support.v4.os.ResultReceiver
        public void a(int i16, Bundle bundle) {
            DialogInterface.OnClickListener onClickListener;
            DialogInterface.OnClickListener onClickListener2;
            DialogInterface.OnClickListener onClickListener3;
            if (-1 == i16 && (onClickListener3 = onClickListener) != null) {
                onClickListener3.onClick(null, i16);
            }
            if (-2 == i16 && (onClickListener2 = onClickListener) != null) {
                onClickListener2.onClick(null, i16);
            }
            if (-3 != i16 || (onClickListener = onClickListener) == null) {
                return;
            }
            onClickListener.onClick(null, i16);
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI$4 */
    class AnonymousClass4 extends ResultReceiver {

        /* renamed from: g */
        public final /* synthetic */ n f73948g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Handler handler, n nVar) {
            super(handler);
            nVar = nVar;
        }

        @Override // android.support.v4.os.ResultReceiver
        public void a(int i16, Bundle bundle) {
            n nVar = nVar;
            if (-1 == i16 && nVar != null) {
                nVar.a();
            }
            if (-2 != i16 || nVar == null) {
                return;
            }
            nVar.cancel();
        }
    }

    public static void M6(Context context, ActivityStarterIpcDelegate activityStarterIpcDelegate, n nVar) {
        Object[] objArr = new Object[3];
        objArr[0] = context;
        objArr[1] = Boolean.valueOf(activityStarterIpcDelegate != null);
        objArr[2] = Boolean.valueOf(nVar != null);
        m2.j("MicroMsg.AppBrandProcessProxyUI", "showOverseaWechatServiceAuthorizeDialog(context:%s, activityDelegate?:%b, callback?:%b)", objArr);
        Intent intentPutExtra = new Intent(context, (Class<?>) AppBrandProcessProxyUI.class).putExtra("key_running_mode", 3).putExtra("key_result_receiver", u0.a(new ResultReceiver(q3.createFreeHandler(Looper.getMainLooper())) { // from class: com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI.4

            /* renamed from: g */
            public final /* synthetic */ n f73948g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(Handler handler, n nVar2) {
                super(handler);
                nVar = nVar2;
            }

            @Override // android.support.v4.os.ResultReceiver
            public void a(int i16, Bundle bundle) {
                n nVar2 = nVar;
                if (-1 == i16 && nVar2 != null) {
                    nVar2.a();
                }
                if (-2 != i16 || nVar2 == null) {
                    return;
                }
                nVar2.cancel();
            }
        }, context));
        if (activityStarterIpcDelegate != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentPutExtra);
            Collections.reverse(arrayList);
            ie0.a.d(activityStarterIpcDelegate, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "showOverseaWechatServiceAuthorizeDialog", "(Landroid/content/Context;Lcom/tencent/luggage/sdk/launching/ActivityStarterIpcDelegate;Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI$OverseaWechatServiceAuthorizeCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activityStarterIpcDelegate.b((Intent) arrayList.get(0));
            ie0.a.f(activityStarterIpcDelegate, "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "showOverseaWechatServiceAuthorizeDialog", "(Landroid/content/Context;Lcom/tencent/luggage/sdk/launching/ActivityStarterIpcDelegate;Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI$OverseaWechatServiceAuthorizeCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (!(context instanceof Activity)) {
            intentPutExtra.addFlags(268435456);
        }
        try {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intentPutExtra);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "showOverseaWechatServiceAuthorizeDialog", "(Landroid/content/Context;Lcom/tencent/luggage/sdk/launching/ActivityStarterIpcDelegate;Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI$OverseaWechatServiceAuthorizeCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "showOverseaWechatServiceAuthorizeDialog", "(Landroid/content/Context;Lcom/tencent/luggage/sdk/launching/ActivityStarterIpcDelegate;Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI$OverseaWechatServiceAuthorizeCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (BadParcelableException e16) {
            m2.n("MicroMsg.AppBrandProcessProxyUI", e16, "showOverseaWechatServiceAuthorizeDialog get BadParcelableException", new Object[0]);
        }
    }

    public static void N6(Context context, Class cls, AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest, u uVar, Intent intent) {
        if (context == null) {
            context = a3.f181960a;
        }
        Intent intentPutExtra = new Intent(context, (Class<?>) (cls == null ? AppBrandProcessProxyUI.class : cls)).putExtra("key_model_class_name", appBrandProxyUIProcessTask$ProcessRequest.getTaskClass().getName()).putExtra("key_result_receiver", uVar == null ? null : u0.a(new ResultReceiver(q3.createFreeHandler(Looper.getMainLooper())) { // from class: com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI.1

            /* renamed from: g */
            public final /* synthetic */ u f73944g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Handler handler, u uVar2) {
                super(handler);
                uVar = uVar2;
            }

            @Override // android.support.v4.os.ResultReceiver
            public void a(int i16, Bundle bundle) {
                u uVar2 = uVar;
                if (bundle == null) {
                    uVar2.onReceiveResult(null);
                } else {
                    bundle.setClassLoader(AppBrandProcessProxyUI.class.getClassLoader());
                    uVar2.onReceiveResult((AppBrandProxyUIProcessTask$ProcessResult) bundle.getParcelable("key_result_parcel"));
                }
            }
        }, context)).putExtra("appbrand_report_key_target_activity", appBrandProxyUIProcessTask$ProcessRequest.getUIAlias()).putExtra("key_running_mode", 1);
        boolean z16 = false;
        if (appBrandProxyUIProcessTask$ProcessRequest.needParams()) {
            intentPutExtra.putExtra("key_request_parcel", appBrandProxyUIProcessTask$ProcessRequest);
        } else {
            intentPutExtra.putExtra("key_request_need_params", false);
        }
        Activity activityA = mt4.a.a(context);
        if (activityA == null) {
            intentPutExtra.addFlags(268435456);
        } else {
            Window window = activityA.getWindow();
            if (window != null && window.getDecorView() != null && (window.getDecorView().getSystemUiVisibility() & 8192) != 0) {
                z16 = true;
            }
            intentPutExtra.putExtra("key_need_light_status", z16);
        }
        if (appBrandProxyUIProcessTask$ProcessRequest.forcePortrait()) {
            intentPutExtra.putExtra("key_force_portrait", true);
        }
        if (intent != null) {
            intentPutExtra.addFlags(intent.getFlags());
        }
        h hVar = new h(cls, context, intentPutExtra, appBrandProxyUIProcessTask$ProcessRequest);
        if (appBrandProxyUIProcessTask$ProcessRequest.preferRunOnUiThreadForStartingProcessProxyUI() && s4.a()) {
            hVar.run();
        } else {
            x3.h(hVar);
        }
    }

    public void K6(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        this.f73940m = true;
        runOnUiThread(new l(this, appBrandProxyUIProcessTask$ProcessResult));
    }

    public final void L6(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        this.f73941n = true;
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("key_result_receiver");
        if (resultReceiver == null || appBrandProxyUIProcessTask$ProcessResult == null) {
            return;
        }
        Bundle bundle = new Bundle(2);
        bundle.putParcelable("key_result_parcel", appBrandProxyUIProcessTask$ProcessResult);
        resultReceiver.b(0, bundle);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        m2.j("MicroMsg.AppBrandProcessProxyUI", "finish stack:%s", Log.getStackTraceString(new Throwable()));
        v vVar = this.f73936f;
        if (vVar == null || !vVar.shouldOverrideExitAnimation()) {
            overridePendingTransition(0, 0);
        }
        v vVar2 = this.f73936f;
        if (vVar2 != null) {
            vVar2.onProcessInterrupted();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        if (!getIntent().hasExtra("key_force_portrait")) {
            AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest = this.f73937g;
            return (appBrandProxyUIProcessTask$ProcessRequest == null || !appBrandProxyUIProcessTask$ProcessRequest.useLandscape()) ? 3 : 6;
        }
        if (!getIntent().getBooleanExtra("key_force_portrait", false)) {
            return 3;
        }
        m2.j("MicroMsg.AppBrandProcessProxyUI", "Force Orientation SCREEN_ORIENTATION_PORTRAIT", null);
        return 7;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity
    public androidx.appcompat.app.b getSupportActionBar() {
        m2.q("MicroMsg.AppBrandProcessProxyUI", new Throwable(), "getSupportActionBar", new Object[0]);
        return super.getSupportActionBar();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public void initActivityCloseAnimation() {
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean noActionBar() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        ue.h.a(this).g(i16, i17, intent);
        if (this.f73937g == null) {
            m2.e("MicroMsg.AppBrandProcessProxyUI", "onActivityResult, NULL mRequest", null);
            finish();
        } else {
            this.f73937g.getClass();
            this.f73938h = false;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v vVar = this.f73936f;
        if (vVar == null || configuration == null) {
            return;
        }
        vVar.onConfigurationChanged(configuration);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        v vVar;
        StringBuilder sb6 = new StringBuilder("onCreate savedInstanceState:");
        sb6.append(bundle == null ? "null" : Integer.valueOf(bundle.hashCode()));
        m2.j("MicroMsg.AppBrandProcessProxyUI", sb6.toString(), null);
        setTheme(R.style.m2);
        super.onCreate(bundle);
        boolean z16 = false;
        overridePendingTransition(0, 0);
        if (getIntent().hasExtra("key_force_portrait")) {
            setMMOrientation();
        }
        n9.e(getWindow());
        n9.c(getWindow(), getIntent().getBooleanExtra("key_need_light_status", false));
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        if (getIntent() == null) {
            finish();
            return;
        }
        int intExtra = getIntent().getIntExtra("key_running_mode", 0);
        if (intExtra == 1) {
            getIntent().setExtrasClassLoader(AppBrandProcessProxyUI.class.getClassLoader());
            String stringExtra = getIntent().getStringExtra("key_model_class_name");
            m2.j("MicroMsg.AppBrandProcessProxyUI", "onCreate, modelClass = %s", stringExtra);
            if (!x8.K0(stringExtra)) {
                try {
                    Constructor<?> declaredConstructor = Class.forName(stringExtra).getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    vVar = (v) declaredConstructor.newInstance(new Object[0]);
                } catch (Exception e16) {
                    boolean z17 = x8.f182599a;
                    m2.e("MicroMsg.AppBrand.IpcProxyUIModelFactory", "create mode object using className(%s), exp = %s", stringExtra, c4.c(e16));
                    vVar = null;
                }
                this.f73936f = vVar;
                if (vVar == null) {
                    m2.e("MicroMsg.AppBrandProcessProxyUI", "onCreate unknown model class = %s", stringExtra);
                } else if (getIntent().getBooleanExtra("key_request_need_params", true)) {
                    AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest = (AppBrandProxyUIProcessTask$ProcessRequest) getIntent().getParcelableExtra("key_request_parcel");
                    this.f73937g = appBrandProxyUIProcessTask$ProcessRequest;
                    if (appBrandProxyUIProcessTask$ProcessRequest == null) {
                        m2.e("MicroMsg.AppBrandProcessProxyUI", "onCreate unknown request class = %s", stringExtra);
                    } else {
                        if (appBrandProxyUIProcessTask$ProcessRequest.noActionBar() && getSupportActionBar() != null) {
                            getSupportActionBar().o();
                        }
                        this.f73936f.attach(this);
                        this.f73936f.handleRequest(this.f73937g);
                        z16 = true;
                    }
                } else {
                    this.f73937g = null;
                }
            }
            if (z16) {
                return;
            }
            finish();
            return;
        }
        if (intExtra == 2) {
            if (getSupportActionBar() != null) {
                getSupportActionBar().o();
            }
            String stringExtra2 = getIntent().getStringExtra("key_alert_title");
            String str = x8.K0(stringExtra2) ? "" : stringExtra2;
            String stringExtra3 = getIntent().getStringExtra("key_alert_message");
            String string = x8.K0(stringExtra3) ? getString(R.string.yv) : stringExtra3;
            String stringExtra4 = getIntent().getStringExtra("key_alert_confirm");
            String str2 = x8.K0(stringExtra4) ? "" : stringExtra4;
            String stringExtra5 = getIntent().getStringExtra("key_alert_deny");
            String str3 = x8.K0(stringExtra5) ? "" : stringExtra5;
            m mVar = new m(this, null);
            this.f73943p = mVar;
            com.tencent.mm.ui.widget.dialog.g0 g0VarB = e1.B(this, string, str, str2, str3, false, mVar, mVar);
            this.f73942o = g0VarB;
            g0VarB.setOnDismissListener(this.f73943p);
            this.f73942o.setOnKeyListener(new k(this, str3));
            return;
        }
        if (intExtra == 3) {
            x3.h(new j(this));
            return;
        }
        if (intExtra != 10000) {
            finish();
            return;
        }
        Intent intent = (Intent) getIntent().getParcelableExtra("key_proxy_launch_target_intent");
        if (intent == null) {
            finish();
            return;
        }
        if (intent.getComponent() != null) {
            try {
                Class.forName(intent.getComponent().getClassName());
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandProcessProxyUI", "proxyLaunch, Class.forName %s, e = %s", intent.getComponent().getClassName(), e17);
            }
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception e18) {
            try {
                m2.e("MicroMsg.AppBrandProcessProxyUI", "start targetActivity, %s, e = %s", intent, e18);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.f73941n) {
            m2.j("MicroMsg.AppBrandProcessProxyUI", "has result not be called when destory", null);
            ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("key_result_receiver");
            if (resultReceiver != null) {
                resultReceiver.b(0, null);
            }
        }
        ue.h.b(this);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f73942o;
        if (g0Var == null || !g0Var.isShowing()) {
            return;
        }
        this.f73942o.dismiss();
        this.f73942o = null;
        this.f73943p = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i16, strArr, iArr);
        v vVar = this.f73936f;
        if (vVar != null) {
            vVar.onRequestPermissionsResult(i16, strArr, iArr);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        int intExtra = getIntent().getIntExtra("key_running_mode", 0);
        if (intExtra != 10000) {
            if (intExtra == 2 || intExtra == 3) {
                return;
            }
            boolean z16 = activityHasDestroyed() || isFinishing() || this.f73940m;
            this.f73937g.getClass();
            if (this.f73938h && this.f73937g.oneShotForeground() && !z16) {
                K6(null);
            }
            this.f73938h = true;
            return;
        }
        int i16 = this.f73935e + 1;
        this.f73935e = i16;
        if (i16 > 1) {
            if (this.f73938h) {
                finish();
                return;
            }
            try {
                Class cls = (Class) getIntent().getSerializableExtra("key_proxy_launch_appbrand_ui_class");
                if (cls == null) {
                    finish();
                } else {
                    Intent intentAddFlags = new Intent(this, (Class<?>) cls).putExtra("key_appbrand_bring_ui_to_front", true).addFlags(268435456);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intentAddFlags);
                    Collections.reverse(arrayList);
                    ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "onResume", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "onResume", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    this.f73938h = true;
                    this.f73939i = true;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandProcessProxyUI", e16, "bringAppBrandUIToFront get exception", new Object[0]);
                finish();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        m2.j("MicroMsg.AppBrandProcessProxyUI", "onSaveInstanceState", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.f73939i) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMOrientation() {
        if (getIntent().hasExtra("key_force_portrait")) {
            super.setMMOrientation();
            return;
        }
        AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest = this.f73937g;
        if (appBrandProxyUIProcessTask$ProcessRequest == null || !appBrandProxyUIProcessTask$ProcessRequest.useLandscape()) {
            return;
        }
        super.setMMOrientation();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i16) {
        m2.q("MicroMsg.AppBrandProcessProxyUI", new Throwable(), "setTheme(%d)", Integer.valueOf(i16));
        super.setTheme(R.style.m2);
    }
}
