package androidx.fragment.app;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class d2 {

    /* renamed from: a */
    public final z0 f6978a;

    /* renamed from: b */
    public final f2 f6979b;

    /* renamed from: c */
    public final Fragment f6980c;

    /* renamed from: d */
    public boolean f6981d = false;

    /* renamed from: e */
    public int f6982e = -1;

    public d2(z0 z0Var, f2 f2Var, Fragment fragment) {
        this.f6978a = z0Var;
        this.f6979b = f2Var;
        this.f6980c = fragment;
    }

    public void a() {
        View view;
        View view2;
        f2 f2Var = this.f6979b;
        f2Var.getClass();
        Fragment fragment = this.f6980c;
        ViewGroup viewGroup = fragment.mContainer;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            ArrayList arrayList = f2Var.f6988a;
            int iIndexOf = arrayList.indexOf(fragment);
            int i16 = iIndexOf - 1;
            while (true) {
                if (i16 < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= arrayList.size()) {
                            break;
                        }
                        Fragment fragment2 = (Fragment) arrayList.get(iIndexOf);
                        if (fragment2.mContainer == viewGroup && (view = fragment2.mView) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    Fragment fragment3 = (Fragment) arrayList.get(i16);
                    if (fragment3.mContainer == viewGroup && (view2 = fragment3.mView) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i16--;
                }
            }
        }
        fragment.mContainer.addView(fragment.mView, iIndexOfChild);
    }

    public void b() {
        boolean zIsLoggingEnabled = FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.f6980c;
        if (zIsLoggingEnabled) {
            Objects.toString(fragment);
        }
        Fragment fragment2 = fragment.mTarget;
        d2 d2Var = null;
        f2 f2Var = this.f6979b;
        if (fragment2 != null) {
            d2 d2Var2 = (d2) f2Var.f6989b.get(fragment2.mWho);
            if (d2Var2 == null) {
                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
            }
            fragment.mTargetWho = fragment.mTarget.mWho;
            fragment.mTarget = null;
            d2Var = d2Var2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (d2Var = (d2) f2Var.f6989b.get(str)) == null) {
                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (d2Var != null && (FragmentManager.USE_STATE_MANAGER || d2Var.f6980c.mState < 1)) {
            d2Var.j();
        }
        fragment.mHost = fragment.mFragmentManager.getHost();
        fragment.mParentFragment = fragment.mFragmentManager.getParent();
        z0 z0Var = this.f6978a;
        z0Var.g(fragment, false);
        fragment.performAttach();
        z0Var.b(fragment, false);
    }

    public int c() {
        ViewGroup viewGroup;
        m3 m3Var;
        k3 k3Var;
        Fragment fragment = this.f6980c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f6982e;
        int i16 = c2.f6946a[fragment.mMaxState.ordinal()];
        if (i16 != 1) {
            iMin = i16 != 2 ? i16 != 3 ? i16 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0) : Math.min(iMin, 1) : Math.min(iMin, 5);
        }
        if (fragment.mFromLayout) {
            if (fragment.mInLayout) {
                iMin = Math.max(this.f6982e, 2);
                View view = fragment.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f6982e < 4 ? Math.min(iMin, fragment.mState) : Math.min(iMin, 1);
            }
        }
        if (!fragment.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        k3 k3Var2 = null;
        if (FragmentManager.USE_STATE_MANAGER && (viewGroup = fragment.mContainer) != null) {
            n3 n3VarF = n3.f(viewGroup, fragment.getParentFragmentManager());
            n3VarF.getClass();
            m3 m3VarD = n3VarF.d(fragment);
            if (m3VarD != null) {
                k3Var = m3VarD.f7076b;
            } else {
                Iterator it = n3VarF.f7097c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        m3Var = null;
                        break;
                    }
                    m3Var = (m3) it.next();
                    if (m3Var.f7077c.equals(fragment) && !m3Var.f7080f) {
                        break;
                    }
                }
                if (m3Var != null) {
                    k3Var = m3Var.f7076b;
                }
            }
            k3Var2 = k3Var;
        }
        if (k3Var2 == k3.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (k3Var2 == k3.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else if (fragment.mRemoving) {
            iMin = fragment.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (fragment.mDeferStart && fragment.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        return iMin;
    }

    public void d() {
        boolean zIsLoggingEnabled = FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.f6980c;
        if (zIsLoggingEnabled) {
            Objects.toString(fragment);
        }
        if (fragment.mIsCreated) {
            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
            fragment.mState = 1;
            return;
        }
        Bundle bundle = fragment.mSavedFragmentState;
        z0 z0Var = this.f6978a;
        z0Var.h(fragment, bundle, false);
        fragment.performCreate(fragment.mSavedFragmentState);
        z0Var.c(fragment, fragment.mSavedFragmentState, false);
    }

    public void e() {
        String resourceName;
        Fragment fragment = this.f6980c;
        if (fragment.mFromLayout) {
            return;
        }
        if (FragmentManager.isLoggingEnabled(3)) {
            Objects.toString(fragment);
        }
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            int i16 = fragment.mContainerId;
            if (i16 == 0) {
                viewGroup = null;
            } else {
                if (i16 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + fragment + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.getContainer().b(fragment.mContainerId);
                if (viewGroup == null && !fragment.mRestored) {
                    try {
                        resourceName = fragment.getResources().getResourceName(fragment.mContainerId);
                    } catch (Resources.NotFoundException unused) {
                        resourceName = Platform.UNKNOWN;
                    }
                    throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + resourceName + ") for fragment " + fragment);
                }
            }
        }
        fragment.mContainer = viewGroup;
        fragment.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, fragment.mSavedFragmentState);
        View view = fragment.mView;
        if (view != null) {
            boolean z16 = false;
            view.setSaveFromParentEnabled(false);
            fragment.mView.setTag(R.id.gd_, fragment);
            if (viewGroup != null) {
                a();
            }
            if (fragment.mHidden) {
                View view2 = fragment.mView;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "androidx/fragment/app/FragmentStateManager", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "androidx/fragment/app/FragmentStateManager", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = fragment.mView;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.a1.b(view3)) {
                g4.b1.c(fragment.mView);
            } else {
                View view4 = fragment.mView;
                view4.addOnAttachStateChangeListener(new b2(this, view4));
            }
            fragment.performViewCreated();
            this.f6978a.m(fragment, fragment.mView, fragment.mSavedFragmentState, false);
            int visibility = fragment.mView.getVisibility();
            float alpha = fragment.mView.getAlpha();
            if (FragmentManager.USE_STATE_MANAGER) {
                fragment.setPostOnViewCreatedAlpha(alpha);
                if (fragment.mContainer != null && visibility == 0) {
                    View viewFindFocus = fragment.mView.findFocus();
                    if (viewFindFocus != null) {
                        fragment.setFocusedView(viewFindFocus);
                        if (FragmentManager.isLoggingEnabled(2)) {
                            viewFindFocus.toString();
                            Objects.toString(fragment);
                        }
                    }
                    View view5 = fragment.mView;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList2);
                    ie0.a.d(view5, arrayList2.toArray(), "androidx/fragment/app/FragmentStateManager", "createView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view5.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(view5, "androidx/fragment/app/FragmentStateManager", "createView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            } else {
                if (visibility == 0 && fragment.mContainer != null) {
                    z16 = true;
                }
                fragment.mIsNewlyAdded = z16;
            }
        }
        fragment.mState = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f() {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.d2.f():void");
    }

    public void g() {
        View view;
        boolean zIsLoggingEnabled = FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.f6980c;
        if (zIsLoggingEnabled) {
            Objects.toString(fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        fragment.performDestroyView();
        this.f6978a.n(fragment, false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.setValue(null);
        fragment.mInLayout = false;
    }

    public void h() {
        boolean zIsLoggingEnabled = FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.f6980c;
        if (zIsLoggingEnabled) {
            Objects.toString(fragment);
        }
        fragment.performDetach();
        boolean z16 = false;
        this.f6978a.e(fragment, false);
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z16 = true;
        }
        if (!z16) {
            w1 w1Var = this.f6979b.f6990c;
            if (!(w1Var.f7177d.containsKey(fragment.mWho) ? w1Var.f7180g ? w1Var.f7181h : true ^ w1Var.f7182i : true)) {
                return;
            }
        }
        if (FragmentManager.isLoggingEnabled(3)) {
            Objects.toString(fragment);
        }
        fragment.initState();
    }

    public void i() {
        Fragment fragment = this.f6980c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.isLoggingEnabled(3)) {
                Objects.toString(fragment);
            }
            fragment.performCreateView(fragment.performGetLayoutInflater(fragment.mSavedFragmentState), null, fragment.mSavedFragmentState);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R.id.gd_, fragment);
                if (fragment.mHidden) {
                    View view2 = fragment.mView;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "androidx/fragment/app/FragmentStateManager", "ensureInflatedView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "androidx/fragment/app/FragmentStateManager", "ensureInflatedView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                fragment.performViewCreated();
                this.f6978a.m(fragment, fragment.mView, fragment.mSavedFragmentState, false);
                fragment.mState = 2;
            }
        }
    }

    public void j() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z16 = this.f6981d;
        Fragment fragment = this.f6980c;
        if (z16) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(fragment);
                return;
            }
            return;
        }
        try {
            this.f6981d = true;
            while (true) {
                int iC = c();
                int i16 = fragment.mState;
                if (iC == i16) {
                    if (FragmentManager.USE_STATE_MANAGER && fragment.mHiddenChanged) {
                        if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                            n3 n3VarF = n3.f(viewGroup, fragment.getParentFragmentManager());
                            boolean z17 = fragment.mHidden;
                            k3 k3Var = k3.NONE;
                            if (z17) {
                                n3VarF.getClass();
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    Objects.toString(fragment);
                                }
                                n3VarF.a(l3.GONE, k3Var, this);
                            } else {
                                n3VarF.getClass();
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    Objects.toString(fragment);
                                }
                                n3VarF.a(l3.VISIBLE, k3Var, this);
                            }
                        }
                        FragmentManager fragmentManager = fragment.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.invalidateMenuForFragment(fragment);
                        }
                        fragment.mHiddenChanged = false;
                        fragment.onHiddenChanged(fragment.mHidden);
                    }
                    return;
                }
                z0 z0Var = this.f6978a;
                if (iC <= i16) {
                    switch (i16 - 1) {
                        case -1:
                            h();
                            break;
                        case 0:
                            f();
                            break;
                        case 1:
                            g();
                            fragment.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                Objects.toString(fragment);
                            }
                            if (fragment.mView != null && fragment.mSavedViewState == null) {
                                n();
                            }
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                n3 n3VarF2 = n3.f(viewGroup3, fragment.getParentFragmentManager());
                                n3VarF2.getClass();
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    Objects.toString(fragment);
                                }
                                n3VarF2.a(l3.REMOVED, k3.REMOVING, this);
                            }
                            fragment.mState = 3;
                            break;
                        case 4:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performStop();
                            z0Var.l(fragment, false);
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performPause();
                            z0Var.f(fragment, false);
                            break;
                    }
                } else {
                    switch (i16 + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            d();
                            break;
                        case 2:
                            i();
                            e();
                            break;
                        case 3:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performActivityCreated(fragment.mSavedFragmentState);
                            z0Var.a(fragment, fragment.mSavedFragmentState, false);
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                n3 n3VarF3 = n3.f(viewGroup2, fragment.getParentFragmentManager());
                                l3 l3VarB = l3.b(fragment.mView.getVisibility());
                                n3VarF3.getClass();
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    Objects.toString(fragment);
                                }
                                n3VarF3.a(l3VarB, k3.ADDING, this);
                            }
                            fragment.mState = 4;
                            break;
                        case 5:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performStart();
                            z0Var.k(fragment, false);
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            l();
                            break;
                    }
                }
            }
        } finally {
            this.f6981d = false;
        }
    }

    public void k(ClassLoader classLoader) {
        Fragment fragment = this.f6980c;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("android:view_registry_state");
        fragment.mTargetWho = fragment.mSavedFragmentState.getString("android:target_state");
        if (fragment.mTargetWho != null) {
            fragment.mTargetRequestCode = fragment.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Boolean bool = fragment.mSavedUserVisibleHint;
        if (bool != null) {
            fragment.mUserVisibleHint = bool.booleanValue();
            fragment.mSavedUserVisibleHint = null;
        } else {
            fragment.mUserVisibleHint = fragment.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        if (fragment.mUserVisibleHint) {
            return;
        }
        fragment.mDeferStart = true;
    }

    public void l() {
        boolean zIsLoggingEnabled = FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.f6980c;
        if (zIsLoggingEnabled) {
            Objects.toString(fragment);
        }
        View focusedView = fragment.getFocusedView();
        if (focusedView != null) {
            boolean z16 = true;
            if (focusedView != fragment.mView) {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent == null) {
                        z16 = false;
                        break;
                    } else if (parent == fragment.mView) {
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
            }
            if (z16) {
                focusedView.requestFocus();
                if (FragmentManager.isLoggingEnabled(2)) {
                    focusedView.toString();
                    Objects.toString(fragment);
                    Objects.toString(fragment.mView.findFocus());
                }
            }
        }
        fragment.setFocusedView(null);
        fragment.performResume();
        this.f6978a.i(fragment, false);
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    public final Bundle m() {
        Bundle bundle = new Bundle();
        Fragment fragment = this.f6980c;
        fragment.performSaveInstanceState(bundle);
        this.f6978a.j(fragment, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (fragment.mView != null) {
            n();
        }
        if (fragment.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", fragment.mSavedViewState);
        }
        if (fragment.mSavedViewRegistryState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", fragment.mSavedViewRegistryState);
        }
        if (!fragment.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", fragment.mUserVisibleHint);
        }
        return bundle;
    }

    public void n() {
        Fragment fragment = this.f6980c;
        if (fragment.mView == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        fragment.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            fragment.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        fragment.mViewLifecycleOwner.f6948e.b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        fragment.mSavedViewRegistryState = bundle;
    }

    public d2(z0 z0Var, f2 f2Var, ClassLoader classLoader, u0 u0Var, FragmentState fragmentState) {
        this.f6978a = z0Var;
        this.f6979b = f2Var;
        Fragment fragmentA = u0Var.a(classLoader, fragmentState.f6899d);
        this.f6980c = fragmentA;
        Bundle bundle = fragmentState.f6908p;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentA.setArguments(bundle);
        fragmentA.mWho = fragmentState.f6900e;
        fragmentA.mFromLayout = fragmentState.f6901f;
        fragmentA.mRestored = true;
        fragmentA.mFragmentId = fragmentState.f6902g;
        fragmentA.mContainerId = fragmentState.f6903h;
        fragmentA.mTag = fragmentState.f6904i;
        fragmentA.mRetainInstance = fragmentState.f6905m;
        fragmentA.mRemoving = fragmentState.f6906n;
        fragmentA.mDetached = fragmentState.f6907o;
        fragmentA.mHidden = fragmentState.f6909q;
        fragmentA.mMaxState = androidx.lifecycle.n.values()[fragmentState.f6910r];
        Bundle bundle2 = fragmentState.f6911s;
        if (bundle2 != null) {
            fragmentA.mSavedFragmentState = bundle2;
        } else {
            fragmentA.mSavedFragmentState = new Bundle();
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(fragmentA);
        }
    }

    public d2(z0 z0Var, f2 f2Var, Fragment fragment, FragmentState fragmentState) {
        this.f6978a = z0Var;
        this.f6979b = f2Var;
        this.f6980c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = fragmentState.f6911s;
        if (bundle != null) {
            fragment.mSavedFragmentState = bundle;
        } else {
            fragment.mSavedFragmentState = new Bundle();
        }
    }
}
