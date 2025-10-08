package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public abstract class FragmentManager {
    private static boolean DEBUG = false;
    private static final String EXTRA_CREATED_FILLIN_INTENT = "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE";
    public static final int POP_BACK_STACK_INCLUSIVE = 1;
    static final String TAG = "FragmentManager";
    static boolean USE_STATE_MANAGER = true;
    private byte _hellAccFlag_;
    ArrayList<a> mBackStack;
    private ArrayList<p1> mBackStackChangeListeners;
    private s0 mContainer;
    private ArrayList<Fragment> mCreatedMenus;
    private boolean mDestroyed;
    private boolean mExecutingActions;
    private boolean mHavePendingDeferredStart;
    private v0 mHost;
    private boolean mNeedMenuInvalidate;
    private w1 mNonConfig;
    private androidx.activity.i mOnBackPressedDispatcher;
    private Fragment mParent;
    private ArrayList<s1> mPostponedTransactions;
    Fragment mPrimaryNav;
    private androidx.activity.result.c mRequestPermissions;
    private androidx.activity.result.c mStartActivityForResult;
    private androidx.activity.result.c mStartIntentSenderForResult;
    private boolean mStateSaved;
    private boolean mStopped;
    private ArrayList<Fragment> mTmpAddedFragments;
    private ArrayList<Boolean> mTmpIsPop;
    private ArrayList<a> mTmpRecords;
    private final ArrayList<q1> mPendingActions = new ArrayList<>();
    private final f2 mFragmentStore = new f2();
    private final x0 mLayoutInflaterFactory = new x0(this);
    private final androidx.activity.g mOnBackPressedCallback = new c1(this, false);
    private final AtomicInteger mBackStackIndex = new AtomicInteger();
    private final Map<String, Bundle> mResults = Collections.synchronizedMap(new HashMap());
    private final Map<String, o1> mResultListeners = Collections.synchronizedMap(new HashMap());
    private Map<Fragment, HashSet<c4.h>> mExitAnimationCancellationSignals = Collections.synchronizedMap(new HashMap());
    private final p2 mFragmentTransitionCallback = new d1(this);
    private final z0 mLifecycleCallbacksDispatcher = new z0(this);
    private final CopyOnWriteArrayList<x1> mOnAttachListeners = new CopyOnWriteArrayList<>();
    int mCurState = -1;
    private u0 mFragmentFactory = null;
    private u0 mHostFragmentFactory = new e1(this);
    private o3 mSpecialEffectsControllerFactory = null;
    private o3 mDefaultSpecialEffectsControllerFactory = new f1(this);
    ArrayDeque<LaunchedFragmentInfo> mLaunchedFragments = new ArrayDeque<>();
    private Runnable mExecCommit = new g1(this);

    /* renamed from: androidx.fragment.app.FragmentManager$6 */
    public class AnonymousClass6 implements androidx.lifecycle.v {

        /* renamed from: d */
        public final /* synthetic */ String f6885d;

        /* renamed from: e */
        public final /* synthetic */ z1 f6886e;

        /* renamed from: f */
        public final /* synthetic */ androidx.lifecycle.o f6887f;

        public AnonymousClass6(String str, z1 z1Var, androidx.lifecycle.o oVar) {
            str = str;
            z1Var = z1Var;
            oVar = oVar;
        }

        @Override // androidx.lifecycle.v
        public void onStateChanged(androidx.lifecycle.y yVar, androidx.lifecycle.m mVar) {
            Bundle bundle;
            androidx.lifecycle.m mVar2 = androidx.lifecycle.m.ON_START;
            FragmentManager fragmentManager = FragmentManager.this;
            String str = str;
            if (mVar == mVar2 && (bundle = (Bundle) fragmentManager.mResults.get(str)) != null) {
                ((o1) z1Var).a(str, bundle);
                fragmentManager.clearFragmentResult(str);
            }
            if (mVar == androidx.lifecycle.m.ON_DESTROY) {
                oVar.c(this);
                fragmentManager.mResultListeners.remove(str);
            }
        }
    }

    @Deprecated
    public static void enableDebugLogging(boolean z16) {
        DEBUG = z16;
    }

    public static void enableNewStateManager(boolean z16) {
        USE_STATE_MANAGER = z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.fragment.app.Fragment] */
    public static <F extends Fragment> F findFragment(View view) {
        F f16;
        View view2 = view;
        while (true) {
            f16 = null;
            if (view2 == null) {
                break;
            }
            ?? viewFragment = getViewFragment(view2);
            if (viewFragment != 0) {
                f16 = viewFragment;
                break;
            }
            Object parent = view2.getParent();
            view2 = parent instanceof View ? (View) parent : null;
        }
        if (f16 != null) {
            return f16;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    public static FragmentManager findFragmentManager(View view) {
        FragmentActivity fragmentActivity;
        Fragment viewFragment;
        View view2 = view;
        while (true) {
            fragmentActivity = null;
            if (view2 == null) {
                viewFragment = null;
                break;
            }
            viewFragment = getViewFragment(view2);
            if (viewFragment != null) {
                break;
            }
            Object parent = view2.getParent();
            view2 = parent instanceof View ? (View) parent : null;
        }
        if (viewFragment != null) {
            if (viewFragment.isAdded()) {
                return viewFragment.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + viewFragment + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (fragmentActivity != null) {
            return fragmentActivity.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    public static Fragment getViewFragment(View view) {
        Object tag = view.getTag(R.id.gd_);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean isLoggingEnabled(int i16) {
        return DEBUG || Log.isLoggable(TAG, i16);
    }

    public static int reverseTransit(int i16) {
        if (i16 == 4097) {
            return 8194;
        }
        if (i16 != 4099) {
            return i16 != 8194 ? 0 : 4097;
        }
        return 4099;
    }

    public final void a(t0.d dVar) {
        int i16 = this.mCurState;
        if (i16 < 1) {
            return;
        }
        int iMin = Math.min(i16, 5);
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment.mState < iMin) {
                moveToState(fragment, iMin);
                if (fragment.mView != null && !fragment.mHidden && fragment.mIsNewlyAdded) {
                    dVar.add(fragment);
                }
            }
        }
    }

    public void addBackStackState(a aVar) {
        if (this.mBackStack == null) {
            this.mBackStack = new ArrayList<>();
        }
        this.mBackStack.add(aVar);
    }

    public void addCancellationSignal(Fragment fragment, c4.h hVar) {
        if (this.mExitAnimationCancellationSignals.get(fragment) == null) {
            this.mExitAnimationCancellationSignals.put(fragment, new HashSet<>());
        }
        this.mExitAnimationCancellationSignals.get(fragment).add(hVar);
    }

    public d2 addFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        d2 d2VarCreateOrGetFragmentStateManager = createOrGetFragmentStateManager(fragment);
        fragment.mFragmentManager = this;
        this.mFragmentStore.g(d2VarCreateOrGetFragmentStateManager);
        if (!fragment.mDetached) {
            this.mFragmentStore.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (m(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
        return d2VarCreateOrGetFragmentStateManager;
    }

    public void addFragmentOnAttachListener(x1 x1Var) {
        this.mOnAttachListeners.add(x1Var);
    }

    public void addOnBackStackChangedListener(p1 p1Var) {
        if (this.mBackStackChangeListeners == null) {
            this.mBackStackChangeListeners = new ArrayList<>();
        }
        this.mBackStackChangeListeners.add(p1Var);
    }

    public void addRetainedFragment(Fragment fragment) {
        this.mNonConfig.A3(fragment);
    }

    public int allocBackStackIndex() {
        return this.mBackStackIndex.getAndIncrement();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachController(v0 v0Var, s0 s0Var, Fragment fragment) {
        String str;
        if (this.mHost != null) {
            throw new IllegalStateException("Already attached");
        }
        this.mHost = v0Var;
        this.mContainer = s0Var;
        this.mParent = fragment;
        if (fragment != null) {
            addFragmentOnAttachListener(new i1(this, fragment));
        } else if (v0Var instanceof x1) {
            addFragmentOnAttachListener((x1) v0Var);
        }
        if (this.mParent != null) {
            s();
        }
        if (v0Var instanceof androidx.activity.j) {
            androidx.activity.j jVar = (androidx.activity.j) v0Var;
            androidx.activity.i onBackPressedDispatcher = jVar.getOnBackPressedDispatcher();
            this.mOnBackPressedDispatcher = onBackPressedDispatcher;
            androidx.lifecycle.y yVar = jVar;
            if (fragment != null) {
                yVar = fragment;
            }
            onBackPressedDispatcher.a(yVar, this.mOnBackPressedCallback);
        }
        if (fragment != null) {
            w1 w1Var = fragment.mFragmentManager.mNonConfig;
            HashMap map = w1Var.f7178e;
            w1 w1Var2 = (w1) map.get(fragment.mWho);
            if (w1Var2 == null) {
                w1Var2 = new w1(w1Var.f7180g);
                map.put(fragment.mWho, w1Var2);
            }
            this.mNonConfig = w1Var2;
        } else if (v0Var instanceof androidx.lifecycle.m1) {
            this.mNonConfig = (w1) new androidx.lifecycle.j1(((androidx.lifecycle.m1) v0Var).getViewModel(), w1.f7176n).a(w1.class);
        } else {
            this.mNonConfig = new w1(false);
        }
        this.mNonConfig.f7183m = isStateSaved();
        this.mFragmentStore.f6990c = this.mNonConfig;
        Object obj = this.mHost;
        if (obj instanceof androidx.activity.result.i) {
            androidx.activity.result.h activityResultRegistry = ((androidx.activity.result.i) obj).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.mStartActivityForResult = activityResultRegistry.e(str2 + "StartActivityForResult", new e0.d(), new j1(this));
            this.mStartIntentSenderForResult = activityResultRegistry.e(str2 + "StartIntentSenderForResult", new l1(), new a1(this));
            this.mRequestPermissions = activityResultRegistry.e(str2 + "RequestPermissions", new e0.c(), new b1(this));
        }
    }

    public void attachFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.mFragmentStore.a(fragment);
            if (isLoggingEnabled(2)) {
                fragment.toString();
            }
            if (m(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
    }

    public final void b(Fragment fragment) {
        HashSet<c4.h> hashSet = this.mExitAnimationCancellationSignals.get(fragment);
        if (hashSet != null) {
            Iterator<c4.h> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            hashSet.clear();
            fragment.performDestroyView();
            this.mLifecycleCallbacksDispatcher.n(fragment, false);
            fragment.mContainer = null;
            fragment.mView = null;
            fragment.mViewLifecycleOwner = null;
            fragment.mViewLifecycleOwnerLiveData.setValue(null);
            fragment.mInLayout = false;
            this.mExitAnimationCancellationSignals.remove(fragment);
        }
    }

    public i2 beginTransaction() {
        return new a(this);
    }

    public final void c() {
        this.mExecutingActions = false;
        this.mTmpIsPop.clear();
        this.mTmpRecords.clear();
    }

    public boolean checkForMenus() {
        Iterator it = ((ArrayList) this.mFragmentStore.e()).iterator();
        boolean zM = false;
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null) {
                zM = m(fragment);
            }
            if (zM) {
                return true;
            }
        }
        return false;
    }

    public final void clearFragmentResult(String str) {
        this.mResults.remove(str);
    }

    public final void clearFragmentResultListener(String str) {
        o1 o1VarRemove = this.mResultListeners.remove(str);
        if (o1VarRemove != null) {
            o1VarRemove.f7108a.c(o1VarRemove.f7110c);
        }
    }

    public void completeExecute(a aVar, boolean z16, boolean z17, boolean z18) {
        if (z16) {
            aVar.s(z18);
        } else {
            aVar.r();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z16));
        if (z17 && this.mCurState >= 1) {
            r2.l(this.mHost.f7169e, this.mContainer, arrayList, arrayList2, 0, 1, true, this.mFragmentTransitionCallback);
        }
        if (z18) {
            moveToState(this.mCurState, true);
        }
        Iterator it = ((ArrayList) this.mFragmentStore.e()).iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && fragment.mView != null && fragment.mIsNewlyAdded && aVar.t(fragment.mContainerId)) {
                float f16 = fragment.mPostponedAlpha;
                if (f16 > 0.0f) {
                    View view = fragment.mView;
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList3.add(Float.valueOf(f16));
                    Collections.reverse(arrayList3);
                    ie0.a.d(view, arrayList3.toArray(), "androidx/fragment/app/FragmentManager", "completeExecute", "(Landroidx/fragment/app/BackStackRecord;ZZZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList3.get(0)).floatValue());
                    ie0.a.f(view, "androidx/fragment/app/FragmentManager", "completeExecute", "(Landroidx/fragment/app/BackStackRecord;ZZZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
                if (z18) {
                    fragment.mPostponedAlpha = 0.0f;
                } else {
                    fragment.mPostponedAlpha = -1.0f;
                    fragment.mIsNewlyAdded = false;
                }
            }
        }
    }

    public d2 createOrGetFragmentStateManager(Fragment fragment) {
        f2 f2Var = this.mFragmentStore;
        d2 d2Var = (d2) f2Var.f6989b.get(fragment.mWho);
        if (d2Var != null) {
            return d2Var;
        }
        d2 d2Var2 = new d2(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment);
        d2Var2.k(this.mHost.f7169e.getClassLoader());
        d2Var2.f6982e = this.mCurState;
        return d2Var2;
    }

    public final Set d() {
        HashSet hashSet = new HashSet();
        Iterator it = ((ArrayList) this.mFragmentStore.d()).iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((d2) it.next()).f6980c.mContainer;
            if (viewGroup != null) {
                hashSet.add(n3.g(viewGroup, getSpecialEffectsControllerFactory()));
            }
        }
        return hashSet;
    }

    public void detachFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (isLoggingEnabled(2)) {
                fragment.toString();
            }
            f2 f2Var = this.mFragmentStore;
            synchronized (f2Var.f6988a) {
                f2Var.f6988a.remove(fragment);
            }
            fragment.mAdded = false;
            if (m(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
            p(fragment);
        }
    }

    public void dispatchActivityCreated() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f7183m = false;
        f(4);
    }

    public void dispatchAttach() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f7183m = false;
        f(0);
    }

    public void dispatchConfigurationChanged(Configuration configuration) {
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    public boolean dispatchContextItemSelected(MenuItem menuItem) {
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void dispatchCreate() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f7183m = false;
        f(1);
    }

    public boolean dispatchCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (this.mCurState < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z16 = false;
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null && isParentMenuVisible(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z16 = true;
            }
        }
        if (this.mCreatedMenus != null) {
            for (int i16 = 0; i16 < this.mCreatedMenus.size(); i16++) {
                Fragment fragment2 = this.mCreatedMenus.get(i16);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.mCreatedMenus = arrayList;
        return z16;
    }

    public void dispatchDestroy() {
        this.mDestroyed = true;
        execPendingActions(true);
        g();
        f(-1);
        this.mHost = null;
        this.mContainer = null;
        this.mParent = null;
        if (this.mOnBackPressedDispatcher != null) {
            this.mOnBackPressedCallback.remove();
            this.mOnBackPressedDispatcher = null;
        }
        androidx.activity.result.c cVar = this.mStartActivityForResult;
        if (cVar != null) {
            cVar.b();
            this.mStartIntentSenderForResult.b();
            this.mRequestPermissions.b();
        }
    }

    public void dispatchDestroyView() {
        f(1);
    }

    public void dispatchLowMemory() {
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    public void dispatchMultiWindowModeChanged(boolean z16) {
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z16);
            }
        }
    }

    public void dispatchOnAttachFragment(Fragment fragment) {
        Iterator<x1> it = this.mOnAttachListeners.iterator();
        while (it.hasNext()) {
            it.next().a(this, fragment);
        }
    }

    public boolean dispatchOptionsItemSelected(MenuItem menuItem) {
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void dispatchOptionsMenuClosed(Menu menu) {
        if (this.mCurState < 1) {
            return;
        }
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    public void dispatchPause() {
        f(5);
    }

    public void dispatchPictureInPictureModeChanged(boolean z16) {
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z16);
            }
        }
    }

    public boolean dispatchPrepareOptionsMenu(Menu menu) {
        boolean z16 = false;
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null && isParentMenuVisible(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z16 = true;
            }
        }
        return z16;
    }

    public void dispatchPrimaryNavigationFragmentChanged() {
        s();
        e(this.mPrimaryNav);
    }

    public void dispatchResume() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f7183m = false;
        f(7);
    }

    public void dispatchStart() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f7183m = false;
        f(5);
    }

    public void dispatchStop() {
        this.mStopped = true;
        this.mNonConfig.f7183m = true;
        f(4);
    }

    public void dispatchViewCreated() {
        f(2);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        f2 f2Var = this.mFragmentStore;
        f2Var.getClass();
        String str3 = str + "    ";
        HashMap map = f2Var.f6989b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments:");
            for (d2 d2Var : map.values()) {
                printWriter.print(str);
                if (d2Var != null) {
                    Fragment fragment = d2Var.f6980c;
                    printWriter.println(fragment);
                    fragment.dump(str3, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = f2Var.f6988a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i16 = 0; i16 < size3; i16++) {
                Fragment fragment2 = (Fragment) arrayList.get(i16);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i16);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList<Fragment> arrayList2 = this.mCreatedMenus;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i17 = 0; i17 < size2; i17++) {
                Fragment fragment3 = this.mCreatedMenus.get(i17);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i17);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList<a> arrayList3 = this.mBackStack;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i18 = 0; i18 < size; i18++) {
                a aVar = this.mBackStack.get(i18);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i18);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.q(str2, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.mBackStackIndex.get());
        synchronized (this.mPendingActions) {
            int size4 = this.mPendingActions.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i19 = 0; i19 < size4; i19++) {
                    Object obj = (q1) this.mPendingActions.get(i19);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i19);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.mHost);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.mContainer);
        if (this.mParent != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.mParent);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.mCurState);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.mStateSaved);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.mDestroyed);
        if (this.mNeedMenuInvalidate) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.mNeedMenuInvalidate);
        }
    }

    public final void e(Fragment fragment) {
        if (fragment == null || !fragment.equals(findActiveFragment(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    public void enqueueAction(q1 q1Var, boolean z16) {
        if (!z16) {
            if (this.mHost == null) {
                if (!this.mDestroyed) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (isStateSaved()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.mPendingActions) {
            if (this.mHost == null) {
                if (!z16) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.mPendingActions.add(q1Var);
                scheduleCommit();
            }
        }
    }

    public boolean execPendingActions(boolean z16) {
        boolean zA;
        h(z16);
        boolean z17 = false;
        while (true) {
            ArrayList<a> arrayList = this.mTmpRecords;
            ArrayList<Boolean> arrayList2 = this.mTmpIsPop;
            synchronized (this.mPendingActions) {
                if (this.mPendingActions.isEmpty()) {
                    zA = false;
                } else {
                    int size = this.mPendingActions.size();
                    zA = false;
                    for (int i16 = 0; i16 < size; i16++) {
                        zA |= this.mPendingActions.get(i16).a(arrayList, arrayList2);
                    }
                    this.mPendingActions.clear();
                    this.mHost.f7170f.removeCallbacks(this.mExecCommit);
                }
            }
            if (!zA) {
                break;
            }
            z17 = true;
            this.mExecutingActions = true;
            try {
                o(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                c();
            }
        }
        s();
        if (this.mHavePendingDeferredStart) {
            this.mHavePendingDeferredStart = false;
            q();
        }
        this.mFragmentStore.f6989b.values().removeAll(Collections.singleton(null));
        return z17;
    }

    public void execSingleAction(q1 q1Var, boolean z16) {
        if (z16 && (this.mHost == null || this.mDestroyed)) {
            return;
        }
        h(z16);
        if (q1Var.a(this.mTmpRecords, this.mTmpIsPop)) {
            this.mExecutingActions = true;
            try {
                o(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                c();
            }
        }
        s();
        if (this.mHavePendingDeferredStart) {
            this.mHavePendingDeferredStart = false;
            q();
        }
        this.mFragmentStore.f6989b.values().removeAll(Collections.singleton(null));
    }

    public boolean executePendingTransactions() {
        boolean zExecPendingActions = execPendingActions(true);
        k();
        return zExecPendingActions;
    }

    public final void f(int i16) {
        try {
            this.mExecutingActions = true;
            for (d2 d2Var : this.mFragmentStore.f6989b.values()) {
                if (d2Var != null) {
                    d2Var.f6982e = i16;
                }
            }
            moveToState(i16, false);
            if (USE_STATE_MANAGER) {
                Iterator it = ((HashSet) d()).iterator();
                while (it.hasNext()) {
                    ((n3) it.next()).e();
                }
            }
            this.mExecutingActions = false;
            execPendingActions(true);
        } catch (Throwable th6) {
            this.mExecutingActions = false;
            throw th6;
        }
    }

    public Fragment findActiveFragment(String str) {
        return this.mFragmentStore.b(str);
    }

    public Fragment findFragmentById(int i16) {
        f2 f2Var = this.mFragmentStore;
        ArrayList arrayList = f2Var.f6988a;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                for (d2 d2Var : f2Var.f6989b.values()) {
                    if (d2Var != null) {
                        Fragment fragment = d2Var.f6980c;
                        if (fragment.mFragmentId == i16) {
                            return fragment;
                        }
                    }
                }
                return null;
            }
            Fragment fragment2 = (Fragment) arrayList.get(size);
            if (fragment2 != null && fragment2.mFragmentId == i16) {
                return fragment2;
            }
        }
    }

    public Fragment findFragmentByTag(String str) {
        f2 f2Var = this.mFragmentStore;
        if (str != null) {
            ArrayList arrayList = f2Var.f6988a;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                Fragment fragment = (Fragment) arrayList.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str != null) {
            for (d2 d2Var : f2Var.f6989b.values()) {
                if (d2Var != null) {
                    Fragment fragment2 = d2Var.f6980c;
                    if (str.equals(fragment2.mTag)) {
                        return fragment2;
                    }
                }
            }
        } else {
            f2Var.getClass();
        }
        return null;
    }

    public Fragment findFragmentByWho(String str) {
        return this.mFragmentStore.c(str);
    }

    public final void g() {
        if (USE_STATE_MANAGER) {
            Iterator it = ((HashSet) d()).iterator();
            while (it.hasNext()) {
                ((n3) it.next()).e();
            }
        } else {
            if (this.mExitAnimationCancellationSignals.isEmpty()) {
                return;
            }
            for (Fragment fragment : this.mExitAnimationCancellationSignals.keySet()) {
                b(fragment);
                moveToState(fragment);
            }
        }
    }

    public int getActiveFragmentCount() {
        return this.mFragmentStore.f6989b.size();
    }

    public List<Fragment> getActiveFragments() {
        return this.mFragmentStore.e();
    }

    public k1 getBackStackEntryAt(int i16) {
        return this.mBackStack.get(i16);
    }

    public int getBackStackEntryCount() {
        ArrayList<a> arrayList = this.mBackStack;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public s0 getContainer() {
        return this.mContainer;
    }

    public Fragment getFragment(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentFindActiveFragment = findActiveFragment(string);
        if (fragmentFindActiveFragment != null) {
            return fragmentFindActiveFragment;
        }
        r(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        throw null;
    }

    public u0 getFragmentFactory() {
        u0 u0Var = this.mFragmentFactory;
        if (u0Var != null) {
            return u0Var;
        }
        Fragment fragment = this.mParent;
        return fragment != null ? fragment.mFragmentManager.getFragmentFactory() : this.mHostFragmentFactory;
    }

    public f2 getFragmentStore() {
        return this.mFragmentStore;
    }

    public List<Fragment> getFragments() {
        return this.mFragmentStore.f();
    }

    public v0 getHost() {
        return this.mHost;
    }

    public LayoutInflater.Factory2 getLayoutInflaterFactory() {
        return this.mLayoutInflaterFactory;
    }

    public z0 getLifecycleCallbacksDispatcher() {
        return this.mLifecycleCallbacksDispatcher;
    }

    public Fragment getParent() {
        return this.mParent;
    }

    public Fragment getPrimaryNavigationFragment() {
        return this.mPrimaryNav;
    }

    public o3 getSpecialEffectsControllerFactory() {
        o3 o3Var = this.mSpecialEffectsControllerFactory;
        if (o3Var != null) {
            return o3Var;
        }
        Fragment fragment = this.mParent;
        return fragment != null ? fragment.mFragmentManager.getSpecialEffectsControllerFactory() : this.mDefaultSpecialEffectsControllerFactory;
    }

    public androidx.lifecycle.l1 getViewModelStore(Fragment fragment) {
        HashMap map = this.mNonConfig.f7179f;
        androidx.lifecycle.l1 l1Var = (androidx.lifecycle.l1) map.get(fragment.mWho);
        if (l1Var != null) {
            return l1Var;
        }
        androidx.lifecycle.l1 l1Var2 = new androidx.lifecycle.l1();
        map.put(fragment.mWho, l1Var2);
        return l1Var2;
    }

    public final void h(boolean z16) {
        if (this.mExecutingActions) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.mHost == null) {
            if (!this.mDestroyed) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.mHost.f7170f.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z16 && isStateSaved()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.mTmpRecords == null) {
            this.mTmpRecords = new ArrayList<>();
            this.mTmpIsPop = new ArrayList<>();
        }
        this.mExecutingActions = true;
        try {
            j(null, null);
        } finally {
            this.mExecutingActions = false;
        }
    }

    public void handleOnBackPressed() {
        execPendingActions(true);
        if (this.mOnBackPressedCallback.isEnabled()) {
            popBackStackImmediate();
        } else {
            this.mOnBackPressedDispatcher.c();
        }
    }

    public void hideFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        p(fragment);
    }

    /* JADX WARN: Removed duplicated region for block: B:336:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(java.util.ArrayList r26, java.util.ArrayList r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.i(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    public void invalidateMenuForFragment(Fragment fragment) {
        if (fragment.mAdded && m(fragment)) {
            this.mNeedMenuInvalidate = true;
        }
    }

    public boolean isDestroyed() {
        return this.mDestroyed;
    }

    public boolean isParentMenuVisible(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    public boolean isPrimaryNavigation(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.getPrimaryNavigationFragment()) && isPrimaryNavigation(fragmentManager.mParent);
    }

    public boolean isStateAtLeast(int i16) {
        return this.mCurState >= i16;
    }

    public boolean isStateSaved() {
        return this.mStateSaved || this.mStopped;
    }

    public final void j(ArrayList arrayList, ArrayList arrayList2) {
        boolean z16;
        int iIndexOf;
        a aVar;
        int iIndexOf2;
        ArrayList<s1> arrayList3 = this.mPostponedTransactions;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i16 = 0;
        while (i16 < size) {
            s1 s1Var = this.mPostponedTransactions.get(i16);
            if (arrayList == null || s1Var.f7146a || (iIndexOf2 = arrayList.indexOf((aVar = s1Var.f7147b))) == -1 || arrayList2 == null || !((Boolean) arrayList2.get(iIndexOf2)).booleanValue()) {
                boolean z17 = s1Var.f7148c == 0;
                a aVar2 = s1Var.f7147b;
                if (z17 || (arrayList != null && aVar2.u(arrayList, 0, arrayList.size()))) {
                    this.mPostponedTransactions.remove(i16);
                    i16--;
                    size--;
                    if (arrayList == null || (z16 = s1Var.f7146a) || (iIndexOf = arrayList.indexOf(aVar2)) == -1 || arrayList2 == null || !((Boolean) arrayList2.get(iIndexOf)).booleanValue()) {
                        s1Var.a();
                    } else {
                        aVar2.f6925q.completeExecute(aVar2, z16, false, false);
                    }
                }
            } else {
                this.mPostponedTransactions.remove(i16);
                i16--;
                size--;
                aVar.f6925q.completeExecute(aVar, s1Var.f7146a, false, false);
            }
            i16++;
        }
    }

    public final void k() {
        if (!USE_STATE_MANAGER) {
            if (this.mPostponedTransactions != null) {
                while (!this.mPostponedTransactions.isEmpty()) {
                    this.mPostponedTransactions.remove(0).a();
                }
                return;
            }
            return;
        }
        Iterator it = ((HashSet) d()).iterator();
        while (it.hasNext()) {
            n3 n3Var = (n3) it.next();
            if (n3Var.f7099e) {
                n3Var.f7099e = false;
                n3Var.c();
            }
        }
    }

    public final ViewGroup l(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.mContainer.c()) {
            View viewB = this.mContainer.b(fragment.mContainerId);
            if (viewB instanceof ViewGroup) {
                return (ViewGroup) viewB;
            }
        }
        return null;
    }

    public void launchRequestPermissions(Fragment fragment, String[] strArr, int i16) {
        if (this.mRequestPermissions == null) {
            this.mHost.g(fragment, strArr, i16);
            return;
        }
        this.mLaunchedFragments.addLast(new LaunchedFragmentInfo(fragment.mWho, i16));
        this.mRequestPermissions.a(strArr, null);
    }

    public void launchStartActivityForResult(Fragment fragment, Intent intent, int i16, Bundle bundle) {
        if (this.mStartActivityForResult == null) {
            this.mHost.j(fragment, intent, i16, bundle);
            return;
        }
        this.mLaunchedFragments.addLast(new LaunchedFragmentInfo(fragment.mWho, i16));
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.mStartActivityForResult.a(intent, null);
    }

    public void launchStartIntentSenderForResult(Fragment fragment, IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19, Bundle bundle) {
        Intent intent2;
        if (this.mStartIntentSenderForResult == null) {
            this.mHost.k(fragment, intentSender, i16, intent, i17, i18, i19, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent2 = new Intent();
                intent2.putExtra(EXTRA_CREATED_FILLIN_INTENT, true);
            } else {
                intent2 = intent;
            }
            if (isLoggingEnabled(2)) {
                bundle.toString();
                intent2.toString();
                Objects.toString(fragment);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        } else {
            intent2 = intent;
        }
        IntentSenderRequest intentSenderRequest = new IntentSenderRequest(intentSender, intent2, i17, i18);
        this.mLaunchedFragments.addLast(new LaunchedFragmentInfo(fragment.mWho, i16));
        if (isLoggingEnabled(2)) {
            fragment.toString();
        }
        this.mStartIntentSenderForResult.a(intentSenderRequest, null);
    }

    public final boolean m(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.checkForMenus();
    }

    public void moveFragmentToExpectedState(Fragment fragment) {
        Animator animator;
        if (!(this.mFragmentStore.f6989b.get(fragment.mWho) != null)) {
            if (isLoggingEnabled(3)) {
                fragment.toString();
                toString();
                return;
            }
            return;
        }
        moveToState(fragment);
        View view = fragment.mView;
        if (view != null && fragment.mIsNewlyAdded && fragment.mContainer != null) {
            float f16 = fragment.mPostponedAlpha;
            if (f16 > 0.0f) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(f16));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "androidx/fragment/app/FragmentManager", "moveFragmentToExpectedState", "(Landroidx/fragment/app/Fragment;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "androidx/fragment/app/FragmentManager", "moveFragmentToExpectedState", "(Landroidx/fragment/app/Fragment;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            fragment.mPostponedAlpha = 0.0f;
            fragment.mIsNewlyAdded = false;
            p0 p0VarA = r0.a(this.mHost.f7169e, fragment, true, fragment.getPopDirection());
            if (p0VarA != null) {
                Animation animation = p0VarA.f7123a;
                if (animation != null) {
                    fragment.mView.startAnimation(animation);
                } else {
                    View view2 = fragment.mView;
                    Animator animator2 = p0VarA.f7124b;
                    animator2.setTarget(view2);
                    animator2.start();
                }
            }
        }
        if (fragment.mHiddenChanged) {
            if (fragment.mView != null) {
                p0 p0VarA2 = r0.a(this.mHost.f7169e, fragment, true ^ fragment.mHidden, fragment.getPopDirection());
                if (p0VarA2 == null || (animator = p0VarA2.f7124b) == null) {
                    if (p0VarA2 != null) {
                        View view3 = fragment.mView;
                        Animation animation2 = p0VarA2.f7123a;
                        view3.startAnimation(animation2);
                        animation2.start();
                    }
                    int i16 = (!fragment.mHidden || fragment.isHideReplaced()) ? 0 : 8;
                    View view4 = fragment.mView;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList2);
                    ie0.a.d(view4, arrayList2.toArray(), "androidx/fragment/app/FragmentManager", "completeShowHideFragment", "(Landroidx/fragment/app/Fragment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view4, "androidx/fragment/app/FragmentManager", "completeShowHideFragment", "(Landroidx/fragment/app/Fragment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (fragment.isHideReplaced()) {
                        fragment.setHideReplaced(false);
                    }
                } else {
                    animator.setTarget(fragment.mView);
                    if (!fragment.mHidden) {
                        View view5 = fragment.mView;
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view5, arrayList3.toArray(), "androidx/fragment/app/FragmentManager", "completeShowHideFragment", "(Landroidx/fragment/app/Fragment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view5, "androidx/fragment/app/FragmentManager", "completeShowHideFragment", "(Landroidx/fragment/app/Fragment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else if (fragment.isHideReplaced()) {
                        fragment.setHideReplaced(false);
                    } else {
                        ViewGroup viewGroup = fragment.mContainer;
                        View view6 = fragment.mView;
                        viewGroup.startViewTransition(view6);
                        animator.addListener(new h1(this, viewGroup, view6, fragment));
                    }
                    animator.start();
                }
            }
            invalidateMenuForFragment(fragment);
            fragment.mHiddenChanged = false;
            fragment.onHiddenChanged(fragment.mHidden);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void moveToState(androidx.fragment.app.Fragment r17, int r18) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.moveToState(androidx.fragment.app.Fragment, int):void");
    }

    public final boolean n(String str, int i16, int i17) {
        execPendingActions(false);
        h(true);
        Fragment fragment = this.mPrimaryNav;
        if (fragment != null && i16 < 0 && str == null && fragment.getChildFragmentManager().popBackStackImmediate()) {
            return true;
        }
        boolean zPopBackStackState = popBackStackState(this.mTmpRecords, this.mTmpIsPop, str, i16, i17);
        if (zPopBackStackState) {
            this.mExecutingActions = true;
            try {
                o(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                c();
            }
        }
        s();
        if (this.mHavePendingDeferredStart) {
            this.mHavePendingDeferredStart = false;
            q();
        }
        this.mFragmentStore.f6989b.values().removeAll(Collections.singleton(null));
        return zPopBackStackState;
    }

    public void noteStateNotSaved() {
        if (this.mHost == null) {
            return;
        }
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f7183m = false;
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public final void o(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        j(arrayList, arrayList2);
        int size = arrayList.size();
        int i16 = 0;
        int i17 = 0;
        while (i16 < size) {
            if (!((a) arrayList.get(i16)).f7035p) {
                if (i17 != i16) {
                    i(arrayList, arrayList2, i17, i16);
                }
                i17 = i16 + 1;
                if (((Boolean) arrayList2.get(i16)).booleanValue()) {
                    while (i17 < size && ((Boolean) arrayList2.get(i17)).booleanValue() && !((a) arrayList.get(i17)).f7035p) {
                        i17++;
                    }
                }
                i(arrayList, arrayList2, i16, i17);
                i16 = i17 - 1;
            }
            i16++;
        }
        if (i17 != size) {
            i(arrayList, arrayList2, i17, size);
        }
    }

    public void onContainerAvailable(FragmentContainerView fragmentContainerView) {
        View view;
        Iterator it = ((ArrayList) this.mFragmentStore.d()).iterator();
        while (it.hasNext()) {
            d2 d2Var = (d2) it.next();
            Fragment fragment = d2Var.f6980c;
            if (fragment.mContainerId == fragmentContainerView.getId() && (view = fragment.mView) != null && view.getParent() == null) {
                fragment.mContainer = fragmentContainerView;
                d2Var.a();
            }
        }
    }

    @Deprecated
    public i2 openTransaction() {
        return beginTransaction();
    }

    public final void p(Fragment fragment) {
        ViewGroup viewGroupL = l(fragment);
        if (viewGroupL == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupL.getTag(R.id.p3q) == null) {
            viewGroupL.setTag(R.id.p3q, fragment);
        }
        ((Fragment) viewGroupL.getTag(R.id.p3q)).setPopDirection(fragment.getPopDirection());
    }

    public void performPendingDeferredStart(d2 d2Var) {
        Fragment fragment = d2Var.f6980c;
        if (fragment.mDeferStart) {
            if (this.mExecutingActions) {
                this.mHavePendingDeferredStart = true;
                return;
            }
            fragment.mDeferStart = false;
            if (USE_STATE_MANAGER) {
                d2Var.j();
            } else {
                moveToState(fragment);
            }
        }
    }

    public void popBackStack() {
        enqueueAction(new r1(this, null, -1, 0), false);
    }

    public boolean popBackStackImmediate() {
        return n(null, -1, 0);
    }

    public boolean popBackStackState(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, String str, int i16, int i17) {
        int i18;
        ArrayList<a> arrayList3 = this.mBackStack;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i16 < 0 && (i17 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.mBackStack.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            if (str != null || i16 >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    a aVar = this.mBackStack.get(size2);
                    if ((str != null && str.equals(aVar.f7028i)) || (i16 >= 0 && i16 == aVar.f6927s)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i17 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        a aVar2 = this.mBackStack.get(size2);
                        if (str == null || !str.equals(aVar2.f7028i)) {
                            if (i16 < 0 || i16 != aVar2.f6927s) {
                                break;
                            }
                        }
                    }
                }
                i18 = size2;
            } else {
                i18 = -1;
            }
            if (i18 == this.mBackStack.size() - 1) {
                return false;
            }
            for (int size3 = this.mBackStack.size() - 1; size3 > i18; size3--) {
                arrayList.add(this.mBackStack.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    public void putFragment(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager == this) {
            bundle.putString(str, fragment.mWho);
            return;
        }
        r(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        throw null;
    }

    public final void q() {
        Iterator it = ((ArrayList) this.mFragmentStore.d()).iterator();
        while (it.hasNext()) {
            performPendingDeferredStart((d2) it.next());
        }
    }

    public final void r(RuntimeException runtimeException) {
        runtimeException.getMessage();
        PrintWriter printWriter = new PrintWriter(new f3(TAG));
        v0 v0Var = this.mHost;
        try {
            if (v0Var != null) {
                v0Var.d("  ", null, printWriter, new String[0]);
            } else {
                dump("  ", null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception unused) {
            throw runtimeException;
        }
    }

    public void registerFragmentLifecycleCallbacks(m1 m1Var, boolean z16) {
        this.mLifecycleCallbacksDispatcher.f7201a.add(new y0(m1Var, z16));
    }

    public void removeCancellationSignal(Fragment fragment, c4.h hVar) {
        HashSet<c4.h> hashSet = this.mExitAnimationCancellationSignals.get(fragment);
        if (hashSet != null && hashSet.remove(hVar) && hashSet.isEmpty()) {
            this.mExitAnimationCancellationSignals.remove(fragment);
            if (fragment.mState < 5) {
                fragment.performDestroyView();
                this.mLifecycleCallbacksDispatcher.n(fragment, false);
                fragment.mContainer = null;
                fragment.mView = null;
                fragment.mViewLifecycleOwner = null;
                fragment.mViewLifecycleOwnerLiveData.setValue(null);
                fragment.mInLayout = false;
                moveToState(fragment);
            }
        }
    }

    public void removeFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
            int i16 = fragment.mBackStackNesting;
        }
        boolean z16 = !fragment.isInBackStack();
        if (!fragment.mDetached || z16) {
            f2 f2Var = this.mFragmentStore;
            synchronized (f2Var.f6988a) {
                f2Var.f6988a.remove(fragment);
            }
            fragment.mAdded = false;
            if (m(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
            fragment.mRemoving = true;
            p(fragment);
        }
    }

    public void removeFragmentOnAttachListener(x1 x1Var) {
        this.mOnAttachListeners.remove(x1Var);
    }

    public void removeOnBackStackChangedListener(p1 p1Var) {
        ArrayList<p1> arrayList = this.mBackStackChangeListeners;
        if (arrayList != null) {
            arrayList.remove(p1Var);
        }
    }

    public void removeRetainedFragment(Fragment fragment) {
        this.mNonConfig.C3(fragment);
    }

    public void restoreAllState(Parcelable parcelable, t1 t1Var) {
        if (this.mHost instanceof androidx.lifecycle.m1) {
            r(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
            throw null;
        }
        this.mNonConfig.D3(t1Var);
        restoreSaveState(parcelable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void restoreSaveState(Parcelable parcelable) {
        int i16;
        d2 d2Var;
        if (parcelable == null) {
            return;
        }
        FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
        if (fragmentManagerState.f6891d == null) {
            return;
        }
        this.mFragmentStore.f6989b.clear();
        Iterator it = fragmentManagerState.f6891d.iterator();
        while (it.hasNext()) {
            FragmentState fragmentState = (FragmentState) it.next();
            if (fragmentState != null) {
                Fragment fragment = (Fragment) this.mNonConfig.f7177d.get(fragmentState.f6900e);
                if (fragment != null) {
                    if (isLoggingEnabled(2)) {
                        fragment.toString();
                    }
                    d2Var = new d2(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment, fragmentState);
                } else {
                    d2Var = new d2(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, this.mHost.f7169e.getClassLoader(), getFragmentFactory(), fragmentState);
                }
                Fragment fragment2 = d2Var.f6980c;
                fragment2.mFragmentManager = this;
                if (isLoggingEnabled(2)) {
                    fragment2.toString();
                }
                d2Var.k(this.mHost.f7169e.getClassLoader());
                this.mFragmentStore.g(d2Var);
                d2Var.f6982e = this.mCurState;
            }
        }
        w1 w1Var = this.mNonConfig;
        w1Var.getClass();
        Iterator it5 = new ArrayList(w1Var.f7177d.values()).iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Fragment fragment3 = (Fragment) it5.next();
            if ((this.mFragmentStore.f6989b.get(fragment3.mWho) != null ? 1 : 0) == 0) {
                if (isLoggingEnabled(2)) {
                    fragment3.toString();
                    Objects.toString(fragmentManagerState.f6891d);
                }
                this.mNonConfig.C3(fragment3);
                fragment3.mFragmentManager = this;
                d2 d2Var2 = new d2(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment3);
                d2Var2.f6982e = 1;
                d2Var2.j();
                fragment3.mRemoving = true;
                d2Var2.j();
            }
        }
        f2 f2Var = this.mFragmentStore;
        ArrayList<String> arrayList = fragmentManagerState.f6892e;
        f2Var.f6988a.clear();
        if (arrayList != null) {
            for (String str : arrayList) {
                Fragment fragmentB = f2Var.b(str);
                if (fragmentB == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (isLoggingEnabled(2)) {
                    fragmentB.toString();
                }
                f2Var.a(fragmentB);
            }
        }
        if (fragmentManagerState.f6893f != null) {
            this.mBackStack = new ArrayList<>(fragmentManagerState.f6893f.length);
            int i17 = 0;
            while (true) {
                BackStackState[] backStackStateArr = fragmentManagerState.f6893f;
                if (i17 >= backStackStateArr.length) {
                    break;
                }
                BackStackState backStackState = backStackStateArr[i17];
                backStackState.getClass();
                a aVar = new a(this);
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    int[] iArr = backStackState.f6866d;
                    if (i18 >= iArr.length) {
                        break;
                    }
                    h2 h2Var = new h2();
                    int i26 = i18 + 1;
                    h2Var.f7004a = iArr[i18];
                    if (isLoggingEnabled(2)) {
                        aVar.toString();
                        int i27 = iArr[i26];
                    }
                    String str2 = (String) backStackState.f6867e.get(i19);
                    if (str2 != null) {
                        h2Var.f7005b = findActiveFragment(str2);
                    } else {
                        h2Var.f7005b = null;
                    }
                    h2Var.f7010g = androidx.lifecycle.n.values()[backStackState.f6868f[i19]];
                    h2Var.f7011h = androidx.lifecycle.n.values()[backStackState.f6869g[i19]];
                    int i28 = i26 + 1;
                    int i29 = iArr[i26];
                    h2Var.f7006c = i29;
                    int i36 = i28 + 1;
                    int i37 = iArr[i28];
                    h2Var.f7007d = i37;
                    int i38 = i36 + 1;
                    int i39 = iArr[i36];
                    h2Var.f7008e = i39;
                    int i46 = iArr[i38];
                    h2Var.f7009f = i46;
                    aVar.f7021b = i29;
                    aVar.f7022c = i37;
                    aVar.f7023d = i39;
                    aVar.f7024e = i46;
                    aVar.b(h2Var);
                    i19++;
                    i18 = i38 + 1;
                }
                aVar.f7025f = backStackState.f6870h;
                aVar.f7028i = backStackState.f6871i;
                aVar.f6927s = backStackState.f6872m;
                aVar.f7026g = true;
                aVar.f7029j = backStackState.f6873n;
                aVar.f7030k = backStackState.f6874o;
                aVar.f7031l = backStackState.f6875p;
                aVar.f7032m = backStackState.f6876q;
                aVar.f7033n = backStackState.f6877r;
                aVar.f7034o = backStackState.f6878s;
                aVar.f7035p = backStackState.f6879t;
                aVar.o(1);
                if (isLoggingEnabled(2)) {
                    aVar.toString();
                    PrintWriter printWriter = new PrintWriter(new f3(TAG));
                    aVar.q("  ", printWriter, false);
                    printWriter.close();
                }
                this.mBackStack.add(aVar);
                i17++;
            }
        } else {
            this.mBackStack = null;
        }
        this.mBackStackIndex.set(fragmentManagerState.f6894g);
        String str3 = fragmentManagerState.f6895h;
        if (str3 != null) {
            Fragment fragmentFindActiveFragment = findActiveFragment(str3);
            this.mPrimaryNav = fragmentFindActiveFragment;
            e(fragmentFindActiveFragment);
        }
        ArrayList arrayList2 = fragmentManagerState.f6896i;
        if (arrayList2 != null) {
            while (i16 < arrayList2.size()) {
                this.mResults.put(arrayList2.get(i16), fragmentManagerState.f6897m.get(i16));
                i16++;
            }
        }
        this.mLaunchedFragments = new ArrayDeque<>(fragmentManagerState.f6898n);
    }

    @Deprecated
    public t1 retainNonConfig() {
        if (!(this.mHost instanceof androidx.lifecycle.m1)) {
            return this.mNonConfig.B3();
        }
        r(new IllegalStateException("You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."));
        throw null;
    }

    public final void s() {
        synchronized (this.mPendingActions) {
            if (this.mPendingActions.isEmpty()) {
                this.mOnBackPressedCallback.setEnabled(getBackStackEntryCount() > 0 && isPrimaryNavigation(this.mParent));
            } else {
                this.mOnBackPressedCallback.setEnabled(true);
            }
        }
    }

    public Parcelable saveAllState() {
        ArrayList arrayList;
        int size;
        k();
        g();
        execPendingActions(true);
        this.mStateSaved = true;
        this.mNonConfig.f7183m = true;
        f2 f2Var = this.mFragmentStore;
        f2Var.getClass();
        HashMap map = f2Var.f6989b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (d2 d2Var : map.values()) {
            if (d2Var != null) {
                Fragment fragment = d2Var.f6980c;
                FragmentState fragmentState = new FragmentState(fragment);
                if (fragment.mState <= -1 || fragmentState.f6911s != null) {
                    fragmentState.f6911s = fragment.mSavedFragmentState;
                } else {
                    Bundle bundleM = d2Var.m();
                    fragmentState.f6911s = bundleM;
                    if (fragment.mTargetWho != null) {
                        if (bundleM == null) {
                            fragmentState.f6911s = new Bundle();
                        }
                        fragmentState.f6911s.putString("android:target_state", fragment.mTargetWho);
                        int i16 = fragment.mTargetRequestCode;
                        if (i16 != 0) {
                            fragmentState.f6911s.putInt("android:target_req_state", i16);
                        }
                    }
                }
                arrayList2.add(fragmentState);
                if (isLoggingEnabled(2)) {
                    Objects.toString(fragment);
                    Objects.toString(fragmentState.f6911s);
                }
            }
        }
        BackStackState[] backStackStateArr = null;
        if (arrayList2.isEmpty()) {
            isLoggingEnabled(2);
            return null;
        }
        f2 f2Var2 = this.mFragmentStore;
        synchronized (f2Var2.f6988a) {
            if (f2Var2.f6988a.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(f2Var2.f6988a.size());
                Iterator it = f2Var2.f6988a.iterator();
                while (it.hasNext()) {
                    Fragment fragment2 = (Fragment) it.next();
                    arrayList.add(fragment2.mWho);
                    if (isLoggingEnabled(2)) {
                        fragment2.toString();
                    }
                }
            }
        }
        ArrayList<a> arrayList3 = this.mBackStack;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            backStackStateArr = new BackStackState[size];
            for (int i17 = 0; i17 < size; i17++) {
                backStackStateArr[i17] = new BackStackState(this.mBackStack.get(i17));
                if (isLoggingEnabled(2)) {
                    Objects.toString(this.mBackStack.get(i17));
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f6891d = arrayList2;
        fragmentManagerState.f6892e = arrayList;
        fragmentManagerState.f6893f = backStackStateArr;
        fragmentManagerState.f6894g = this.mBackStackIndex.get();
        Fragment fragment3 = this.mPrimaryNav;
        if (fragment3 != null) {
            fragmentManagerState.f6895h = fragment3.mWho;
        }
        fragmentManagerState.f6896i.addAll(this.mResults.keySet());
        fragmentManagerState.f6897m.addAll(this.mResults.values());
        fragmentManagerState.f6898n = new ArrayList(this.mLaunchedFragments);
        return fragmentManagerState;
    }

    public Fragment.SavedState saveFragmentInstanceState(Fragment fragment) {
        Bundle bundleM;
        d2 d2Var = (d2) this.mFragmentStore.f6989b.get(fragment.mWho);
        if (d2Var != null) {
            Fragment fragment2 = d2Var.f6980c;
            if (fragment2.equals(fragment)) {
                if (fragment2.mState <= -1 || (bundleM = d2Var.m()) == null) {
                    return null;
                }
                return new Fragment.SavedState(bundleM);
            }
        }
        r(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        throw null;
    }

    public void scheduleCommit() {
        synchronized (this.mPendingActions) {
            ArrayList<s1> arrayList = this.mPostponedTransactions;
            boolean z16 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            boolean z17 = this.mPendingActions.size() == 1;
            if (z16 || z17) {
                this.mHost.f7170f.removeCallbacks(this.mExecCommit);
                this.mHost.f7170f.post(this.mExecCommit);
                s();
            }
        }
    }

    public void setExitAnimationOrder(Fragment fragment, boolean z16) {
        ViewGroup viewGroupL = l(fragment);
        if (viewGroupL == null || !(viewGroupL instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupL).setDrawDisappearingViewsLast(!z16);
    }

    public void setFragmentFactory(u0 u0Var) {
        this.mFragmentFactory = u0Var;
    }

    public final void setFragmentResult(String str, Bundle bundle) {
        o1 o1Var = this.mResultListeners.get(str);
        if (o1Var != null) {
            if (o1Var.f7108a.b().a(androidx.lifecycle.n.STARTED)) {
                o1Var.a(str, bundle);
                return;
            }
        }
        this.mResults.put(str, bundle);
    }

    public final void setFragmentResultListener(String str, androidx.lifecycle.y yVar, z1 z1Var) {
        androidx.lifecycle.o lifecycle = yVar.getLifecycle();
        if (lifecycle.b() == androidx.lifecycle.n.DESTROYED) {
            return;
        }
        AnonymousClass6 anonymousClass6 = new androidx.lifecycle.v() { // from class: androidx.fragment.app.FragmentManager.6

            /* renamed from: d */
            public final /* synthetic */ String f6885d;

            /* renamed from: e */
            public final /* synthetic */ z1 f6886e;

            /* renamed from: f */
            public final /* synthetic */ androidx.lifecycle.o f6887f;

            public AnonymousClass6(String str2, z1 z1Var2, androidx.lifecycle.o lifecycle2) {
                str = str2;
                z1Var = z1Var2;
                oVar = lifecycle2;
            }

            @Override // androidx.lifecycle.v
            public void onStateChanged(androidx.lifecycle.y yVar2, androidx.lifecycle.m mVar) {
                Bundle bundle;
                androidx.lifecycle.m mVar2 = androidx.lifecycle.m.ON_START;
                FragmentManager fragmentManager = FragmentManager.this;
                String str2 = str;
                if (mVar == mVar2 && (bundle = (Bundle) fragmentManager.mResults.get(str2)) != null) {
                    ((o1) z1Var).a(str2, bundle);
                    fragmentManager.clearFragmentResult(str2);
                }
                if (mVar == androidx.lifecycle.m.ON_DESTROY) {
                    oVar.c(this);
                    fragmentManager.mResultListeners.remove(str2);
                }
            }
        };
        lifecycle2.a(anonymousClass6);
        o1 o1VarPut = this.mResultListeners.put(str2, new o1(lifecycle2, z1Var2, anonymousClass6));
        if (o1VarPut != null) {
            o1VarPut.f7108a.c(o1VarPut.f7110c);
        }
    }

    public void setMaxLifecycle(Fragment fragment, androidx.lifecycle.n nVar) {
        if (fragment.equals(findActiveFragment(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = nVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public void setPrimaryNavigationFragment(Fragment fragment) {
        if (fragment == null || (fragment.equals(findActiveFragment(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.mPrimaryNav;
            this.mPrimaryNav = fragment;
            e(fragment2);
            e(this.mPrimaryNav);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public void setSpecialEffectsControllerFactory(o3 o3Var) {
        this.mSpecialEffectsControllerFactory = o3Var;
    }

    public void showFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(128);
        sb6.append("FragmentManager{");
        sb6.append(Integer.toHexString(System.identityHashCode(this)));
        sb6.append(" in ");
        Fragment fragment = this.mParent;
        if (fragment != null) {
            sb6.append(fragment.getClass().getSimpleName());
            sb6.append("{");
            sb6.append(Integer.toHexString(System.identityHashCode(this.mParent)));
            sb6.append("}");
        } else {
            v0 v0Var = this.mHost;
            if (v0Var != null) {
                sb6.append(v0Var.getClass().getSimpleName());
                sb6.append("{");
                sb6.append(Integer.toHexString(System.identityHashCode(this.mHost)));
                sb6.append("}");
            } else {
                sb6.append("null");
            }
        }
        sb6.append("}}");
        return sb6.toString();
    }

    public void unregisterFragmentLifecycleCallbacks(m1 m1Var) {
        z0 z0Var = this.mLifecycleCallbacksDispatcher;
        synchronized (z0Var.f7201a) {
            if (z0Var.f7201a.size() > 0) {
                ((y0) z0Var.f7201a.get(0)).getClass();
                z0Var.f7201a.remove(0);
            }
        }
    }

    public void popBackStack(String str, int i16) {
        enqueueAction(new r1(this, str, -1, i16), false);
    }

    public boolean popBackStackImmediate(String str, int i16) {
        return n(str, -1, i16);
    }

    class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new n1();

        /* renamed from: d */
        public final String f6889d;

        /* renamed from: e */
        public final int f6890e;

        public LaunchedFragmentInfo(String str, int i16) {
            this.f6889d = str;
            this.f6890e = i16;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f6889d);
            parcel.writeInt(this.f6890e);
        }

        public LaunchedFragmentInfo(Parcel parcel) {
            this.f6889d = parcel.readString();
            this.f6890e = parcel.readInt();
        }
    }

    public void popBackStack(int i16, int i17) {
        if (i16 >= 0) {
            enqueueAction(new r1(this, null, i16, i17), false);
        } else {
            throw new IllegalArgumentException("Bad id: " + i16);
        }
    }

    public boolean popBackStackImmediate(int i16, int i17) {
        if (i16 >= 0) {
            return n(null, i16, i17);
        }
        throw new IllegalArgumentException("Bad id: " + i16);
    }

    public void moveToState(Fragment fragment) {
        moveToState(fragment, this.mCurState);
    }

    public void moveToState(int i16, boolean z16) {
        v0 v0Var;
        HashMap map;
        if (this.mHost == null && i16 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z16 || i16 != this.mCurState) {
            this.mCurState = i16;
            if (USE_STATE_MANAGER) {
                f2 f2Var = this.mFragmentStore;
                Iterator it = f2Var.f6988a.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    map = f2Var.f6989b;
                    if (!zHasNext) {
                        break;
                    }
                    d2 d2Var = (d2) map.get(((Fragment) it.next()).mWho);
                    if (d2Var != null) {
                        d2Var.j();
                    }
                }
                for (d2 d2Var2 : map.values()) {
                    if (d2Var2 != null) {
                        d2Var2.j();
                        Fragment fragment = d2Var2.f6980c;
                        if (fragment.mRemoving && !fragment.isInBackStack()) {
                            f2Var.h(d2Var2);
                        }
                    }
                }
            } else {
                Iterator it5 = this.mFragmentStore.f().iterator();
                while (it5.hasNext()) {
                    moveFragmentToExpectedState((Fragment) it5.next());
                }
                Iterator it6 = ((ArrayList) this.mFragmentStore.d()).iterator();
                while (it6.hasNext()) {
                    d2 d2Var3 = (d2) it6.next();
                    Fragment fragment2 = d2Var3.f6980c;
                    if (!fragment2.mIsNewlyAdded) {
                        moveFragmentToExpectedState(fragment2);
                    }
                    if (fragment2.mRemoving && !fragment2.isInBackStack()) {
                        this.mFragmentStore.h(d2Var3);
                    }
                }
            }
            q();
            if (this.mNeedMenuInvalidate && (v0Var = this.mHost) != null && this.mCurState == 7) {
                v0Var.l();
                this.mNeedMenuInvalidate = false;
            }
        }
    }
}
