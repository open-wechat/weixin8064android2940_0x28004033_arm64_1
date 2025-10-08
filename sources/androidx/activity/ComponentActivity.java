package androidx.activity;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.b0;
import androidx.lifecycle.f1;
import androidx.lifecycle.k;
import androidx.lifecycle.l1;
import androidx.lifecycle.m;
import androidx.lifecycle.m1;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.t0;
import androidx.lifecycle.v;
import androidx.lifecycle.x0;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import g4.a0;
import g4.e0;
import g4.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements m1, k, h5.f, j, androidx.activity.result.i {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private int mContentLayoutId;
    private f1 mDefaultFactory;
    private l1 mViewModelStore;
    final d0.a mContextAwareHelper = new d0.a();
    private final z mMenuHostHelper = new z(new Runnable() { // from class: androidx.activity.ComponentActivity$$a
        @Override // java.lang.Runnable
        public final void run() {
            this.f4865d.invalidateMenu();
        }
    });
    private final b0 mLifecycleRegistry = new b0(this);
    final h5.e mSavedStateRegistryController = new h5.e(this, null);
    private final i mOnBackPressedDispatcher = new i(new b(this));
    private final AtomicInteger mNextLocalRequestCode = new AtomicInteger();
    private final androidx.activity.result.h mActivityResultRegistry = new e(this);

    /* renamed from: androidx.activity.ComponentActivity$3 */
    public class AnonymousClass3 implements v {
        public AnonymousClass3() {
        }

        @Override // androidx.lifecycle.v
        public void onStateChanged(y yVar, m mVar) {
            if (mVar == m.ON_STOP) {
                Window window = ComponentActivity.this.getWindow();
                View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                if (viewPeekDecorView != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                }
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$4 */
    public class AnonymousClass4 implements v {
        public AnonymousClass4() {
        }

        @Override // androidx.lifecycle.v
        public void onStateChanged(y yVar, m mVar) {
            if (mVar == m.ON_DESTROY) {
                ComponentActivity.this.mContextAwareHelper.f207309b = null;
                if (ComponentActivity.this.isChangingConfigurations()) {
                    return;
                }
                ComponentActivity.this.getViewModel().a();
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$5 */
    public class AnonymousClass5 implements v {
        public AnonymousClass5() {
        }

        @Override // androidx.lifecycle.v
        public void onStateChanged(y yVar, m mVar) {
            ComponentActivity componentActivity = ComponentActivity.this;
            componentActivity.ensureViewModelStore();
            componentActivity.getLifecycle().c(this);
        }
    }

    public ComponentActivity() {
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        getLifecycle().a(new v() { // from class: androidx.activity.ComponentActivity.3
            public AnonymousClass3() {
            }

            @Override // androidx.lifecycle.v
            public void onStateChanged(y yVar, m mVar) {
                if (mVar == m.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                    }
                }
            }
        });
        getLifecycle().a(new v() { // from class: androidx.activity.ComponentActivity.4
            public AnonymousClass4() {
            }

            @Override // androidx.lifecycle.v
            public void onStateChanged(y yVar, m mVar) {
                if (mVar == m.ON_DESTROY) {
                    ComponentActivity.this.mContextAwareHelper.f207309b = null;
                    if (ComponentActivity.this.isChangingConfigurations()) {
                        return;
                    }
                    ComponentActivity.this.getViewModel().a();
                }
            }
        });
        getLifecycle().a(new v() { // from class: androidx.activity.ComponentActivity.5
            public AnonymousClass5() {
            }

            @Override // androidx.lifecycle.v
            public void onStateChanged(y yVar, m mVar) {
                ComponentActivity componentActivity = ComponentActivity.this;
                componentActivity.ensureViewModelStore();
                componentActivity.getLifecycle().c(this);
            }
        });
        getSavedStateRegistry().b(ACTIVITY_RESULT_TAG, new h5.d() { // from class: androidx.activity.ComponentActivity$$b
            @Override // h5.d
            public final Bundle a() {
                return ComponentActivity.C6(this.f4866a);
            }
        });
        addOnContextAvailableListener(new d0.b() { // from class: androidx.activity.ComponentActivity$$c
            @Override // d0.b
            public final void a(Context context) {
                ComponentActivity.B6(this.f4867a, context);
            }
        });
    }

    public static /* synthetic */ void B6(ComponentActivity componentActivity, Context context) {
        Bundle bundleA = componentActivity.getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (bundleA != null) {
            componentActivity.mActivityResultRegistry.c(bundleA);
        }
    }

    public static Bundle C6(ComponentActivity componentActivity) {
        componentActivity.getClass();
        Bundle bundle = new Bundle();
        androidx.activity.result.h hVar = componentActivity.mActivityResultRegistry;
        hVar.getClass();
        HashMap map = (HashMap) hVar.f4916c;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(hVar.f4918e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) hVar.f4921h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", hVar.f4914a);
        return bundle;
    }

    public final void D6() {
        getWindow().getDecorView().setTag(R.id.p28, this);
        getWindow().getDecorView().setTag(R.id.p2_, this);
        h5.i.b(getWindow().getDecorView(), this);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        D6();
        super.addContentView(view, layoutParams);
    }

    public void addMenuProvider(e0 e0Var) {
        z zVar = this.mMenuHostHelper;
        zVar.f235975b.add(e0Var);
        zVar.f235974a.run();
    }

    public final void addOnContextAvailableListener(d0.b bVar) {
        d0.a aVar = this.mContextAwareHelper;
        if (aVar.f207309b != null) {
            bVar.a(aVar.f207309b);
        }
        ((CopyOnWriteArraySet) aVar.f207308a).add(bVar);
    }

    public void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            f fVar = (f) getLastNonConfigurationInstance();
            if (fVar != null) {
                this.mViewModelStore = fVar.f4889b;
            }
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new l1();
            }
        }
    }

    @Override // androidx.activity.result.i
    public final androidx.activity.result.h getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    @Override // androidx.lifecycle.k
    public f1 getDefaultViewModelProviderFactory() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.mDefaultFactory == null) {
            this.mDefaultFactory = new x0(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.mDefaultFactory;
    }

    @Deprecated
    public Object getLastCustomNonConfigurationInstance() {
        f fVar = (f) getLastNonConfigurationInstance();
        if (fVar != null) {
            return fVar.f4888a;
        }
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.y
    public o getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // androidx.activity.j
    public final i getOnBackPressedDispatcher() {
        return this.mOnBackPressedDispatcher;
    }

    @Override // h5.f
    public final h5.b getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f259109b;
    }

    @Override // androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public l1 getViewModel() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        ensureViewModelStore();
        return this.mViewModelStore;
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (this.mActivityResultRegistry.a(i16, i17, intent)) {
            return;
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.mOnBackPressedDispatcher.c();
    }

    @Override // androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.mSavedStateRegistryController.a(bundle);
        d0.a aVar = this.mContextAwareHelper;
        aVar.f207309b = this;
        Iterator it = ((CopyOnWriteArraySet) aVar.f207308a).iterator();
        while (it.hasNext()) {
            ((d0.b) it.next()).a(this);
        }
        super.onCreate(bundle);
        t0.c(this);
        int i16 = this.mContentLayoutId;
        if (i16 != 0) {
            setContentView(i16);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        z zVar = this.mMenuHostHelper;
        getMenuInflater();
        Iterator it = zVar.f235975b.iterator();
        if (!it.hasNext()) {
            return true;
        }
        s.e.a(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (super.onOptionsItemSelected(menuItem)) {
            return true;
        }
        Iterator it = this.mMenuHostHelper.f235975b.iterator();
        if (!it.hasNext()) {
            return false;
        }
        s.e.a(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (this.mActivityResultRegistry.a(i16, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i16, strArr, iArr);
    }

    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        f fVar;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        l1 l1Var = this.mViewModelStore;
        if (l1Var == null && (fVar = (f) getLastNonConfigurationInstance()) != null) {
            l1Var = fVar.f4889b;
        }
        if (l1Var == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        f fVar2 = new f();
        fVar2.f4888a = objOnRetainCustomNonConfigurationInstance;
        fVar2.f4889b = l1Var;
        return fVar2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        o lifecycle = getLifecycle();
        if (lifecycle instanceof b0) {
            ((b0) lifecycle).i(n.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.b(bundle);
    }

    public Context peekAvailableContext() {
        return this.mContextAwareHelper.f207309b;
    }

    public final <I, O> androidx.activity.result.c registerForActivityResult(e0.b bVar, androidx.activity.result.h hVar, androidx.activity.result.b bVar2) {
        return hVar.d("activity_rq#" + this.mNextLocalRequestCode.getAndIncrement(), this, bVar, bVar2);
    }

    public void removeMenuProvider(e0 e0Var) {
        this.mMenuHostHelper.a(e0Var);
    }

    public final void removeOnContextAvailableListener(d0.b bVar) {
        ((CopyOnWriteArraySet) this.mContextAwareHelper.f207308a).remove(bVar);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        m5.a.d();
        super.reportFullyDrawn();
    }

    @Override // android.app.Activity
    public void setContentView(int i16) {
        D6();
        super.setContentView(i16);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i16) {
        super.startActivityForResult(intent, i16);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i16, intent, i17, i18, i19);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i16, Bundle bundle) {
        super.startActivityForResult(intent, i16, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i16, intent, i17, i18, i19, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        D6();
        super.setContentView(view);
    }

    public final <I, O> androidx.activity.result.c registerForActivityResult(e0.b bVar, androidx.activity.result.b bVar2) {
        return registerForActivityResult(bVar, this.mActivityResultRegistry, bVar2);
    }

    public void addMenuProvider(final e0 e0Var, y yVar) {
        final z zVar = this.mMenuHostHelper;
        zVar.f235975b.add(e0Var);
        zVar.f235974a.run();
        o lifecycle = yVar.getLifecycle();
        HashMap map = (HashMap) zVar.f235976c;
        a0 a0Var = (a0) map.remove(e0Var);
        if (a0Var != null) {
            a0Var.f235871a.c(a0Var.f235872b);
            a0Var.f235872b = null;
        }
        map.put(e0Var, new a0(lifecycle, new v(e0Var) { // from class: g4.z$$a
            @Override // androidx.lifecycle.v
            public final void onStateChanged(androidx.lifecycle.y yVar2, androidx.lifecycle.m mVar) {
                androidx.lifecycle.m mVar2 = androidx.lifecycle.m.ON_DESTROY;
                z zVar2 = this.f235977d;
                if (mVar == mVar2) {
                    zVar2.a(null);
                } else {
                    zVar2.getClass();
                }
            }
        }));
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        D6();
        super.setContentView(view, layoutParams);
    }

    public void addMenuProvider(final e0 e0Var, y yVar, final n nVar) {
        final z zVar = this.mMenuHostHelper;
        zVar.getClass();
        o lifecycle = yVar.getLifecycle();
        HashMap map = (HashMap) zVar.f235976c;
        a0 a0Var = (a0) map.remove(e0Var);
        if (a0Var != null) {
            a0Var.f235871a.c(a0Var.f235872b);
            a0Var.f235872b = null;
        }
        map.put(e0Var, new a0(lifecycle, new v(nVar, e0Var) { // from class: g4.z$$b

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ androidx.lifecycle.n f235979e;

            @Override // androidx.lifecycle.v
            public final void onStateChanged(androidx.lifecycle.y yVar2, androidx.lifecycle.m mVar) {
                z zVar2 = this.f235978d;
                zVar2.getClass();
                int[] iArr = androidx.lifecycle.l.f7309a;
                androidx.lifecycle.n nVar2 = this.f235979e;
                int i16 = iArr[nVar2.ordinal()];
                androidx.lifecycle.m mVar2 = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : androidx.lifecycle.m.ON_RESUME : androidx.lifecycle.m.ON_START : androidx.lifecycle.m.ON_CREATE;
                Runnable runnable = zVar2.f235974a;
                CopyOnWriteArrayList copyOnWriteArrayList = zVar2.f235975b;
                if (mVar == mVar2) {
                    copyOnWriteArrayList.add(null);
                    runnable.run();
                    return;
                }
                androidx.lifecycle.m mVar3 = androidx.lifecycle.m.ON_DESTROY;
                if (mVar == mVar3) {
                    zVar2.a(null);
                    return;
                }
                int i17 = iArr[nVar2.ordinal()];
                if (i17 != 1) {
                    mVar3 = i17 != 2 ? i17 != 3 ? null : androidx.lifecycle.m.ON_PAUSE : androidx.lifecycle.m.ON_STOP;
                }
                if (mVar == mVar3) {
                    copyOnWriteArrayList.remove((Object) null);
                    runnable.run();
                }
            }
        }));
    }
}
