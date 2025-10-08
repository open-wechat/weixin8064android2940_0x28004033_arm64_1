package com.tencent.mm.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.ui.component.glocom.GloUIComponentActivity;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public class MMFragmentActivity extends GloUIComponentActivity implements y45.o2, y45.u2, c65.b {
    public static final long ANIMATION_DURATION = 260;
    public static final String EXTRA_USE_SYSTEM_DEFAULT_ENTER_EXIT_ANIM = "extra_use_system_default_enter_exit_anim";
    private static final String TAG = "MicroMsg.MMFragmentActivity";
    public static final float WIDTH_SETTLE_FACT = 2.5f;
    public static final float WIDTH_SETTLE_FACT_FOR_CHATTING = 2.5f;
    public static s45.c aMonitor;
    public static s45.f aReporter;
    private static List<sc> interceptors;
    private byte _hellAccFlag_;
    String className;
    private Resources customResources;
    private Resources mForceBaseResources;
    private Resources mForceNewResources;
    private Resources mForceOldResources;
    private boolean mIsPaused;
    private SwipeBackLayout mSwipeBackLayout;
    private boolean mSwiping;
    ArrayList<WeakReference<MMFragment>> record = new ArrayList<>();
    private x55.a mLifeCycleKeeper = new x55.a();
    private qc onActResult = null;
    private List<qc> onActResults = new LinkedList();
    public s75.l inflateXMLInfo = new s75.l(getClass().getSimpleName());
    private nc mActivityAnimStyle = new nc();
    private boolean updateResource = false;
    private boolean updateForceResource = false;
    private View mContentViewForSwipeBack = null;
    private List<pc> mDispatchedTouchListeners = new ArrayList();

    static {
        s35.m.f351717h = new MMFragmentActivity$$a();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        interceptors = copyOnWriteArrayList;
        copyOnWriteArrayList.add(new mc());
        int i16 = s45.f.f351868a;
        aReporter = s45.e.f351867a;
        int i17 = s45.c.f351866a;
        aMonitor = s45.b.f351865a;
    }

    public static void addInterceptor(sc scVar) {
        interceptors.add(scVar);
    }

    public static boolean isVASActivity(Intent intent) {
        return intent != null && j45.t.d(intent, 1);
    }

    public final boolean I6(Context context, String str, Intent intent, int i16, o7 o7Var) {
        Iterator<sc> it = interceptors.iterator();
        while (it.hasNext()) {
            if (it.next().b(context, str, intent, i16, o7Var)) {
                return true;
            }
        }
        return false;
    }

    public void addDispatchedTouchListener(pc pcVar) {
        boolean z16;
        for (pc pcVar2 : this.mDispatchedTouchListeners) {
            if (pcVar2 == pcVar || pcVar2.key().equals(pcVar.key())) {
                z16 = true;
                break;
            }
        }
        z16 = false;
        if (z16) {
            return;
        }
        this.mDispatchedTouchListeners.add(pcVar);
    }

    public String appendMemLog() {
        long j16 = Runtime.getRuntime().totalMemory();
        long jFreeMemory = Runtime.getRuntime().freeMemory();
        return String.format("Runtime: [%s:%s:%s] Native: [%s:%s:%s] ", Long.valueOf(j16), Long.valueOf(jFreeMemory), Long.valueOf(j16 - jFreeMemory), Long.valueOf(Debug.getNativeHeapSize()), Long.valueOf(Debug.getNativeHeapAllocatedSize()), Long.valueOf(Debug.getNativeHeapFreeSize()));
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        eo.q.f222341a.e(this);
    }

    public boolean convertActivityFromTranslucent() {
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        r93.c cVarDa;
        if (keyEvent.getKeyCode() == 4 && (cVarDa = ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).da(this)) != null && ((MultiTaskUIC) cVarDa).F3(keyEvent)) {
            return true;
        }
        if (isSupportNavigationSwipeBack()) {
            SwipeBackLayout swipeBackLayout = getSwipeBackLayout();
            if (keyEvent.getKeyCode() == 4 && swipeBackLayout != null) {
                swipeBackLayout.a();
                if (swipeBackLayout.f198044v) {
                    com.tencent.mm.sdk.platformtools.m2.s("ashutest", "ashutest::IS SwipeBack ING, ignore KeyBack Event", null);
                    return true;
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Iterator<pc> it = this.mDispatchedTouchListeners.iterator();
        while (it.hasNext()) {
            it.next().a(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean enableActivityAnimation() {
        Intent intent = getIntent();
        return !(intent != null ? com.tencent.mm.sdk.platformtools.c2.c(intent, "extra_use_system_default_enter_exit_anim", false) : false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public <T extends View> T findViewById(int i16) {
        T t16 = (T) super.findViewById(i16);
        int i17 = o15.a.f315954a;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return t16;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        initActivityCloseAnimation();
    }

    public boolean forceRemoveNoMatchOnPath() {
        return false;
    }

    public void g6() {
        hideVKB();
    }

    public int getActionBarHeightFromTheme() {
        return eo.a.c(this);
    }

    public MMFragment getCurrentFragmet() {
        MMFragment mMFragment;
        int size = this.record.size();
        if (size == 0 || (mMFragment = this.record.get(size - 1).get()) == null || !mMFragment.isShowing()) {
            return null;
        }
        return mMFragment;
    }

    @Override // android.app.Activity
    public Intent getIntent() {
        Intent intent = super.getIntent();
        if (intent != null) {
            j45.d.f276804a.f(intent);
        }
        return intent;
    }

    public final Resources getOriginalResources() {
        return super.getResources();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (getAssets() == null || com.tencent.mm.sdk.platformtools.a3.f181964e == null) {
            return super.getResources();
        }
        if (!this.updateResource || this.customResources == null) {
            Resources resources = getBaseContext().getResources();
            Resources resources2 = com.tencent.mm.sdk.platformtools.a3.f181964e;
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

    @Override // androidx.appcompat.app.AppCompatActivity
    public androidx.appcompat.app.b getSupportActionBar() {
        return y45.g0.N(super.getSupportActionBar());
    }

    public SwipeBackLayout getSwipeBackLayout() {
        return this.mSwipeBackLayout;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (("clipboard".equals(str) || "power".equals(str)) && getApplicationContext() != null) {
            return getApplicationContext().getSystemService(str);
        }
        Object systemService = super.getSystemService(str);
        return "layout_inflater".equals(str) ? ad.c((LayoutInflater) systemService) : systemService;
    }

    @Override // android.app.Activity
    public WindowManager getWindowManager() {
        if (!isDestroyed()) {
            return super.getWindowManager();
        }
        try {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace != null && stackTrace.length >= 2 && stackTrace[1].getMethodName().equals("handleDestroyActivity")) {
                return ro.a.a(super.getWindowManager());
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(TAG, th6.getMessage(), null);
        }
        return super.getWindowManager();
    }

    public void hideVKB() {
        View currentFocus = getCurrentFocus();
        if (currentFocus == null) {
            hideVKB(getWindow().getDecorView());
        } else {
            hideVKB(currentFocus);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0033, code lost:
    
        if ((getResources().getConfiguration().orientation == 1) == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initActivityCloseAnimation() {
        /*
            r3 = this;
            boolean r0 = r3.enableActivityAnimation()
            if (r0 == 0) goto L58
            java.lang.Class r0 = r3.getClass()
            int r0 = tw4.f.d(r0)
            r0 = r0 & 2
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L16
            r0 = r1
            goto L17
        L16:
            r0 = r2
        L17:
            if (r0 == 0) goto L41
            boolean r0 = com.tencent.mm.ui.oj.y()
            if (r0 == 0) goto L39
            boolean r0 = com.tencent.mm.ui.oj.A()
            if (r0 == 0) goto L35
            android.content.res.Resources r0 = r3.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.orientation
            if (r0 != r1) goto L32
            goto L33
        L32:
            r1 = r2
        L33:
            if (r1 != 0) goto L39
        L35:
            super.overridePendingTransition(r2, r2)
            goto L58
        L39:
            int r0 = com.tencent.mm.ui.nc.f196251g
            int r1 = com.tencent.mm.ui.nc.f196252h
            super.overridePendingTransition(r0, r1)
            goto L58
        L41:
            java.lang.Class r0 = r3.getClass()
            int r0 = tw4.f.d(r0)
            r0 = r0 & 4
            if (r0 == 0) goto L4e
            goto L4f
        L4e:
            r1 = r2
        L4f:
            if (r1 != 0) goto L55
            tw4.f.i(r3)
            goto L58
        L55:
            tw4.f.f(r3)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.MMFragmentActivity.initActivityCloseAnimation():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x0099, code lost:
    
        if ((getResources().getConfiguration().orientation == 1) == false) goto L125;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initActivityOpenAnimation(android.content.Intent r9) throws java.lang.ClassNotFoundException {
        /*
            r8 = this;
            boolean r0 = r8.enableActivityAnimation()
            if (r0 == 0) goto Lcf
            r0 = 0
            if (r9 != 0) goto Lb
            r9 = r0
            goto Lf
        Lb:
            android.content.ComponentName r9 = r9.getComponent()
        Lf:
            if (r9 == 0) goto Lcf
            java.lang.String r1 = r9.getClassName()
            java.lang.String r2 = r9.getPackageName()
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L24
            java.lang.String r9 = r9.getClassName()
            goto L28
        L24:
            java.lang.String r9 = r9.getClassName()
        L28:
            boolean r1 = android.text.TextUtils.isEmpty(r9)
            java.lang.String r2 = "Class %s not found in dex"
            java.lang.String r3 = ""
            java.lang.String r4 = "MicroMsg.ActivityUtil"
            r5 = 0
            if (r1 == 0) goto L37
        L35:
            r1 = r0
            goto L4a
        L37:
            java.lang.Class r1 = java.lang.Class.forName(r9)     // Catch: java.lang.ClassNotFoundException -> L3c
            goto L4a
        L3c:
            r1 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r4, r1, r3, r6)
            java.lang.Object[] r1 = new java.lang.Object[]{r9}
            com.tencent.mm.sdk.platformtools.m2.e(r4, r2, r1)
            goto L35
        L4a:
            r6 = 1
            if (r1 == 0) goto L5b
            int r1 = tw4.f.d(r1)
            r1 = r1 & 64
            if (r1 == 0) goto L57
            r1 = r6
            goto L58
        L57:
            r1 = r5
        L58:
            if (r1 == 0) goto L5b
            return
        L5b:
            java.lang.Class r1 = java.lang.Class.forName(r9)     // Catch: java.lang.ClassNotFoundException -> L60
            goto L6e
        L60:
            r1 = move-exception
            java.lang.Object[] r7 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r4, r1, r3, r7)
            java.lang.Object[] r1 = new java.lang.Object[]{r9}
            com.tencent.mm.sdk.platformtools.m2.e(r4, r2, r1)
            r1 = r0
        L6e:
            if (r1 == 0) goto L75
            int r1 = tw4.f.d(r1)
            goto L76
        L75:
            r1 = r5
        L76:
            r1 = r1 & 2
            if (r1 != 0) goto L7c
            r1 = r6
            goto L7d
        L7c:
            r1 = r5
        L7d:
            if (r1 == 0) goto La7
            boolean r9 = com.tencent.mm.ui.oj.y()
            if (r9 == 0) goto L9f
            boolean r9 = com.tencent.mm.ui.oj.A()
            if (r9 == 0) goto L9b
            android.content.res.Resources r9 = r8.getResources()
            android.content.res.Configuration r9 = r9.getConfiguration()
            int r9 = r9.orientation
            if (r9 != r6) goto L98
            goto L99
        L98:
            r6 = r5
        L99:
            if (r6 != 0) goto L9f
        L9b:
            super.overridePendingTransition(r5, r5)
            goto Lcf
        L9f:
            int r9 = com.tencent.mm.ui.nc.f196249e
            int r0 = com.tencent.mm.ui.nc.f196250f
            super.overridePendingTransition(r9, r0)
            goto Lcf
        La7:
            java.lang.Class r0 = java.lang.Class.forName(r9)     // Catch: java.lang.ClassNotFoundException -> Lac
            goto Lb9
        Lac:
            r1 = move-exception
            java.lang.Object[] r7 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r4, r1, r3, r7)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            com.tencent.mm.sdk.platformtools.m2.e(r4, r2, r9)
        Lb9:
            if (r0 == 0) goto Lc0
            int r9 = tw4.f.d(r0)
            goto Lc1
        Lc0:
            r9 = r5
        Lc1:
            r9 = r9 & 4
            if (r9 == 0) goto Lc6
            r5 = r6
        Lc6:
            if (r5 != 0) goto Lcc
            tw4.f.g(r8)
            goto Lcf
        Lcc:
            tw4.f.f(r8)
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.MMFragmentActivity.initActivityOpenAnimation(android.content.Intent):void");
    }

    public boolean initNavigationSwipeBack() {
        if (tw4.f.e()) {
            if (!((tw4.f.d(getClass()) & 1) == 0) || !convertActivityFromTranslucent()) {
                if (((tw4.f.d(getClass()) & 16) != 0) && com.tencent.mm.sdk.platformtools.x3.e()) {
                    tw4.f.b(this);
                }
            } else if (com.tencent.mm.sdk.platformtools.x3.e()) {
                tw4.f.b(this);
            }
        }
        if (!isSupportNavigationSwipeBack()) {
            return false;
        }
        initSwipeBack();
        return true;
    }

    public void initSwipeBack() {
        ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView();
        int i16 = 0;
        SwipeBackLayout swipeBackLayout = (SwipeBackLayout) LayoutInflater.from(this).inflate(R.layout.cxh, viewGroup, false);
        this.mSwipeBackLayout = swipeBackLayout;
        swipeBackLayout.c();
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        View childAt = viewGroup.getChildAt(0);
        if (childAt.findViewById(android.R.id.content) == null) {
            int childCount = viewGroup.getChildCount();
            while (true) {
                if (i16 >= childCount) {
                    break;
                }
                View childAt2 = viewGroup.getChildAt(i16);
                if ((childAt2 instanceof ViewGroup) && childAt2.findViewById(android.R.id.content) != null) {
                    childAt = childAt2;
                    break;
                }
                i16++;
            }
        }
        childAt.setBackgroundResource(R.color.a9e);
        viewGroup.removeView(childAt);
        this.mSwipeBackLayout.addView(childAt);
        this.mSwipeBackLayout.setContentView(childAt);
        viewGroup.addView(this.mSwipeBackLayout);
        this.mSwipeBackLayout.setSwipeGestureDelegate(this);
    }

    public boolean isCallSuperOnSaveInstanceState() {
        return false;
    }

    /* renamed from: isHideStatusBar */
    public boolean getL() {
        return (tw4.f.d(getClass()) & 32) != 0;
    }

    public boolean isPaused() {
        return this.mIsPaused;
    }

    public boolean isSupportNavigationSwipeBack() {
        if (tw4.f.e() && p002do.a.a() && supportNavigationSwipeBack()) {
            return (tw4.f.d(getClass()) & 1) == 0;
        }
        return false;
    }

    public boolean isSwiping() {
        return this.mSwiping;
    }

    public void keep(c65.a aVar) {
        this.mLifeCycleKeeper.f420903a.keep(aVar);
    }

    public void lifeCycleKeeperOnCreate() {
        this.mLifeCycleKeeper.getClass();
    }

    public void lifeCycleKeeperOnDestroy() {
        this.mLifeCycleKeeper.f420903a.dead();
    }

    public void lifeCycleKeeperOnPause() {
        this.mLifeCycleKeeper.f420904b.dead();
    }

    public void lifeCycleKeeperOnResume() {
        this.mLifeCycleKeeper.getClass();
    }

    public void lifeCycleKeeperOnStart() {
        this.mLifeCycleKeeper.getClass();
    }

    public void lifeCycleKeeperOnStop() {
        this.mLifeCycleKeeper.f420905c.dead();
    }

    public void mmStartActivityForResult(qc qcVar, Intent intent, int i16) {
        this.onActResult = qcVar;
        startActivityForResult(intent, i16);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        qc qcVar = this.onActResult;
        this.onActResult = null;
        if (qcVar != null) {
            qcVar.mmOnActivityResult(i16, i17, intent);
        }
        Iterator<qc> it = this.onActResults.iterator();
        while (it.hasNext()) {
            it.next().mmOnActivityResult(i16, i17, intent);
        }
    }

    public void onCancel() {
        this.mSwiping = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        ViewGroup viewGroup;
        View viewFindViewById;
        super.onConfigurationChanged(configuration);
        if (getSupportActionBar() == null || (viewGroup = (ViewGroup) findViewById(R.id.crd)) == null || (viewFindViewById = viewGroup.findViewById(R.id.ef)) == null || !(viewFindViewById instanceof Toolbar)) {
            return;
        }
        Toolbar toolbar = (Toolbar) viewFindViewById;
        ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = getActionBarHeightFromTheme();
        }
        toolbar.setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(bundle);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MMFragmentActivity", "com/tencent/mm/ui/MMFragmentActivity", "onCreate", "(Landroid/os/Bundle;)V", this, array);
        aMonitor.b(this);
        String name = getClass().getName();
        this.className = name;
        mj.a(3, name);
        super.onCreate(bundle);
        lifeCycleKeeperOnCreate();
        Intent intent = getIntent();
        kotlin.jvm.internal.o.f(intent, "getIntent(...)");
        Parcelable parcelableExtra = intent.getParcelableExtra("KEY_LIFE_CYCLE_OBSERVER");
        ResultReceiver resultReceiver = parcelableExtra instanceof ResultReceiver ? (ResultReceiver) parcelableExtra : null;
        MMTransferLifecycleObserver mMTransferLifecycleObserver = resultReceiver != null ? new MMTransferLifecycleObserver(resultReceiver) : null;
        if (mMTransferLifecycleObserver != null) {
            getLifecycle().a(mMTransferLifecycleObserver);
        }
        String simpleName = getClass().getSimpleName();
        Integer numValueOf = Integer.valueOf(hashCode());
        Integer numValueOf2 = Integer.valueOf(getTaskId());
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "checktask onCreate:%s#0x%x, taskid:%d, task:%s appendMemLog:%s", simpleName, numValueOf, numValueOf2, new com.tencent.mm.sdk.platformtools.u8(this), appendMemLog());
        ie0.a.h(this, "com/tencent/mm/ui/MMFragmentActivity", "com/tencent/mm/ui/MMFragmentActivity", "onCreate", "(Landroid/os/Bundle;)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ie0.a.a("com/tencent/mm/ui/MMFragmentActivity", "com/tencent/mm/ui/MMFragmentActivity", "onDestroy", "()V", this);
        aMonitor.a(this.inflateXMLInfo);
        String simpleName = getClass().getSimpleName();
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "checktask onDestroy:%s#0x%x task:%s appendMemLog:%s", simpleName, numValueOf, new com.tencent.mm.sdk.platformtools.u8(this), appendMemLog());
        lifeCycleKeeperOnDestroy();
        this.mDispatchedTouchListeners.clear();
        super.onDestroy();
        fh0.b.a(this);
        if ("HUAWEI".equalsIgnoreCase(Build.MANUFACTURER) && Build.VERSION.SDK_INT == 24) {
            try {
                if (fh0.c.f229225a == null) {
                    Class<?> cls = Class.forName("android.gestureboost.GestureBoostManager");
                    fh0.c.f229225a = cls;
                    Field declaredField = cls.getDeclaredField("sGestureBoostManager");
                    fh0.c.f229226b = declaredField;
                    declaredField.setAccessible(true);
                    Field declaredField2 = fh0.c.f229225a.getDeclaredField("mContext");
                    fh0.c.f229227c = declaredField2;
                    declaredField2.setAccessible(true);
                }
                Object obj = fh0.c.f229226b.get(null);
                if (obj != null) {
                    fh0.c.f229227c.set(obj, null);
                }
            } catch (Throwable unused) {
            }
        }
        try {
            if (Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(Class.forName("com.samsung.android.content.clipboard.SemClipboardManager"));
                Field declaredField3 = systemService.getClass().getDeclaredField("mContext");
                declaredField3.setAccessible(true);
                declaredField3.set(systemService, com.tencent.mm.sdk.platformtools.a3.f181960a);
            }
        } catch (Throwable unused2) {
        }
        ie0.a.h(this, "com/tencent/mm/ui/MMFragmentActivity", "com/tencent/mm/ui/MMFragmentActivity", "onDestroy", "()V");
    }

    public void onDrag() {
        this.mSwiping = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        mj.a(2, this.className);
        this.mIsPaused = true;
        super.onPause();
        if (isSupportNavigationSwipeBack()) {
            if (getSwipeBackLayout() != null) {
                getSwipeBackLayout().setEnableGesture(false);
            }
            if (!isFinishing()) {
                y45.p2.d(this);
            }
        }
        lifeCycleKeeperOnPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        Resources resources;
        mj.a(1, this.className);
        this.mIsPaused = false;
        super.onResume();
        if (oj.T() && (resources = this.customResources) != null && (resources instanceof js4.i)) {
            ((js4.i) resources).updateConfiguration(resources.getConfiguration(), ((js4.i) this.customResources).f284046e.e());
        }
        if (isSupportNavigationSwipeBack()) {
            y45.p2.c(this);
            onSwipe(1.0f);
            if (getSwipeBackLayout() != null) {
                getSwipeBackLayout().setEnableGesture(true);
                SwipeBackLayout swipeBackLayout = getSwipeBackLayout();
                swipeBackLayout.f198044v = false;
                swipeBackLayout.E = false;
            }
        }
        lifeCycleKeeperOnResume();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (isCallSuperOnSaveInstanceState()) {
            super.onSaveInstanceState(bundle);
        }
    }

    public void onSettle(boolean z16, int i16, boolean z17) {
        if (z17) {
            if (this.mContentViewForSwipeBack == null) {
                this.mContentViewForSwipeBack = oj.b(getWindow(), getSupportActionBar().j());
            }
            View view = this.mContentViewForSwipeBack;
            if (z16) {
                com.tencent.mm.ui.tools.f4.a(view, i16 <= 0 ? 260L : 130L, 0.0f, 0.0f, null);
            } else {
                com.tencent.mm.ui.tools.f4.a(view, i16 <= 0 ? 260L : 130L, (view.getWidth() * (-1)) / 2.5f, 0.0f, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        lifeCycleKeeperOnStart();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        lifeCycleKeeperOnStop();
        super.onStop();
    }

    public void onSwipe(float f16) {
        if (this.mContentViewForSwipeBack == null) {
            this.mContentViewForSwipeBack = oj.b(getWindow(), getSupportActionBar() != null ? getSupportActionBar().j() : null);
        }
        View view = this.mContentViewForSwipeBack;
        if (Float.compare(1.0f, f16) <= 0) {
            com.tencent.mm.ui.tools.f4.c(view, 0.0f, 0.0f);
        } else {
            com.tencent.mm.ui.tools.f4.c(view, (view.getWidth() / 2.5f) * (1.0f - f16) * (-1.0f), 0.0f);
            view.postInvalidateOnAnimation();
        }
    }

    public void onSwipeBack() {
        if (!isFinishing()) {
            finish();
        }
        View decorView = getWindow().getDecorView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(decorView, arrayList.toArray(), "com/tencent/mm/ui/MMFragmentActivity", "onSwipeBack", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        decorView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(decorView, "com/tencent/mm/ui/MMFragmentActivity", "onSwipeBack", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        overridePendingTransition(0, 0);
        this.mSwiping = false;
    }

    @Override // android.app.Activity
    public void onTopResumedActivityChanged(boolean z16) {
        Resources resources;
        super.onTopResumedActivityChanged(z16);
        if (oj.T() && z16 && (resources = this.customResources) != null && (resources instanceof js4.i)) {
            ((js4.i) resources).updateConfiguration(resources.getConfiguration(), ((js4.i) this.customResources).f284046e.e());
        }
    }

    public boolean popBackStackImmediate() {
        if (this.record.size() == 0) {
            return false;
        }
        this.record.remove(r0.size() - 1);
        return getSupportFragmentManager().popBackStackImmediate();
    }

    public void putActivityCloseAnimation(int i16, int i17) {
        if (enableActivityAnimation()) {
            nc.f196251g = i16;
            nc.f196252h = i17;
        }
        super.overridePendingTransition(i16, i17);
    }

    public void putActivityOpenAnimation(int i16, int i17) {
        if (enableActivityAnimation()) {
            nc.f196249e = i16;
            nc.f196250f = i17;
        }
        super.overridePendingTransition(i16, i17);
    }

    public void registerMMOnFragmentActivityResult(qc qcVar) {
        if (this.onActResults.contains(qcVar)) {
            return;
        }
        this.onActResults.add(qcVar);
    }

    public void removeDispatchedTouchListener(pc pcVar) {
        this.mDispatchedTouchListeners.remove(pcVar);
    }

    public void setMMOnFragmentActivityResult(qc qcVar) {
        this.onActResult = qcVar;
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i16) {
        if (!com.tencent.mm.sdk.platformtools.d.a(this, i16)) {
            com.tencent.mm.sdk.platformtools.m2.e(TAG, "AndroidOSafety.safety false ignore setRequestedOrientation %s for activity %s", Integer.valueOf(i16), this);
            return;
        }
        try {
            super.setRequestedOrientation(i16);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n(TAG, th6, "AndroidOSafety.safety uncaught", new Object[0]);
        }
    }

    public void showVKB() {
        View currentFocus;
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager == null || (currentFocus = getCurrentFocus()) == null || currentFocus.getWindowToken() == null) {
            return;
        }
        inputMethodManager.toggleSoftInput(0, 2);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivities(Intent[] intentArr, Bundle bundle) throws ClassNotFoundException {
        if (d2.a(this, this.mIsPaused, intentArr, bundle)) {
            return;
        }
        super.startActivities(intentArr, bundle);
        initActivityOpenAnimation(null);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        String className = intent.getComponent() != null ? intent.getComponent().getClassName() : "";
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (I6(this, className == null ? "" : className, intent, 0, null)) {
            return;
        }
        super.startActivity(intent);
        initActivityOpenAnimation(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i16) throws ClassNotFoundException {
        super.startActivityForResult(intent, i16);
        initActivityOpenAnimation(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void startActivityFromFragment(Fragment fragment, Intent intent, int i16) throws ClassNotFoundException {
        String className = intent.getComponent() != null ? intent.getComponent().getClassName() : "";
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (I6(this, className == null ? "" : className, intent, i16, null)) {
            return;
        }
        super.startActivityFromFragment(fragment, intent, i16);
        initActivityOpenAnimation(intent);
    }

    public void startVASActivity(Intent intent, Bundle bundle) {
        try {
            j45.o0.e(this, Class.forName(intent.getComponent().getClassName()), intent, bundle, -1);
        } catch (Throwable unused) {
        }
    }

    public void startVASActivityForResult(Intent intent, int i16, Bundle bundle) {
        try {
            j45.o0.e(this, Class.forName(intent.getComponent().getClassName()), intent, bundle, i16);
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void supportInvalidateOptionsMenu() {
        if (getCurrentFragmet() == null || !getCurrentFragmet().interceptSupportInvalidateOptionsMenu()) {
            super.supportInvalidateOptionsMenu();
        }
    }

    public boolean supportNavigationSwipeBack() {
        return true;
    }

    public void switchFragment(Fragment fragment, int i16, boolean z16, boolean z17, int i17, int i18) {
        if (fragment == null || i16 == 0) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.i2 i2VarBeginTransaction = supportFragmentManager.beginTransaction();
        if (z17) {
            i2VarBeginTransaction.l(i17, i18, 0, 0);
        }
        if (supportFragmentManager.findFragmentById(i16) == null) {
            i2VarBeginTransaction.h(i16, fragment, fragment.getTag(), 1);
        } else if (fragment.isHidden()) {
            i2VarBeginTransaction.n(fragment);
        }
        if (z16) {
            i2VarBeginTransaction.c(null);
        }
        i2VarBeginTransaction.d();
        supportFragmentManager.executePendingTransactions();
    }

    public void switchFragmentActivity(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        switchFragmentActivity(fragment, fragment.getId());
    }

    public void switchFragmentInternalBackwardWithAnim(Fragment fragment) {
        switchFragmentInternalBackwardWithAnim(fragment, fragment.getId());
    }

    public void switchFragmentInternalBackwardWithAnimLeftSelfView(Fragment fragment, View view) throws Resources.NotFoundException {
        if (fragment == null) {
            return;
        }
        switchFragmentInternalBackwardWithAnimLeftSelfView(fragment, fragment.getId(), view);
    }

    public void switchFragmentInternalFarwardWithAnim(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        switchFragmentInternalFarwardWithAnim(fragment, fragment.getId());
    }

    public void switchFragmentInternalWithoutAnim(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        switchFragmentInternalWithoutAnim(fragment, fragment.getId());
    }

    public c65.b theCreate() {
        return this.mLifeCycleKeeper.f420903a;
    }

    public c65.b theResume() {
        return this.mLifeCycleKeeper.f420904b;
    }

    public c65.b theStart() {
        return this.mLifeCycleKeeper.f420904b;
    }

    public void unregisterMMOnFragmentActivityResult(qc qcVar) {
        this.onActResults.remove(qcVar);
    }

    public void switchFragmentActivity(Fragment fragment, int i16) {
        switchFragment(fragment, i16, true, true, R.anim.d1, R.anim.d6);
        this.record.add(new WeakReference<>((MMFragment) fragment));
    }

    public void switchFragmentInternalBackwardWithAnim(Fragment fragment, int i16) {
        switchFragment(fragment, i16, false, true, R.anim.e4, R.anim.ed);
    }

    public void switchFragmentInternalBackwardWithAnimLeftSelfView(Fragment fragment, int i16, View view) throws Resources.NotFoundException {
        switchFragment(fragment, i16, false, true, 0, R.anim.ed);
        if (view == null) {
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.e4);
        if (animationLoadAnimation != null) {
            view.startAnimation(animationLoadAnimation);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MMFragmentActivity", "switchFragmentInternalBackwardWithAnimLeftSelfView", "(Landroidx/fragment/app/Fragment;ILandroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/MMFragmentActivity", "switchFragmentInternalBackwardWithAnimLeftSelfView", "(Landroidx/fragment/app/Fragment;ILandroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void switchFragmentInternalFarwardWithAnim(Fragment fragment, int i16) {
        switchFragment(fragment, i16, false, true, R.anim.ea, R.anim.e6);
    }

    public void switchFragmentInternalWithoutAnim(Fragment fragment, int i16) {
        switchFragment(fragment, i16, false, false, 0, 0);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i16, Bundle bundle) throws ClassNotFoundException {
        vc vcVar;
        String className = intent.getComponent() != null ? intent.getComponent().getClassName() : "";
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (I6(this, className == null ? "" : className, intent, i16, null)) {
            return;
        }
        if (d2.a(this, this.mIsPaused, new Intent[]{intent}, Integer.valueOf(i16), bundle)) {
            Parcelable parcelableExtra = intent.getParcelableExtra("KEY_START_ACTIVITY_OBSERVER");
            ResultReceiver resultReceiver = parcelableExtra instanceof ResultReceiver ? (ResultReceiver) parcelableExtra : null;
            vcVar = resultReceiver != null ? new vc(resultReceiver) : null;
            if (vcVar == null) {
                return;
            }
            vcVar.f197769a.send(1, new Bundle());
            intent.removeExtra("KEY_START_ACTIVITY_OBSERVER");
            return;
        }
        boolean zIsVASActivity = isVASActivity(intent);
        aReporter.b(intent, this, zIsVASActivity);
        j45.d.f276804a.g(intent);
        if (zIsVASActivity) {
            startVASActivityForResult(intent, i16, bundle);
        } else {
            super.startActivityForResult(intent, i16, bundle);
        }
        initActivityOpenAnimation(intent);
        Parcelable parcelableExtra2 = intent.getParcelableExtra("KEY_START_ACTIVITY_OBSERVER");
        ResultReceiver resultReceiver2 = parcelableExtra2 instanceof ResultReceiver ? (ResultReceiver) parcelableExtra2 : null;
        vcVar = resultReceiver2 != null ? new vc(resultReceiver2) : null;
        if (vcVar == null) {
            return;
        }
        vcVar.f197769a.send(0, new Bundle());
        intent.removeExtra("KEY_START_ACTIVITY_OBSERVER");
    }

    public void hideVKB(View view) {
        InputMethodManager inputMethodManager;
        IBinder windowToken;
        if (view == null || (inputMethodManager = (InputMethodManager) getSystemService("input_method")) == null || (windowToken = view.getWindowToken()) == null) {
            return;
        }
        try {
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        } catch (IllegalArgumentException e16) {
            com.tencent.mm.sdk.platformtools.m2.e(TAG, "hide VKB(View) exception %s", e16);
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivities(Intent[] intentArr) throws ClassNotFoundException {
        super.startActivities(intentArr);
        initActivityOpenAnimation(null);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, Bundle bundle) throws ClassNotFoundException {
        super.startActivity(intent, bundle);
        initActivityOpenAnimation(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void startActivityFromFragment(Fragment fragment, Intent intent, int i16, Bundle bundle) {
        String className = intent.getComponent() != null ? intent.getComponent().getClassName() : "";
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (I6(this, className == null ? "" : className, intent, i16, null) || d2.a(this, this.mIsPaused, new Intent[]{intent}, fragment, Integer.valueOf(i16))) {
            return;
        }
        super.startActivityFromFragment(fragment, intent, i16, bundle);
    }

    public oc startActivityForResult(Intent intent) {
        return startActivityForResult(intent, (Bundle) null);
    }

    public oc startActivityForResult(Intent intent, Bundle bundle) {
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        tc tcVar = new tc();
        androidx.activity.result.c cVarE = getActivityResultRegistry().e(String.valueOf(System.currentTimeMillis()), new e0.d(), tcVar);
        tcVar.f196676b = cVarE;
        cVarE.a(intent, null);
        return tcVar;
    }
}
