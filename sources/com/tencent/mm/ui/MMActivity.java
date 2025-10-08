package com.tencent.mm.ui;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.AlbumChooserView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@tw4.a(0)
/* loaded from: classes12.dex */
public abstract class MMActivity extends MMFragmentActivity implements com.tencent.mm.plugin.appbrand.widget.input.w4, com.tencent.mm.ui.widget.dialog.i, tw4.b1 {
    private static final int ANDROID_API_LEVEL_11 = 11;
    protected static final int DEFAULT_TOAST_TIME = 3000;
    public static final String FLAG_OVERRIDE_ENTER_ANIMATION = "MMActivity.OverrideEnterAnimation";
    public static final String FLAG_OVERRIDE_EXIT_ANIMATION = "MMActivity.OverrideExitAnimation";
    private static final String NAV_BAR_HEIGHT_LANDSCAPE_RES_NAME = "navigation_bar_height_landscape";
    private static final String NAV_BAR_HEIGHT_RES_NAME = "navigation_bar_height";
    private static final String SHOW_NAV_BAR_RES_NAME = "config_showNavigationBar";
    private static final String TAG = "MicroMsg.MMActivity";
    private static final String TAG2 = "MicroMsg.INIT";
    private static String sNavBarOverride;
    private byte _hellAccFlag_;
    String className;
    private Resources customResources;
    private GestureDetector gestureDetector;
    private Resources mBaseResources;
    private Resources mForceBaseResources;
    private Resources mForceNewResources;
    private Resources mForceOldResources;
    private Resources mNewResources;
    private Resources mOldResources;
    private View mSelfNavigationBar;
    protected boolean landscapeMode = false;
    private boolean mIsPaused = false;
    protected y9 mController = new s9(this);
    boolean fixStatusbar = false;
    boolean transparentTheme = false;
    boolean customfixStatusbar = false;
    protected ViewGroup mWrappingFrame = null;
    private boolean mIsStopped = false;
    private final Map<x9, Object> mConfigChangedListeners = new t0.b();
    private boolean updateResource = false;
    private boolean updateNewResource = false;
    private boolean updateForceResource = false;
    private long lastOnResumeTicks = 0;
    private long lastOnPauseTicks = 0;
    private long lastBrowseTime = 0;
    List<w9> onBackPressListeners = new ArrayList();

    static {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class);
            declaredMethod.setAccessible(true);
            sNavBarOverride = (String) declaredMethod.invoke(null, "qemu.hw.mainkeys");
        } catch (Throwable unused) {
            sNavBarOverride = null;
        }
    }

    public static Locale initLanguage(Context context) {
        return y9.R(context);
    }

    public static void setMainProcess() {
        y9.f199219u0 = true;
    }

    public <T> T $(int i16) {
        return (T) findViewById(i16);
    }

    public int J6() {
        return getActionbarColor();
    }

    public void activateBroadcast(boolean z16) {
        this.mController.e(z16);
    }

    @Deprecated
    public boolean activityHasDestroyed() {
        return isDestroyed();
    }

    public void addDialog(Dialog dialog) {
        y9 y9Var = this.mController;
        if (dialog == null) {
            y9Var.getClass();
            return;
        }
        if (y9Var.E == null) {
            y9Var.E = new ArrayList();
        }
        y9Var.E.add(dialog);
    }

    public void addIconOptionMenu(int i16, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.i(i16, i17, "", false, onMenuItemClickListener, null, xa.NORMAL);
    }

    public void addOnBackPressListener(w9 w9Var) {
        if (this.onBackPressListeners.contains(w9Var)) {
            return;
        }
        this.onBackPressListeners.add(w9Var);
    }

    public void addOnConfigurationChangedListener(x9 x9Var) {
        if (x9Var != null) {
            this.mConfigChangedListeners.put(x9Var, this);
        }
    }

    public void addSearchMenu(boolean z16, com.tencent.mm.ui.tools.k7 k7Var) {
        this.mController.j(z16, k7Var);
    }

    public void addTextOptionMenu(int i16, String str, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.i(i16, 0, str, false, onMenuItemClickListener, null, xa.NORMAL);
    }

    public void applyHalfScreenActionbarHeight() {
        int dimension = (int) getResources().getDimension(R.dimen.dn);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.hwa);
        if (frameLayout != null) {
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = dimension;
        }
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.hvf);
        if (frameLayout2 != null) {
            frameLayout2.getLayoutParams().height = dimension;
        }
        View viewFindViewById = findViewById(R.id.coz);
        if (viewFindViewById != null) {
            ((RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams()).addRule(15, -1);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public boolean callBackMenu() {
        return this.mController.k();
    }

    @Deprecated
    public void customfixStatusbar(boolean z16) {
        this.customfixStatusbar = z16;
    }

    public void dealContentView(View view) {
        setContentView(view);
    }

    public void dispatchOnConfigurationChanged(Configuration configuration) {
        if (this.mConfigChangedListeners.isEmpty()) {
            return;
        }
        for (x9 x9Var : (x9[]) this.mConfigChangedListeners.keySet().toArray(new x9[this.mConfigChangedListeners.size()])) {
            x9Var.onConfigurationChanged(configuration);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.gestureDetector;
        if (gestureDetector != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Collections.reverse(arrayList);
            ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/ui/MMActivity", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/ui/MMActivity", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void enableBackMenu(boolean z16) {
        y9 y9Var = this.mController;
        wa waVar = y9Var.B;
        if (waVar == null || waVar.f197813f == z16) {
            return;
        }
        waVar.f197813f = z16;
        y9Var.N0();
    }

    public void enableOptionMenu(boolean z16) {
        this.mController.p(true, -1, z16);
    }

    public void expendActionbar() {
        int i16;
        int i17;
        y9 y9Var = this.mController;
        if (!y9Var.e0() && (i16 = y9Var.f199260s0) < (i17 = y9Var.X)) {
            ValueAnimator duration = ValueAnimator.ofInt(i16, i17).setDuration(200L);
            duration.addUpdateListener(new na(y9Var));
            duration.start();
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        int iG = com.tencent.mm.sdk.platformtools.c2.g(getIntent(), MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, -1);
        int iG2 = com.tencent.mm.sdk.platformtools.c2.g(getIntent(), "MMActivity.OverrideExitAnimation", -1);
        if (iG != -1) {
            super.overridePendingTransition(iG, iG2);
        }
    }

    @Deprecated
    public void fixStatusbar(boolean z16) {
        this.fixStatusbar = z16;
    }

    public boolean fromFullScreenActivity() {
        return false;
    }

    public void fullScreenNoTitleBar(boolean z16) {
        this.mController.t(z16);
    }

    public void fullScreenWithTitleBar(boolean z16) {
        y9 y9Var = this.mController;
        if (z16) {
            y9Var.f199259s.getWindow().setFlags(1024, 1024);
        } else {
            y9Var.f199259s.getWindow().clearFlags(1024);
        }
    }

    public int getActionbarColor() {
        return this.mController.u();
    }

    public long getActivityBrowseTimeMs() {
        long jElapsedRealtime;
        long j16;
        long j17 = this.lastOnPauseTicks;
        if (j17 != 0) {
            jElapsedRealtime = j17 - this.lastOnResumeTicks;
            j16 = this.lastBrowseTime;
        } else {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.lastOnResumeTicks;
            j16 = this.lastBrowseTime;
        }
        long j18 = jElapsedRealtime + j16;
        if (j18 < 0) {
            com.tencent.mm.sdk.platformtools.m2.s(TAG, "%d get activity browse time is error, may be something warn here.[%d %d %d %d]", Integer.valueOf(hashCode()), Long.valueOf(j18), Long.valueOf(this.lastOnResumeTicks), Long.valueOf(this.lastOnPauseTicks), Long.valueOf(this.lastBrowseTime));
        }
        hashCode();
        return j18;
    }

    public View getBodyView() {
        return this.mController.f199225b;
    }

    public p55.j getBounceView() {
        return this.mController.f199263u;
    }

    public String getCallerPackage() {
        String packageName;
        Uri referrer;
        ComponentName callingActivity = getCallingActivity();
        if (callingActivity != null) {
            packageName = callingActivity.getPackageName();
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "get calling activity, %s", packageName);
        } else {
            packageName = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(packageName)) {
            try {
                Object objA = new xn.b(this, "mReferrer", null).a();
                if (objA != null) {
                    packageName = (String) objA;
                }
                com.tencent.mm.sdk.platformtools.m2.j(TAG, "get referrer, %s", packageName);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n(TAG, e16, "get mReferrer error", new Object[0]);
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(packageName) || (referrer = getReferrer()) == null) {
            return packageName;
        }
        String authority = referrer.getAuthority();
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "get referrer, %s", authority);
        return authority;
    }

    public final View getContentView() {
        return this.mController.w();
    }

    public AppCompatActivity getContext() {
        return this.mController.x();
    }

    public y9 getController() {
        return this.mController;
    }

    public int getCurrentActionbarHeight() {
        return this.mController.f199260s0;
    }

    public int getCustomBounceId() {
        return -1;
    }

    public int getForceOrientation() {
        return -1;
    }

    public int getForceUIMode() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.w4
    public Activity getHostActivity() {
        return this;
    }

    public ot4.b getIdentString() {
        return new ot4.b("");
    }

    public abstract int getLayoutId();

    public View getLayoutView() {
        return null;
    }

    public TextView getMMSubTitle() {
        return this.mController.M;
    }

    public CharSequence getMMTitle() {
        return this.mController.E();
    }

    public TextView getMMTitleView() {
        return this.mController.G;
    }

    public WeImageView getMabBackBtn() {
        return this.mController.f199222J;
    }

    public tw4.g4 getMenu() {
        com.tencent.mm.ui.tools.e eVar = this.mController.D;
        if (eVar == null || !eVar.f197094c) {
            return null;
        }
        return eVar.f197095d;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Context baseContext = getBaseContext();
        if (baseContext == null) {
            com.tencent.mm.sdk.platformtools.m2.o(TAG, "no base context!!", new Object[0]);
            return super.getResources();
        }
        if (getForceUIMode() != 0) {
            if (!this.updateNewResource || this.mNewResources == null) {
                this.mBaseResources = baseContext.getResources();
                this.mOldResources = super.getResources();
                this.mBaseResources.getConfiguration().updateFrom(this.mOldResources.getConfiguration());
                this.mNewResources = new js4.u(this.mBaseResources, getForceUIMode(), js4.e.d());
                this.updateNewResource = true;
            }
            return this.mNewResources;
        }
        if (!this.updateResource || this.customResources == null) {
            Resources resources = baseContext.getResources();
            Resources resources2 = super.getResources();
            this.customResources = resources2;
            if ((resources2 instanceof js4.i) && resources != null) {
                js4.i iVar = (js4.i) resources2;
                Configuration configurationB = iVar.f284046e.b(resources.getConfiguration());
                js4.j.b(configurationB, oj.E(this.customResources));
                iVar.getConfiguration().updateFrom(configurationB);
                this.customResources = iVar;
                this.updateResource = true;
            }
        }
        return this.customResources;
    }

    public int getStatusBarHeight(int i16) {
        ViewGroup viewGroup = this.mWrappingFrame;
        return viewGroup instanceof s35.h ? ((s35.h) viewGroup).getDrawnStatusBarHeight() : nk.i(this, i16);
    }

    public int getStreamMaxVolume(int i16) {
        return this.mController.f199237h.getStreamMaxVolume(i16);
    }

    public int getStreamVolume(int i16) {
        return this.mController.f199237h.getStreamVolume(i16);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity
    public androidx.appcompat.app.b getSupportActionBar() {
        return y45.g0.N(super.getSupportActionBar());
    }

    public int getTitleLocation() {
        androidx.appcompat.app.b bVar = this.mController.F;
        if (bVar == null) {
            return 0;
        }
        return bVar.l();
    }

    public void hideActionBarOperationArea() {
        y9 y9Var = this.mController;
        if (y9Var != null) {
            y9Var.H();
        }
    }

    public void hideActionbarLine() {
        y9 y9Var = this.mController;
        if (y9Var.G() != null) {
            y9Var.G().G(0.0f);
        }
    }

    public void hideAllManagedDialogs() {
        this.mController.I();
    }

    public void hideTitleView() {
        this.mController.K();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void hideVKB() {
        this.mController.L();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.w4
    public boolean hideVKBHavingResult() {
        return this.mController.L();
    }

    public void initActionBarOperationArea() {
        y9 y9Var = this.mController;
        if (y9Var != null) {
            View view = y9Var.Z;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MMActivityController", "initActionBarOperationArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/MMActivityController", "initActionBarOperationArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = y9Var.H;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/MMActivityController", "initActionBarOperationArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/MMActivityController", "initActionBarOperationArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    public void initActionBarOperationAreaTxt(String str) {
        AlbumChooserView albumChooserView;
        y9 y9Var = this.mController;
        if (y9Var == null || (albumChooserView = y9Var.f199224a0) == null) {
            return;
        }
        albumChooserView.f197853d.setText(str);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public void initSwipeBack() {
        super.initSwipeBack();
        if (getSwipeBackLayout() == null || getSwipeBackLayout().getChildCount() <= 0) {
            return;
        }
        View childAt = getSwipeBackLayout().getChildAt(0);
        getSwipeBackLayout().removeView(childAt);
        if (this.fixStatusbar) {
            this.mWrappingFrame = new s35.h(this);
        } else {
            this.mWrappingFrame = new FrameLayout(this);
        }
        this.mWrappingFrame.addView(childAt, new FrameLayout.LayoutParams(-1, -1));
        getSwipeBackLayout().addView(this.mWrappingFrame);
        getSwipeBackLayout().setContentView(this.mWrappingFrame);
    }

    @Deprecated
    public void initView() {
    }

    public boolean isActionbarCenterLayoutMode() {
        return true;
    }

    public boolean isActionbarMenuUseOriginalSys() {
        return false;
    }

    public boolean isForceFixStatusBar() {
        return false;
    }

    public boolean isHideVKBWhenScroll() {
        return false;
    }

    public boolean isLayoutInDecorView() {
        return false;
    }

    public boolean isOptionMenuEnable(int i16) {
        Iterator it = this.mController.C.iterator();
        while (it.hasNext()) {
            wa waVar = (wa) it.next();
            if (waVar.f197808a == i16) {
                return waVar.f197813f;
            }
        }
        return false;
    }

    public boolean isOptionMenuShow(int i16) {
        Iterator it = this.mController.C.iterator();
        while (it.hasNext()) {
            wa waVar = (wa) it.next();
            if (waVar.f197808a == i16) {
                return waVar.f197814g;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isPaused() {
        return this.mIsPaused;
    }

    public boolean isScreenEnable() {
        return this.mController.f199239i;
    }

    public boolean isShowDialog() {
        ArrayList arrayList = this.mController.E;
        if (arrayList == null) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((Dialog) it.next()).isShowing()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSingleTitleView() {
        y9 y9Var = this.mController;
        androidx.appcompat.app.b bVar = y9Var.F;
        return (bVar == null || bVar.j() == null || y9Var.F.j().findViewById(R.id.em) == null) ? false : true;
    }

    public boolean isStopped() {
        return this.mIsStopped;
    }

    public boolean isTitleShowing() {
        androidx.appcompat.app.b bVar = this.mController.F;
        if (bVar == null) {
            return false;
        }
        return bVar.q();
    }

    public int keyboardState() {
        return this.mController.f199244k0;
    }

    public void makeActionBarOperationAreaToCenter() {
        View view;
        y9 y9Var = this.mController;
        if (y9Var == null || (view = y9Var.Z) == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.setMargins(0, layoutParams.topMargin, 0, layoutParams.bottomMargin);
        layoutParams.addRule(13);
    }

    public void mmSetOnActivityResultCallback(v9 v9Var) {
        super.setMMOnFragmentActivityResult(v9Var);
    }

    public void mmStartActivityForResult(v9 v9Var, Intent intent, int i16) {
        super.mmStartActivityForResult((qc) v9Var, intent, i16);
    }

    public boolean needResetStatusBarColorOnActivityCreate() {
        return true;
    }

    public boolean needShowIdcError() {
        return true;
    }

    public boolean noActionBar() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Iterator<w9> it = this.onBackPressListeners.iterator();
        while (it.hasNext()) {
            if (it.next().onBackPressed()) {
                return;
            }
        }
        super.onBackPressed();
    }

    public void onBusinessPermissionDenied(String str) {
        finish();
    }

    public void onBusinessPermissionGranted(String str) {
        if (getCallingActivity() != null) {
            recreate();
            return;
        }
        finish();
        overridePendingTransition(0, 0);
        com.tencent.mm.sdk.platformtools.x3.i(new u9(this), 50L);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        dispatchOnConfigurationChanged(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x009e  */
    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r4) {
        /*
            r3 = this;
            boolean r0 = r3.customfixStatusbar
            r1 = 1
            if (r0 != 0) goto L7
            r3.fixStatusbar = r1
        L7:
            com.tencent.mm.ui.y9 r0 = r3.getController()
            r2 = 2131492964(0x7f0c0064, float:1.8609395E38)
            r0.f199240i0 = r2
            super.onCreate(r4)
            boolean r4 = r3.getL()
            r0 = 0
            if (r4 == 0) goto L22
            boolean r4 = r3.isForceFixStatusBar()
            if (r4 != 0) goto L22
            r3.fixStatusbar = r0
        L22:
            com.tencent.mm.ui.y9 r4 = r3.mController
            android.content.Context r2 = r3.getApplicationContext()
            r4.f0(r2, r3)
            r3.initNavigationSwipeBack()
            boolean r4 = r3.noActionBar()
            if (r4 != 0) goto L52
            android.content.res.Resources r4 = r3.getResources()
            r2 = 2131101905(0x7f0608d1, float:1.7816233E38)
            int r4 = r4.getColor(r2)
            r3.setActionbarColor(r4)
            r4 = 2131165220(0x7f070024, float:1.794465E38)
            int r4 = is4.a.f(r3, r4)
            float r4 = (float) r4
            float r2 = is4.a.m(r3)
            float r4 = r4 * r2
            r3.setMMTitleSize(r4)
        L52:
            v55.c1 r4 = v55.c1.f378898a
            com.tencent.mm.repairer.config.global.RepairerConfigGlobalToastActivityName r2 = new com.tencent.mm.repairer.config.global.RepairerConfigGlobalToastActivityName
            r2.<init>()
            int r4 = r4.g(r2)
            if (r4 != r1) goto L6e
            java.lang.Class r4 = r3.getClass()
            java.lang.String r4 = r4.getSimpleName()
            android.widget.Toast r4 = tw4.u7.makeText(r3, r4, r0)
            r4.show()
        L6e:
            boolean r4 = r3.isHideVKBWhenScroll()
            if (r4 == 0) goto L80
            android.view.GestureDetector r4 = new android.view.GestureDetector
            com.tencent.mm.ui.t9 r1 = new com.tencent.mm.ui.t9
            r1.<init>(r3)
            r4.<init>(r3, r1)
            r3.gestureDetector = r4
        L80:
            android.view.Window r4 = r3.getWindow()
            android.view.View r4 = r4.getDecorView()
            boolean r1 = r3.fixStatusbar
            r2 = 0
            if (r1 == 0) goto L9e
            boolean r1 = r4 instanceof android.view.ViewGroup
            if (r1 == 0) goto L9e
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r1 = r4.getChildCount()
            if (r1 <= 0) goto L9e
            android.view.View r4 = r4.getChildAt(r0)
            goto Lb4
        L9e:
            boolean r4 = r3.fixStatusbar
            if (r4 != 0) goto Lb3
            android.view.ViewGroup r4 = r3.mWrappingFrame
            if (r4 == 0) goto Lb3
            int r4 = r4.getChildCount()
            if (r4 <= 0) goto Lb3
            android.view.ViewGroup r4 = r3.mWrappingFrame
            android.view.View r4 = r4.getChildAt(r0)
            goto Lb4
        Lb3:
            r4 = r2
        Lb4:
            if (r4 == 0) goto Lcb
            java.lang.Class<w50.i> r1 = w50.i.class
            bv4.m r1 = bv4.n0.c(r1)
            w50.i r1 = (w50.i) r1
            w50.j r1 = (w50.j) r1
            r93.c r1 = r1.da(r3)
            if (r1 == 0) goto Lcb
            com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC r1 = (com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC) r1
            r1.E3(r4, r2, r0)
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.MMActivity.onCreate(android.os.Bundle):void");
    }

    public void onCreateBeforeSetContentView() {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        try {
            if (this.mController.h0(menu)) {
                return true;
            }
            return super.onCreateOptionsMenu(menu);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(TAG, e16, "onCreateOptionsMenu", new Object[0]);
            return false;
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        y9 y9Var = this.mController;
        y9Var.f199238h0.dead();
        y9Var.I();
        mt4.a.b(this);
        this.mConfigChangedListeners.clear();
    }

    public void onDialogDismiss(Dialog dialog) {
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (this.mController.i0(i16, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        boolean z16;
        y9 y9Var = this.mController;
        y9Var.getClass();
        if (i16 == 82 && keyEvent.getAction() == 1) {
            wa waVar = y9Var.f199246l0;
            if (waVar != null && waVar.f197813f) {
                y9Var.l(y9Var.f199248m0, waVar);
            }
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            return true;
        }
        try {
            return super.onKeyUp(i16, keyEvent);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(TAG, e16, "java.lang.IllegalStateException: Can not perform this action after onSaveInstanceState", new Object[0]);
            return true;
        }
    }

    public void onKeyboardStateChanged() {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return this.mController.k0(menuItem);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        System.currentTimeMillis();
        mj.a(2, this.className);
        this.mIsPaused = true;
        super.onPause();
        y9 y9Var = this.mController;
        y9Var.e(false);
        y9Var.f199238h0.dead();
        isFinishing();
        System.currentTimeMillis();
        hashCode();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.lastOnPauseTicks = SystemClock.elapsedRealtime();
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        this.mController.l0(menu);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        System.currentTimeMillis();
        mj.a(1, this.className);
        this.mIsPaused = false;
        super.onResume();
        System.currentTimeMillis();
        this.mController.m0();
        System.currentTimeMillis();
        hashCode();
        long j16 = this.lastOnPauseTicks;
        long j17 = this.lastOnResumeTicks;
        if (j16 > j17) {
            this.lastBrowseTime += j16 - j17;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.lastOnResumeTicks = SystemClock.elapsedRealtime();
        this.lastOnPauseTicks = 0L;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (isCallSuperOnSaveInstanceState()) {
            super.onSaveInstanceState(bundle);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        setMMOrientation();
        this.mIsStopped = false;
        super.onStart();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        this.mIsStopped = true;
        super.onStop();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        if (!onSwipeBackFinish()) {
            this.mController.k();
        }
        super.onSwipeBack();
    }

    public boolean onSwipeBackFinish() {
        return false;
    }

    public void playActionBarOperationAreaAnim() {
        AlbumChooserView albumChooserView;
        y9 y9Var = this.mController;
        if (y9Var == null || (albumChooserView = y9Var.f199224a0) == null || albumChooserView.f197855f) {
            return;
        }
        albumChooserView.f197855f = true;
        albumChooserView.f197854e.animate().rotationBy(180.0f).setDuration(200L).withEndAction(new y45.b(albumChooserView)).start();
    }

    public View provideCustomActivityContentView() {
        return null;
    }

    public void removeAllOptionMenu() {
        y9 y9Var = this.mController;
        LinkedList linkedList = y9Var.C;
        if (linkedList.isEmpty()) {
            return;
        }
        linkedList.clear();
        y9Var.N0();
    }

    public void removeOnBackPressListener(w9 w9Var) {
        if (this.onBackPressListeners.contains(w9Var)) {
            this.onBackPressListeners.remove(w9Var);
        }
    }

    public void removeOnConfigurationChangedListener(x9 x9Var) {
        if (x9Var != null) {
            this.mConfigChangedListeners.remove(x9Var);
        }
    }

    public boolean removeOptionMenu(int i16) {
        return this.mController.o0(i16);
    }

    public void removeSearchMenu() {
        y9 y9Var = this.mController;
        y9Var.f199261t.getString(R.string.y8);
        y9Var.o0(R.id.jha);
        y9Var.N0();
    }

    public void setActionBarOperationAreaClickListener(y45.d dVar) {
        AlbumChooserView albumChooserView;
        y9 y9Var = this.mController;
        if (y9Var == null || (albumChooserView = y9Var.f199224a0) == null) {
            return;
        }
        albumChooserView.setOnAlbumChooserViewClick(dVar);
    }

    public void setActionbarColor(int i16) {
        this.mController.q0(i16);
        if (getCustomBounceId() != -1 || getBounceView() == null) {
            return;
        }
        getBounceView().setStart2EndBgColorByActionBar(i16);
    }

    public void setActionbarElementColor(int i16) {
        this.mController.r0(i16);
    }

    public void setActionbarFrosted(boolean z16) {
        if (z16) {
            this.mController.o(50, R.color.agi, 94);
        } else {
            this.mController.n();
        }
    }

    public void setActionbarHeight(int i16) {
        this.mController.s0(i16, false);
    }

    public void setBackBtn(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.t0(onMenuItemClickListener, 0);
    }

    public void setBackBtnColorFilter(int i16) {
        y9 y9Var = this.mController;
        WeImageView weImageView = y9Var.f199222J;
        if (weImageView != null) {
            weImageView.setIconColor(y9Var.f199261t.getResources().getColor(i16));
        }
    }

    public void setBackBtnVisible(boolean z16) {
        this.mController.u0(z16);
    }

    public void setBackGroundColorResource(int i16) {
        this.mController.v0(i16);
    }

    public final void setBodyView(int i16) {
        this.mController.w0(i16);
    }

    public void setBounceEnabled(boolean z16) {
        y9 y9Var = this.mController;
        y9Var.f199264v = z16;
        p55.j jVar = y9Var.f199263u;
        if (jVar != null) {
            jVar.setBounceEnabled(z16);
        }
    }

    public void setContentViewVisibility(int i16) {
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/ui/MMActivity", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/ui/MMActivity", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (i16 == 0) {
            showTitleView();
        } else {
            hideTitleView();
        }
    }

    public void setCurController(y9 y9Var) {
        this.mController = y9Var;
    }

    public void setIconAlpha(float f16) {
        y9 y9Var = this.mController;
        View view = y9Var.I;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MMActivityController", "setIconAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/ui/MMActivityController", "setIconAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            if (f16 == 0.0f) {
                y9Var.I.setEnabled(false);
            } else {
                y9Var.I.setEnabled(true);
            }
        }
        WeImageView weImageView = y9Var.T;
        if (weImageView != null) {
            weImageView.setAlpha(f16);
            if (f16 == 0.0f) {
                y9Var.T.setEnabled(false);
            } else {
                y9Var.T.setEnabled(true);
            }
        }
    }

    public void setIsDarkActionbarBg(boolean z16) {
        y9 y9Var = this.mController;
        y9Var.Q = z16;
        y9Var.O0(z16);
        y9Var.P0();
    }

    public void setLightNavigationbarIcon() {
        View decorView = this.mController.f199259s.getWindow().getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
    }

    public void setMMNormalView() {
        y9 y9Var = this.mController;
        if (y9Var.f199261t != null) {
            y9Var.O(y9Var.f199259s);
        }
    }

    public void setMMOrientation() {
        if (getForceOrientation() != -1) {
            setRequestedOrientation(getForceOrientation());
            return;
        }
        this.landscapeMode = getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getBoolean("settings_landscape_mode", false);
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_SUPPORT_ORIENTATION", false);
        if (this.landscapeMode || booleanExtra) {
            vd.c(1);
            setRequestedOrientation(-1);
        } else {
            vd.c(0);
            setRequestedOrientation(1);
        }
    }

    public void setMMSingleTitle(String str) {
        this.mController.z0(str, null);
    }

    public void setMMSubTitle(String str) {
        this.mController.B0(str);
    }

    @Deprecated
    public void setMMSubTitleColor(int i16) {
        TextView textView;
        y9 y9Var = this.mController;
        if (y9Var.F == null || (textView = y9Var.M) == null) {
            return;
        }
        textView.setTextColor(i16);
        y9Var.f199254p0 = i16;
    }

    public void setMMSubTitleSize(float f16) {
        TextView textView;
        y9 y9Var = this.mController;
        if (y9Var.F == null || (textView = y9Var.M) == null) {
            return;
        }
        textView.setTextSize(0, f16);
    }

    public void setMMTitle(String str) {
        super.setTitle(str);
        this.mController.D0(str);
    }

    public void setMMTitleColor(int i16) {
        y9 y9Var = this.mController;
        if (y9Var.F == null) {
            return;
        }
        y9Var.G.setTextColor(i16);
    }

    public void setMMTitleSize(float f16) {
        TextView textView;
        y9 y9Var = this.mController;
        if (y9Var.F == null || (textView = y9Var.G) == null) {
            return;
        }
        textView.setTextSize(0, f16);
    }

    public void setMMTitleVisibility(int i16) {
        this.mController.E0(i16);
    }

    public void setNavigationbarColor(int i16) {
        this.mController.F0(i16);
    }

    public void setProgressIcon(int i16) {
        y9 y9Var = this.mController;
        if (y9Var.F == null) {
            return;
        }
        y9Var.L.setIndeterminateDrawable(y9Var.x().getDrawable(i16));
    }

    public void setProgressVisibility(int i16) {
        y9 y9Var = this.mController;
        if (y9Var.F == null) {
            return;
        }
        y9Var.L.setVisibility(i16);
    }

    @Deprecated
    public void setRedDotVisibilty(int i16) {
    }

    public void setScreenEnable(boolean z16) {
        this.mController.G0(z16);
    }

    public void setSelfNavigationBarColor(int i16) {
        if (!nk.f(getContext())) {
            com.tencent.mm.sdk.platformtools.m2.s(TAG, "has not NavigationBar!", null);
            return;
        }
        if (this.mSelfNavigationBar == null) {
            this.mSelfNavigationBar = new View(getContext());
            ((ViewGroup) getWindow().getDecorView()).addView(this.mSelfNavigationBar);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nk.c(getContext()));
        layoutParams.gravity = 80;
        this.mSelfNavigationBar.setLayoutParams(layoutParams);
        this.mSelfNavigationBar.setBackgroundColor(i16);
        View view = this.mSelfNavigationBar;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MMActivity", "setSelfNavigationBarColor", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/MMActivity", "setSelfNavigationBarColor", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void setSelfNavigationBarVisible(int i16) {
        View view = this.mSelfNavigationBar;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MMActivity", "setSelfNavigationBarVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/MMActivity", "setSelfNavigationBarVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void setSmartGalleryEntryVisibility(boolean z16) {
        y9 y9Var = this.mController;
        if (y9Var != null) {
            y9Var.f199267y = z16;
            y9Var.N0();
        }
    }

    public void setTitleAlpha(float f16) {
        TextView textView = this.mController.G;
        if (textView != null) {
            textView.setAlpha(f16);
        }
    }

    public void setTitleBarClickListener(Runnable runnable, Runnable runnable2) {
        y9 y9Var = this.mController;
        androidx.appcompat.app.b bVar = y9Var.F;
        if (bVar == null || bVar.j() == null) {
            return;
        }
        y9Var.F.j().setOnClickListener(new ha(y9Var, runnable, runnable2));
    }

    public void setTitleBarDoubleClickListener(Runnable runnable) {
        y9 y9Var = this.mController;
        androidx.appcompat.app.b bVar = y9Var.F;
        if (bVar == null || runnable == null) {
            return;
        }
        bVar.j().setOnClickListener(new ga(y9Var, runnable));
    }

    @Deprecated
    public void setTitleClickAction(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
    }

    public void setTitleDividerColor(int i16) {
        this.mController.getClass();
    }

    public void setTitleDividerVis(boolean z16) {
        this.mController.getClass();
    }

    public void setTitleForceNotifyIconVisibility(int i16) {
        this.mController.Y0();
    }

    public void setTitleLogo(int i16, int i17) {
        this.mController.I0(i16, i17);
    }

    public void setTitleMuteIconVisibility(int i16) {
        y9 y9Var = this.mController;
        y9Var.getClass();
        y9Var.f199255q = i16 == 0;
        y9Var.Y0();
    }

    public void setTitlePhoneIconVisibility(int i16) {
        y9 y9Var = this.mController;
        y9Var.getClass();
        y9Var.f199257r = i16 == 0;
        y9Var.Y0();
    }

    public void setTitleVisibility(int i16) {
        this.mController.J0(i16);
    }

    @Deprecated
    public void setToTop(View.OnClickListener onClickListener) {
    }

    public void setTransparentTheme(boolean z16) {
        this.transparentTheme = z16;
    }

    public void showActionbarLine() {
        y9 y9Var = this.mController;
        if (y9Var.G() != null) {
            y9Var.G().G(1.0f);
        }
    }

    public void showHomeBtn(boolean z16) {
        this.mController.K0(z16);
    }

    public void showMMLogo() {
        y9 y9Var = this.mController;
        y9Var.f199222J.setVisibility(8);
        View view = y9Var.I;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MMActivityController", "showMMLogo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/MMActivityController", "showMMLogo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void showOptionMenu(boolean z16) {
        this.mController.L0(true, -1, z16);
    }

    public void showTitleView() {
        androidx.appcompat.app.b bVar = this.mController.F;
        if (bVar == null) {
            return;
        }
        bVar.L();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void showVKB() {
        y9.M0(this.mController.f199259s);
    }

    public void startActivity(Class<?> cls) {
        Intent intent = new Intent();
        intent.setClass(this, cls);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/MMActivity", "startActivity", "(Ljava/lang/Class;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/ui/MMActivity", "startActivity", "(Ljava/lang/Class;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet<Class<? extends UIComponent>> hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(dw4.p0.class);
        hashSet.add(r35.e.class);
        ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).aa(this, hashSet);
    }

    public void supportLightStatusBar() {
        View decorView = this.mController.f199259s.getWindow().getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
    }

    public void triggerActivityResult(int i16, int i17, Intent intent) {
        onActivityResult(i16, i17, intent);
    }

    public void updataStatusBarIcon(boolean z16) {
        this.mController.O0(z16);
    }

    public void updateActionBarOperationAreaTxt(String str) {
        AlbumChooserView albumChooserView;
        y9 y9Var = this.mController;
        if (y9Var == null || (albumChooserView = y9Var.f199224a0) == null || albumChooserView.f197855f) {
            return;
        }
        albumChooserView.f197855f = true;
        albumChooserView.f197854e.animate().rotationBy(180.0f).setDuration(200L).withEndAction(new y45.c(albumChooserView, str)).start();
    }

    public void updateBackBtn(Drawable drawable) {
        this.mController.Q0(drawable);
    }

    public void updateDescription(String str) {
        this.mController.R0(str);
    }

    public void updateOptionMenuIcon(int i16, int i17) {
        this.mController.T0(i16, i17);
    }

    public void updateOptionMenuListener(int i16, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener) {
        wa waVarF = this.mController.F(i16);
        if (waVarF != null) {
            waVarF.f197821n = onMenuItemClickListener;
            waVarF.f197822o = onLongClickListener;
        }
    }

    public void updateOptionMenuRedDot(int i16, boolean z16) {
        this.mController.U0(i16, z16);
    }

    public void updateOptionMenuRightButtonColor(int i16, int i17, int i18, int i19, int i26, boolean z16) {
        y9 y9Var = this.mController;
        wa waVarF = y9Var.F(i16);
        if ((waVarF == null || (waVarF.f197824q == i17 && waVarF.f197825r == i18 && waVarF.f197826s == i19 && waVarF.f197827t == i26)) && waVarF.f197828u == z16) {
            return;
        }
        waVarF.f197824q = i17;
        waVarF.f197825r = i18;
        waVarF.f197826s = i19;
        waVarF.f197827t = i26;
        waVarF.f197828u = z16;
        y9Var.N0();
    }

    public void updateOptionMenuStyle(int i16, xa xaVar) {
        y9 y9Var = this.mController;
        wa waVarF = y9Var.F(i16);
        if (waVarF != null) {
            waVarF.f197819l = xaVar;
            y9Var.N0();
        }
    }

    public void updateOptionMenuText(int i16, String str) {
        this.mController.V0(i16, str);
    }

    public void updateStatusBarAndActionBarIconColor() {
        y9 y9Var = this.mController;
        y9Var.S0();
        y9Var.O0(y9Var.Q);
        y9Var.P0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "updateStatusBarAndActionBarIconColor: isDarkActionBar = %s", Boolean.valueOf(y9Var.Q));
    }

    public static Locale initLanguage(Context context, String str) {
        if (str.equals("language_default")) {
            com.tencent.mm.sdk.platformtools.k2.t(context, Locale.ENGLISH);
            return Locale.getDefault();
        }
        Locale localeR = com.tencent.mm.sdk.platformtools.k2.r(str);
        com.tencent.mm.sdk.platformtools.k2.t(context, localeR);
        return localeR;
    }

    public void fullScreenNoTitleBar(boolean z16, long j16) {
        y9 y9Var = this.mController;
        Runnable runnable = y9Var.f199252o0;
        Runnable runnable2 = y9Var.f199250n0;
        com.tencent.mm.sdk.platformtools.q3 q3Var = y9Var.f199266x;
        if (!z16) {
            y9Var.f199259s.getWindow().clearFlags(1024);
            q3Var.removeCallbacks(runnable2);
            q3Var.removeCallbacks(runnable);
            q3Var.postDelayed(runnable, j16);
            return;
        }
        androidx.appcompat.app.b bVar = y9Var.F;
        if (bVar != null) {
            bVar.o();
        }
        q3Var.removeCallbacks(runnable);
        q3Var.removeCallbacks(runnable2);
        q3Var.postDelayed(runnable2, j16);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void hideVKB(View view) {
        this.mController.N(view);
    }

    public void setBackBtn(MenuItem.OnMenuItemClickListener onMenuItemClickListener, int i16) {
        this.mController.t0(onMenuItemClickListener, i16);
    }

    public void setMMSubTitle(int i16) {
        this.mController.A0(i16);
    }

    public void enableOptionMenu(int i16, boolean z16) {
        this.mController.p(false, i16, z16);
    }

    public void setMMSingleTitle(String str, Animation animation) {
        this.mController.z0(str, animation);
    }

    public void setMMTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.mController.C0(charSequence);
    }

    public void showOptionMenu(int i16, boolean z16) {
        this.mController.L0(false, i16, z16);
    }

    public static void showVKB(Activity activity) {
        View currentFocus;
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager == null || (currentFocus = activity.getCurrentFocus()) == null || currentFocus.getWindowToken() == null) {
            return;
        }
        inputMethodManager.toggleSoftInput(0, 2);
    }

    public void addIconOptionMenu(int i16, int i17, Drawable drawable, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.h(i16, getString(i17), drawable, onMenuItemClickListener);
    }

    public void addTextOptionMenu(int i16, String str, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        y9 y9Var = this.mController;
        y9Var.getClass();
        xa xaVar = xa.NORMAL;
        wa waVar = new wa();
        waVar.f197808a = i16;
        waVar.f197815h = str;
        waVar.f197816i = i17;
        waVar.f197821n = onMenuItemClickListener;
        waVar.f197822o = null;
        waVar.f197819l = xaVar;
        y9Var.p0(i16);
        y9Var.C.add(waVar);
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new ma(y9Var), 200L);
    }

    public void setActionbarFrosted(boolean z16, int i16, int i17, int i18) {
        if (z16) {
            this.mController.o(i16, i17, i18);
        } else {
            this.mController.n();
        }
    }

    public void addIconOptionMenu(int i16, String str, Drawable drawable, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.h(i16, str, drawable, onMenuItemClickListener);
    }

    public void initActionBarOperationAreaTxt(String str, int i16, int i17, int i18, int i19) {
        AlbumChooserView albumChooserView;
        y9 y9Var = this.mController;
        if (y9Var == null || (albumChooserView = y9Var.f199224a0) == null) {
            return;
        }
        albumChooserView.f197853d.setText(str);
        albumChooserView.f197853d.setTextColor(albumChooserView.getContext().getResources().getColor(i16));
        ((LinearLayout) albumChooserView.f197853d.getParent()).setBackground(albumChooserView.getContext().getResources().getDrawable(i19));
        albumChooserView.f197854e.setIconColor(albumChooserView.getContext().getResources().getColor(i17));
        ((FrameLayout) albumChooserView.f197854e.getParent()).setBackground(albumChooserView.getContext().getResources().getDrawable(i18));
    }

    public void setMMTitle(int i16) {
        super.setTitle(i16);
        y9 y9Var = this.mController;
        y9Var.D0(y9Var.f199261t.getString(i16));
    }

    public void addIconOptionMenu(int i16, String str, int i17, boolean z16, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.i(i16, i17, str, z16, onMenuItemClickListener, null, xa.NORMAL);
    }

    public void addIconOptionMenu(int i16, String str, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        getController().g(i16, str, i17, onMenuItemClickListener);
    }

    public void addIconOptionMenu(int i16, int i17, int i18, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        getController().f(i16, i17, i18, onMenuItemClickListener);
    }

    public void startActivity(Class<?> cls, Intent intent) {
        intent.setClass(this, cls);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/MMActivity", "startActivity", "(Ljava/lang/Class;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/ui/MMActivity", "startActivity", "(Ljava/lang/Class;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void addIconOptionMenu(int i16, int i17, int i18, boolean z16, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        y9 y9Var = this.mController;
        y9Var.i(i16, i18, y9Var.f199261t.getString(i17), z16, onMenuItemClickListener, null, xa.NORMAL);
    }

    public void addIconOptionMenu(int i16, int i17, int i18, boolean z16, boolean z17, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        y9 controller = getController();
        String string = controller.f199261t.getString(i17);
        xa xaVar = xa.NORMAL;
        wa waVar = new wa();
        waVar.f197808a = i16;
        waVar.f197809b = i18;
        waVar.f197815h = string;
        waVar.f197821n = onMenuItemClickListener;
        waVar.f197822o = null;
        waVar.f197819l = xaVar;
        waVar.f197820m = z16;
        if (i18 == R.drawable.ap2 || i18 == R.raw.icons_outlined_more || i18 == R.raw.actionbar_icon_dark_more || (i18 == R.raw.icons_outlined_help && com.tencent.mm.sdk.platformtools.x8.K0(string))) {
            waVar.f197815h = controller.f199261t.getString(R.string.w_);
        }
        controller.p0(waVar.f197808a);
        LinkedList linkedList = controller.C;
        if (z17) {
            linkedList.addFirst(waVar);
        } else {
            linkedList.add(waVar);
        }
        controller.N0();
    }

    public void addTextOptionMenu(int i16, String str, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener) {
        this.mController.i(i16, 0, str, false, onMenuItemClickListener, onLongClickListener, xa.NORMAL);
    }

    public void addTextOptionMenu(int i16, String str, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener, xa xaVar) {
        this.mController.i(i16, 0, str, false, onMenuItemClickListener, onLongClickListener, xaVar);
    }

    public void addTextOptionMenu(int i16, String str, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener, View.OnTouchListener onTouchListener, xa xaVar) {
        y9 y9Var = this.mController;
        y9Var.getClass();
        wa waVar = new wa();
        waVar.f197808a = i16;
        waVar.f197809b = 0;
        waVar.f197815h = str;
        waVar.f197821n = onMenuItemClickListener;
        waVar.f197822o = onLongClickListener;
        waVar.f197823p = onTouchListener;
        waVar.f197819l = xaVar;
        waVar.f197820m = false;
        y9Var.p0(i16);
        y9Var.C.add(waVar);
        y9Var.N0();
    }

    public void addIconOptionMenu(int i16, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener) {
        this.mController.i(i16, i17, "", false, onMenuItemClickListener, onLongClickListener, xa.NORMAL);
    }

    public void addIconOptionMenu(int i16, int i17, int i18, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener) {
        y9 y9Var = this.mController;
        y9Var.i(i16, i18, y9Var.f199261t.getString(i17), false, onMenuItemClickListener, onLongClickListener, xa.NORMAL);
    }
}
