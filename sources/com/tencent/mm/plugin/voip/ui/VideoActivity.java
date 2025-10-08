package com.tencent.mm.plugin.voip.ui;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Size;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.voip.model.i1;
import com.tencent.mm.plugin.voip.model.i1$$b;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ui;
import java.util.ArrayList;
import java.util.HashSet;
import rg0.a2;
import u75.e4;
import vd4.p1;
import vd4.x1;

@a2
@tw4.a(32)
@p55.d(0)
/* loaded from: classes12.dex */
public class VideoActivity extends MMActivity implements f {

    /* renamed from: e */
    public zc4.a f166889e;

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void A5(int i16, String str) {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void B1(int i16, int i17) {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void J2(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public Context J4() {
        return null;
    }

    public zc4.a K6() {
        if (this.f166889e == null) {
            if (getIntent().hasExtra("page_info")) {
                ((u75.y0) ((v75.e) bv4.n0.c(v75.e.class))).getClass();
                this.f166889e = new e4(this);
            } else {
                this.f166889e = ((or2.e) bv4.n0.c(or2.e.class)).a4(this);
            }
        }
        return this.f166889e;
    }

    public void L6() {
        super.finish();
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void M4(boolean z16) {
    }

    public void M6(Bundle bundle) {
        super.onCreate(bundle);
        setTitleVisibility(8);
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void R2() {
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void dealContentView(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/ui/VideoActivity", "com/tencent/mm/plugin/voip/ui/VideoActivity", "dealContentView", "(Landroid/view/View;)V", this, array);
        K6().dealContentView(view);
        ie0.a.h(this, "com/tencent/mm/plugin/voip/ui/VideoActivity", "com/tencent/mm/plugin/voip/ui/VideoActivity", "dealContentView", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void e4(String str) {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void f() {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        ie0.a.a("com/tencent/mm/plugin/voip/ui/VideoActivity", "com/tencent/mm/plugin/voip/ui/VideoActivity", "finish", "()V", this);
        K6().finish();
        if (nl.k.f312587y1.h()) {
            ActivityManager activityManager = (ActivityManager) getSystemService(ActivityManager.class);
            ArrayList arrayList = new ArrayList();
            for (ActivityManager.AppTask appTask : activityManager.getAppTasks()) {
                ComponentName component = appTask.getTaskInfo().baseIntent.getComponent();
                if (component != null && a3.f181961b.equals(component.getPackageName())) {
                    arrayList.add(appTask);
                }
            }
            if (arrayList.size() == 1) {
                ActivityManager.AppTask appTask2 = (ActivityManager.AppTask) arrayList.get(0);
                ComponentName component2 = appTask2.getTaskInfo().baseIntent.getComponent();
                if (component2 != null && component2.getClassName().equals(getClass().getName())) {
                    appTask2.setExcludeFromRecents(true);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/voip/ui/VideoActivity", "com/tencent/mm/plugin/voip/ui/VideoActivity", "finish", "()V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return K6().getForceOrientation();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return K6().getLayoutId();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return super.getResources();
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void j5(long j16) {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void n0(jt.r0 r0Var) {
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean needResetStatusBarColorOnActivityCreate() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean noActionBar() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        K6().onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (K6().onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionDenied(String str) {
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionGranted(String str) {
        pd4.a aVar;
        vd4.c0 c0Var;
        Size size;
        i1 i1Var = com.tencent.mm.plugin.voip.model.h1.a().A;
        synchronized (i1Var.f166551h) {
            i1Var.f166564u.post(new i1$$b(i1Var));
        }
        p1 p1Var = ((rr2.m) yc4.v.fa().f166575b).f166323f;
        if (p1Var == null || (aVar = p1Var.f381089c) == null) {
            return;
        }
        aVar.e();
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (!pp4.u.h(a3.f181960a, "android.permission.CAMERA")) {
            m2.e("MicroMsg.VoIPRenderMgr", "camera start failed casue no permisson", null);
            return;
        }
        x1 x1Var = p1Var.f381093g;
        if (x1Var == null || (c0Var = x1Var.f381147b) == null) {
            return;
        }
        boolean z16 = aVar.b(p1Var.f381086J, true) == 1;
        p1Var.f381092f = z16;
        if (z16) {
            SurfaceTexture surfaceTexture = c0Var.f380988f;
            if (surfaceTexture != null) {
                ((rd4.a) aVar).f344472n = surfaceTexture;
            }
            rd4.a aVar2 = (rd4.a) aVar;
            yc4.v.fa().J(aVar2.f344461c);
            pd4.a aVar3 = p1Var.f381089c;
            if (aVar3 == null || aVar2.f344464f == null) {
                return;
            }
            aVar3.c();
            p1Var.f381091e = true;
            pd4.a aVar4 = p1Var.f381089c;
            if (aVar4 == null || (size = ((rd4.a) aVar4).f344464f) == null) {
                return;
            }
            p1Var.p(size);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voip_pad_mode_landscape_forbily_enable, false)) {
            try {
                if (Settings.Global.getInt(getContentResolver(), "dynamic_device_characteristics") == 1) {
                    m2.j("pad_mode_landscape_forbily", "setRequestedOrientation LANDSCAPE", null);
                    setRequestedOrientation(0);
                } else {
                    m2.j("pad_mode_landscape_forbily", "setRequestedOrientation PORTRAIT", null);
                    setRequestedOrientation(1);
                }
            } catch (Exception unused) {
                m2.e("pad_mode_landscape_forbily", "setRequestedOrientation FAILED", null);
            }
        }
        K6().onConfigurationChanged(configuration);
        super.onConfigurationChanged(configuration);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voip_pad_mode_landscape_forbily_enable, false)) {
            try {
                if (Settings.Global.getInt(getContentResolver(), "dynamic_device_characteristics") == 1) {
                    m2.j("pad_mode_landscape_forbily", "setRequestedOrientation LANDSCAPE", null);
                    setRequestedOrientation(0);
                } else {
                    m2.j("pad_mode_landscape_forbily", "setRequestedOrientation PORTRAIT", null);
                    setRequestedOrientation(1);
                }
            } catch (Exception unused) {
                m2.e("pad_mode_landscape_forbily", "setRequestedOrientation FAILED", null);
            }
        } else {
            setRequestedOrientation(1);
        }
        if (yc4.v.aa().f269437q == 0) {
            yc4.v.aa().f269437q = System.currentTimeMillis();
        }
        setTransparentTheme(true);
        K6().onCreate(bundle);
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.VideoActivity)).sd(this, qq1.a.Voip);
        getSwipeBackLayout().setAutoResetToNoTranslucent(false);
        getSwipeBackLayout().setDragListener(new p0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        K6().onDestroy();
        if (ui.b(this)) {
            ui.d(VideoActivity.class, 0);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/ui/VideoActivity", "com/tencent/mm/plugin/voip/ui/VideoActivity", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", this, array);
        boolean z16 = K6().onKeyDown(i16, keyEvent) || super.onKeyDown(i16, keyEvent);
        ie0.a.i(z16, this, "com/tencent/mm/plugin/voip/ui/VideoActivity", "com/tencent/mm/plugin/voip/ui/VideoActivity", "onKeyDown", "(ILandroid/view/KeyEvent;)Z");
        return z16;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        K6().onNewIntent(intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        K6().onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        K6().onPostResume();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        K6().onRequestPermissionsResult(i16, strArr, iArr);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        K6().onResume();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        K6().onStart();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        K6().onStop();
        super.onStop();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean onSwipeBackFinish() {
        super.onSwipeBackFinish();
        K6().onSwipeBackFinish();
        K6().onStop();
        return true;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
        super.onTrimMemory(i16);
        K6().onTrimMemory(i16);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onUserLeaveHint() {
        if (K6().onUserLeaveHint()) {
            return;
        }
        super.onUserLeaveHint();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public View provideCustomActivityContentView() {
        return K6().provideCustomActivityContentView();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i16) {
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voip_pad_mode_landscape_forbily_enable, false)) {
            if (Build.VERSION.SDK_INT != 26) {
                super.setRequestedOrientation(i16);
                return;
            }
            try {
                super.setRequestedOrientation(i16);
                return;
            } catch (Exception unused) {
                m2.s("MicroMsg.Voip.VideoActivity", "setRequestedOrientation() couldn't be called successfully", null);
                return;
            }
        }
        try {
            if (Settings.Global.getInt(getContentResolver(), "dynamic_device_characteristics") == 1) {
                m2.j("pad_mode_landscape_forbily", "super.setRequestedOrientation LANDSCAPE", null);
                super.setRequestedOrientation(0);
            } else {
                m2.j("pad_mode_landscape_forbily", "super.setRequestedOrientation PORTRAIT", null);
                super.setRequestedOrientation(1);
            }
        } catch (Exception unused2) {
            m2.e("pad_mode_landscape_forbily", "super.setRequestedOrientation FAILED", null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setScreenEnable(boolean z16) {
        super.setScreenEnable(z16);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        K6().importUIComponents(hashSet);
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void u() {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void x1() {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void y(int i16) {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void z(boolean z16) {
    }
}
