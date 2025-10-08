package com.tencent.mm.ui.vas;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.v0;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.base.preference.MMPreferenceFragment;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.vas.fragment.VASBaseFragment;
import com.tencent.mm.ui.vas.launcher.FragmentContainerView;
import com.tencent.mm.ui.vas.launcher.VASLauncher;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import com.tencent.mm.ui.y9;
import d05.z;
import di5.l;
import eo.j0;
import g4.o1;
import g4.x0;
import j45.a0;
import j45.b;
import j45.b0;
import j45.d0;
import j45.e0;
import j45.f0;
import j45.w;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import q45.c;
import q45.d;
import q45.e;
import r45.a;
import s45.f;
import y45.v2;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/ui/vas/VASCommonFragment;", "Lcom/tencent/mm/ui/vas/fragment/VASBaseFragment;", "Ly45/v2;", "Lj45/b;", "Lfw4/b;", "<init>", "()V", "j45/a0", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class VASCommonFragment extends VASBaseFragment implements v2, b, fw4.b {
    public static final a0 Q = new a0(null);
    public boolean F;
    public a G;
    public final ArrayList H;
    public float I;

    /* renamed from: J */
    public final y9 f197738J;
    public final g K;
    public boolean L;
    public FrameLayout M;
    public FrameLayout N;
    public v45.b P;

    /* renamed from: p */
    public VASActivity f197740p;

    /* renamed from: q */
    public VASCommonFragment f197741q;

    /* renamed from: r */
    public View f197742r;

    /* renamed from: s */
    public FrameLayout f197743s;

    /* renamed from: t */
    public View f197744t;

    /* renamed from: u */
    public View f197745u;

    /* renamed from: v */
    public View f197746v;

    /* renamed from: w */
    public View f197747w;

    /* renamed from: x */
    public SwipeBackLayout f197748x;

    /* renamed from: y */
    public ViewGroup f197749y;

    /* renamed from: z */
    public boolean f197750z;

    /* renamed from: o */
    public final String f197739o = "MicroMsg.VAS.VASCommonFragment@" + hashCode();
    public Intent A = new Intent();
    public q45.g B = d.f333114c;
    public q45.g C = c.f333113c;
    public q45.g D = q45.b.f333112c;
    public q45.g E = e.f333115c;

    public VASCommonFragment() {
        h.a(e0.f276811d);
        this.H = new ArrayList();
        this.f197738J = new f0(this);
        this.K = h.a(new b0(this));
    }

    @Override // y45.v2
    public void E(int i16, int i17, int i18, int i19, float f16) {
        View view;
        if (f16 <= 0.0f) {
            VASCommonFragment vASCommonFragment = this.f197741q;
            view = vASCommonFragment != null ? vASCommonFragment.f197742r : null;
            if (view == null) {
                return;
            }
            view.setTranslationX(0.0f);
            return;
        }
        float f17 = this.I * (1.0f - f16);
        VASCommonFragment vASCommonFragment2 = this.f197741q;
        view = vASCommonFragment2 != null ? vASCommonFragment2.f197742r : null;
        if (view == null) {
            return;
        }
        view.setTranslationX(f17);
    }

    @Override // y45.v2
    public boolean J() {
        return false;
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment
    public c1 N(Class modelClass) {
        o.g(modelClass, "modelClass");
        VASActivity vASActivity = this.f197740p;
        o.d(vASActivity);
        c1 c1VarA = z.f207384a.a(vASActivity).a(modelClass);
        o.f(c1VarA, "get(...)");
        return c1VarA;
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment
    /* renamed from: O, reason: from getter */
    public String getF197751d() {
        return this.f197739o;
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment
    public Set P() {
        return null;
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment
    public void S(HashSet set) {
        o.g(set, "set");
        super.S(set);
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            vASActivity.superImportUIComponents(set);
        }
    }

    public final View T() {
        View view = getView();
        o.d(view);
        return view;
    }

    public final void V(l callback) {
        o.g(callback, "callback");
        ArrayList arrayList = this.H;
        if (arrayList.contains(callback)) {
            return;
        }
        arrayList.add(callback);
    }

    public final void W(boolean z16) {
        SwipeBackLayout swipeBackLayout;
        FragmentActivity activity = getActivity();
        MMFragmentActivity mMFragmentActivity = activity instanceof MMFragmentActivity ? (MMFragmentActivity) activity : null;
        if (mMFragmentActivity == null || (swipeBackLayout = mMFragmentActivity.getSwipeBackLayout()) == null) {
            return;
        }
        swipeBackLayout.setEnableGesture(z16);
    }

    public final void X(boolean z16) {
        if (f0()) {
            W(z16);
            SwipeBackLayout swipeBackLayout = this.f197748x;
            if (swipeBackLayout != null) {
                swipeBackLayout.setEnableGesture(false);
                return;
            }
            return;
        }
        W(false);
        SwipeBackLayout swipeBackLayout2 = this.f197748x;
        if (swipeBackLayout2 != null) {
            swipeBackLayout2.setEnableGesture(z16);
        }
    }

    public final q45.a Y() {
        FragmentActivity activity = getActivity();
        VASCommonActivity vASCommonActivity = activity instanceof VASCommonActivity ? (VASCommonActivity) activity : null;
        if (vASCommonActivity != null) {
            return (q45.a) ((n) vASCommonActivity.f197737g).getValue();
        }
        return null;
    }

    public Class Z() {
        return VASCommonFragment.class;
    }

    @Override // y45.v2
    public boolean a(MotionEvent motionEvent) {
        getF197751d();
        MotionEvent.actionToString(motionEvent != null ? motionEvent.getAction() : -1);
        return false;
    }

    @Override // y45.v2
    public int b(boolean z16) {
        getF197751d();
        return 1;
    }

    public final void b0(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        FragmentActivity activity = getActivity();
        boolean z16 = activity instanceof VASCommonActivity;
        if (!z16) {
            VASActivity vASActivity = this.f197740p;
            if (!((vASActivity == null || vASActivity.getDisableCommonAreaControl()) ? false : true)) {
                return;
            }
        }
        if (z16) {
            ((VASCommonActivity) activity).N6();
        }
        ViewGroup viewGroup = this.f197749y;
        if (viewGroup != null && (viewGroup instanceof s35.h)) {
            ((s35.h) viewGroup).C(true);
        }
        if (this.L) {
            View view = this.f197746v;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/vas/VASCommonFragment", "handleActionBarAndStatusBar", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/vas/VASCommonFragment", "handleActionBarAndStatusBar", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            int iA = j0.a(getContext(), -1);
            View view2 = this.f197746v;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/vas/VASCommonFragment", "handleActionBarAndStatusBar", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/vas/VASCommonFragment", "handleActionBarAndStatusBar", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = this.f197746v;
            if (view3 != null && (layoutParams = view3.getLayoutParams()) != null) {
                layoutParams.height = iA;
                View view4 = this.f197746v;
                if (view4 != null) {
                    view4.setLayoutParams(layoutParams);
                }
            }
            q45.a aVarY = Y();
            if (aVarY != null) {
                VASCommonActivity vASCommonActivity = ((w) aVarY).f276848a;
                ViewGroup.LayoutParams layoutParams2 = vASCommonActivity.M6().getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = iA;
                    vASCommonActivity.M6().setLayoutParams(marginLayoutParams);
                }
            }
        }
        d0();
        if (bundle == null) {
            VASActivity vASActivity2 = this.f197740p;
            if (vASActivity2 != null) {
                vASActivity2.setActionbarColor(vASActivity2.getActionbarColor());
                return;
            }
            return;
        }
        if (bundle.containsKey("KEY_ACTIONBAR_COLOR")) {
            int i16 = bundle.getInt("KEY_ACTIONBAR_COLOR");
            VASActivity vASActivity3 = this.f197740p;
            if (vASActivity3 == null) {
                return;
            }
            vASActivity3.setActionbarColor(i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c0(java.lang.String r6) {
        /*
            r5 = this;
            android.widget.FrameLayout r6 = r5.f197743s
            r0 = 0
            r1 = 2131322497(0x7f096681, float:1.8263647E38)
            if (r6 == 0) goto Lb
            r6.setTag(r1, r0)
        Lb:
            com.tencent.mm.ui.vas.VASActivity r6 = r5.f197740p
            r2 = 1
            r3 = 0
            if (r6 == 0) goto L19
            boolean r6 = r6.isSupportNavigationSwipeBack()
            if (r6 != r2) goto L19
            r6 = r2
            goto L1a
        L19:
            r6 = r3
        L1a:
            if (r6 == 0) goto L2c
            com.tencent.mm.ui.vas.VASActivity r6 = r5.f197740p
            if (r6 == 0) goto L28
            boolean r6 = r6.isUseViewToSetFragmentBack()
            if (r6 != r2) goto L28
            r6 = r2
            goto L29
        L28:
            r6 = r3
        L29:
            if (r6 == 0) goto L2c
            goto L2d
        L2c:
            r2 = r3
        L2d:
            r5.getF197751d()
            com.tencent.mm.ui.vas.VASCommonFragment r6 = r5.f197741q
            if (r2 != 0) goto L35
            goto L73
        L35:
            if (r6 == 0) goto L39
            android.view.View r0 = r6.f197742r
        L39:
            android.widget.FrameLayout r6 = r5.f197743s
            if (r0 == 0) goto L73
            if (r6 == 0) goto L73
            android.view.ViewParent r2 = r0.getParent()
            boolean r4 = kotlin.jvm.internal.o.b(r2, r6)
            if (r4 == 0) goto L53
            r6.getChildCount()
            java.util.Objects.toString(r2)
            r0.toString()
            goto L61
        L53:
            if (r2 != 0) goto L61
            r6.addView(r0, r3)
            r6.setTag(r1, r0)
            r6.getChildCount()
            r0.toString()
        L61:
            java.util.WeakHashMap r6 = g4.o1.f235921a
            r6 = 4
            g4.x0.s(r0, r6)
            float r6 = r0.getTranslationX()
            r5.I = r6
            r5.getF197751d()
            r0.hashCode()
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.vas.VASCommonFragment.c0(java.lang.String):void");
    }

    @Override // y45.v2
    public boolean d(MotionEvent motionEvent) {
        return false;
    }

    public void d0() {
        ViewGroup.LayoutParams layoutParams;
        Window window;
        View decorView;
        FragmentActivity activity = getActivity();
        boolean z16 = (((activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? 0 : decorView.getSystemUiVisibility()) & 2) == 0;
        getF197751d();
        if (z16) {
            View view = this.f197747w;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/vas/VASCommonFragment", "handleNavigationBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/vas/VASCommonFragment", "handleNavigationBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f197747w;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/vas/VASCommonFragment", "handleNavigationBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/vas/VASCommonFragment", "handleNavigationBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = this.f197747w;
        if (view3 == null || (layoutParams = view3.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = nk.c(getContext());
        View view4 = this.f197747w;
        if (view4 == null) {
            return;
        }
        view4.setLayoutParams(layoutParams);
    }

    @Override // y45.v2
    public int e() {
        return 0;
    }

    public final boolean e0() {
        SwipeBackLayout swipeBackLayout;
        if (!f0()) {
            SwipeBackLayout swipeBackLayout2 = this.f197748x;
            return swipeBackLayout2 != null && swipeBackLayout2.f198033h;
        }
        FragmentActivity activity = getActivity();
        MMFragmentActivity mMFragmentActivity = activity instanceof MMFragmentActivity ? (MMFragmentActivity) activity : null;
        return (mMFragmentActivity == null || (swipeBackLayout = mMFragmentActivity.getSwipeBackLayout()) == null || !swipeBackLayout.f198033h) ? false : true;
    }

    @Override // y45.v2
    public boolean enableSwipeBack() {
        return false;
    }

    public final boolean f0() {
        return !this.A.getBooleanExtra(VASActivity.KEY_DISABLE_ACTIVITY_SWIPE_BACK, false) && this.f197741q == null;
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment
    public int getLayoutId() {
        VASActivity vASActivity = this.f197740p;
        int curLayoutId = vASActivity != null ? vASActivity.getCurLayoutId() : -1;
        if (curLayoutId != 0) {
            return curLayoutId;
        }
        UIComponent uIComponent = this.f197754g;
        return uIComponent != null ? uIComponent.getLayoutId() : -1;
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return ((n45.e) ((n) this.K).getValue()).f308738f;
    }

    public void h0() {
        FrameLayout frameLayout = this.f197743s;
        FragmentContainerView fragmentContainerView = frameLayout instanceof FragmentContainerView ? (FragmentContainerView) frameLayout : null;
        if (fragmentContainerView != null) {
            Object tag = fragmentContainerView.getTag(R.id.s__);
            View view = tag instanceof View ? (View) tag : null;
            if (view != null) {
                fragmentContainerView.removeView(view);
            }
        }
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            this.P = v45.c.b(vASActivity.getWindow(), false);
            getF197751d();
            Objects.toString(this.P);
        }
    }

    public void j0() {
        FrameLayout frameLayout = this.N;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = is4.a.h(getActivity(), R.dimen.ay);
        }
        VASActivity vASActivity = this.f197740p;
        androidx.appcompat.app.b mActionBar = vASActivity != null ? vASActivity.getMActionBar() : null;
        j45.e eVar = mActionBar instanceof j45.e ? (j45.e) mActionBar : null;
        ViewGroup viewGroup = eVar != null ? eVar.f276809b : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            vASActivity.callOnActivityResult(i16, i17, intent);
        }
        getF197751d();
        Objects.toString(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        o.g(activity, "activity");
        getF197751d();
        activity.toString();
        super.onAttach(activity);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        f fVar = MMFragmentActivity.aReporter;
        VASActivity vASActivity = this.f197740p;
        fVar.d(vASActivity != null ? vASActivity.getIntent() : null);
        FragmentActivity activity = getActivity();
        this.f197743s = activity != null ? (FrameLayout) activity.findViewById(R.id.hys) : null;
        super.onCreate(bundle);
        getF197751d();
        y9 y9Var = this.f197738J;
        VASActivity vASActivity2 = this.f197740p;
        y9Var.f0(vASActivity2, vASActivity2);
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i16, boolean z16, int i17) {
        if (((i17 == R.anim.f7 || i17 == R.anim.f8) || i17 == R.anim.f9) || i17 == R.anim.f_) {
            return null;
        }
        return super.onCreateAnimation(i16, z16, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x0143  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator onCreateAnimator(int r17, boolean r18, int r19) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.vas.VASCommonFragment.onCreateAnimator(int, boolean, int):android.animation.Animator");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        o.g(menu, "menu");
        o.g(inflater, "inflater");
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            vASActivity.onCreateOptionsMenu(menu);
        }
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        SwipeBackLayout swipeBackLayout;
        o.g(inflater, "inflater");
        m2.j(getF197751d(), "onCreateView:" + getId(), null);
        setHasOptionsMenu(true);
        View viewW = this.f197738J.w();
        this.f197742r = viewW;
        if (viewW != null) {
            HashSet hashSet = this.f197753f;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((UIComponent) it.next()).setRootView(viewW);
            }
            if (!this.f197750z) {
                this.f197756i = viewW;
                Iterator it5 = hashSet.iterator();
                while (it5.hasNext()) {
                    ((UIComponent) it5.next()).onCreateBefore(bundle);
                }
                this.f197750z = true;
            }
        }
        View view = this.f197742r;
        VASActivity vASActivity = this.f197740p;
        boolean z16 = vASActivity != null && vASActivity.isSupportNavigationSwipeBack();
        boolean zF0 = f0();
        boolean z17 = z16 && !zF0;
        SwipeBackLayout swipeBackLayout2 = this.f197748x;
        if (swipeBackLayout2 != null) {
            this.f197742r = swipeBackLayout2;
            view = swipeBackLayout2;
        } else if (z17) {
            View view2 = this.f197756i;
            o.d(view2);
            ViewParent parent = view2.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.cxh, viewGroup2, false);
                o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.SwipeBackLayout");
                viewGroup2.removeView(view2);
                viewGroup2.addView(this.f197748x);
                swipeBackLayout = (SwipeBackLayout) viewInflate;
            } else {
                View viewInflate2 = LayoutInflater.from(getActivity()).inflate(R.layout.cxh, (ViewGroup) null);
                o.e(viewInflate2, "null cannot be cast to non-null type com.tencent.mm.ui.widget.SwipeBackLayout");
                swipeBackLayout = (SwipeBackLayout) viewInflate2;
            }
            swipeBackLayout.addView(view2);
            swipeBackLayout.setContentView(view2);
            if (swipeBackLayout.getChildCount() > 0) {
                View childAt = swipeBackLayout.getChildAt(0);
                swipeBackLayout.removeView(childAt);
                s35.h hVar = new s35.h(swipeBackLayout.getContext());
                hVar.addView(childAt, new FrameLayout.LayoutParams(-1, -1));
                swipeBackLayout.addView(hVar);
                swipeBackLayout.setContentView(hVar);
                this.f197749y = hVar;
            }
            swipeBackLayout.d(true);
            swipeBackLayout.setAutoResetToNoTranslucent(false);
            swipeBackLayout.setSwipeGestureDelegate(new d0(this));
            swipeBackLayout.setSwipeBackListener(this);
            this.f197748x = swipeBackLayout;
            getF197751d();
            this.f197742r = swipeBackLayout;
            view = swipeBackLayout;
        }
        if (z16) {
            X(true);
        }
        String f197739o = getF197751d();
        StringBuilder sb6 = new StringBuilder("onCreateView isNeedInitSwipeBack:");
        sb6.append(z17);
        sb6.append(" isSupportNavigationSwipeBack:");
        sb6.append(z16);
        sb6.append(" isUseActivitySwipeBack:");
        sb6.append(zF0);
        sb6.append(" lastSwipeBackLayout:");
        sb6.append(swipeBackLayout2 != null);
        sb6.append(" returnView:");
        sb6.append(view);
        m2.j(f197739o, sb6.toString(), null);
        return view;
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        getF197751d();
        super.onDestroy();
        if (this.F) {
            return;
        }
        onPagePopExitAnimBegin();
        onPagePopExitAnimEnd();
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        getF197751d();
        super.onDestroyView();
    }

    @Override // fw4.b
    public void onPageEnterAnimBegin() {
        if (this.A.getBooleanExtra(VASActivity.KEY_VAS_LAUNCHER_ENTER_PAGE, false)) {
            FragmentActivity activity = getActivity();
            VASLauncher vASLauncher = activity instanceof VASLauncher ? (VASLauncher) activity : null;
            if (vASLauncher != null) {
                vASLauncher.P6();
            }
        }
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            vASActivity.onPageEnterAnimBegin();
        }
    }

    @Override // fw4.b
    public void onPageEnterAnimEnd() {
        if (this.A.getBooleanExtra(VASActivity.KEY_VAS_LAUNCHER_ENTER_PAGE, false)) {
            MMPreferenceFragment.O();
        }
        getF197751d();
        c0("onPageEnterAnimEnd");
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            vASActivity.onPageEnterAnimEnd();
        }
    }

    @Override // fw4.b
    public void onPageExitAnimBegin() {
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            vASActivity.onPageExitAnimBegin();
        }
    }

    @Override // fw4.b
    public void onPageExitAnimEnd() {
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            vASActivity.onPageExitAnimEnd();
        }
    }

    @Override // fw4.b
    public void onPagePopEnterAnimBegin() {
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            vASActivity.onPagePopEnterAnimBegin();
        }
    }

    @Override // fw4.b
    public void onPagePopEnterAnimEnd() {
        Window window;
        Window window2;
        Window window3;
        getF197751d();
        c0("onPagePopEnterAnimEnd");
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            vASActivity.onPagePopEnterAnimEnd();
        }
        v45.b bVar = this.P;
        if (bVar != null) {
            VASActivity vASActivity2 = this.f197740p;
            v45.b bVarB = null;
            v45.b bVarB2 = (vASActivity2 == null || (window3 = vASActivity2.getWindow()) == null) ? null : v45.c.b(window3, false);
            VASActivity vASActivity3 = this.f197740p;
            if (vASActivity3 != null && (window2 = vASActivity3.getWindow()) != null) {
                v45.c.a(window2, bVar);
            }
            VASActivity vASActivity4 = this.f197740p;
            if (vASActivity4 != null && (window = vASActivity4.getWindow()) != null) {
                bVarB = v45.c.b(window, false);
            }
            getF197751d();
            Objects.toString(bVarB2);
            Objects.toString(bVarB);
        }
    }

    @Override // fw4.b
    public void onPagePopExitAnimBegin() {
        if (this.A.getBooleanExtra(VASActivity.KEY_VAS_LAUNCHER_ENTER_PAGE, false)) {
            getF197751d();
            FragmentActivity activity = getActivity();
            if (activity instanceof VASLauncher) {
                ((VASLauncher) activity).O6();
            }
        }
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            vASActivity.onPagePopExitAnimBegin();
        }
    }

    @Override // fw4.b
    public void onPagePopExitAnimEnd() {
        if (this.A.getBooleanExtra(VASActivity.KEY_VAS_LAUNCHER_ENTER_PAGE, false)) {
            getF197751d();
            VASActivity vASActivity = this.f197740p;
            if (vASActivity != null) {
                vASActivity.finish();
            }
        }
        this.F = true;
        VASActivity vASActivity2 = this.f197740p;
        if (vASActivity2 != null) {
            vASActivity2.onPagePopExitAnimEnd();
        }
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        getF197751d();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        o.g(menu, "menu");
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            vASActivity.onPrepareOptionsMenu(menu);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            vASActivity.onRequestPermissionsResult(i16, permissions, grantResults);
        }
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        View view;
        super.onResume();
        getF197751d();
        VASCommonFragment vASCommonFragment = this.f197741q;
        ViewParent parent = null;
        Objects.toString(vASCommonFragment != null ? vASCommonFragment.f197742r : null);
        VASCommonFragment vASCommonFragment2 = this.f197741q;
        if (vASCommonFragment2 != null && (view = vASCommonFragment2.f197742r) != null) {
            parent = view.getParent();
        }
        Objects.toString(parent);
        FrameLayout frameLayout = this.f197743s;
        if (frameLayout != null) {
            frameLayout.getChildCount();
        }
        View view2 = this.f197742r;
        if (view2 != null) {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.s(view2, 1);
        }
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        o.g(outState, "outState");
        super.onSaveInstanceState(outState);
        getF197751d();
        outState.toString();
        VASActivity vASActivity = this.f197740p;
        outState.putInt("KEY_ACTIONBAR_COLOR", vASActivity != null ? vASActivity.getActionbarColor() : 0);
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        getF197751d();
        view.toString();
        Objects.toString(bundle);
        this.f197744t = view.findViewById(R.id.hvf);
        this.f197745u = view.findViewById(R.id.el);
        this.f197746v = view.findViewById(R.id.owf);
        this.f197747w = view.findViewById(R.id.ow4);
        VASActivity vASActivity = this.f197740p;
        if (vASActivity != null) {
            getLifecycle().a(vASActivity);
        }
        b0(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
        super.setArguments(bundle);
        Intent intent = new Intent();
        this.A = intent;
        if (bundle == null) {
            bundle = new Bundle();
        }
        intent.putExtras(bundle);
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        v0 v0Var;
        o.g(context, "context");
        getF197751d();
        context.toString();
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(VASActivity.KEY_CLS);
            o.e(serializable, "null cannot be cast to non-null type java.lang.Class<com.tencent.mm.ui.vas.VASActivity>");
            FragmentActivity activity = getActivity();
            VASActivity vASActivity = (VASActivity) ((Class) serializable).getConstructor(new Class[0]).newInstance(new Object[0]);
            this.f197740p = vASActivity;
            if (vASActivity != null && (v0Var = vASActivity.get_hostCallback()) != null) {
                Field declaredField = FragmentManager.class.getDeclaredField("mHost");
                declaredField.setAccessible(true);
                declaredField.set(getChildFragmentManager(), v0Var);
            }
            VASActivity vASActivity2 = this.f197740p;
            if (vASActivity2 != null) {
                vASActivity2.set_childFragmentManager(getChildFragmentManager());
            }
            VASActivity vASActivity3 = this.f197740p;
            if (vASActivity3 != null) {
                vASActivity3.set_parentFragmentManager(getParentFragmentManager());
            }
            VASActivity vASActivity4 = this.f197740p;
            if (vASActivity4 != null) {
                vASActivity4.set_fragment(this);
            }
            if (activity != null) {
                VASActivity vASActivity5 = this.f197740p;
                if (vASActivity5 != null) {
                    vASActivity5.set_activity(activity);
                }
                VASActivity vASActivity6 = this.f197740p;
                if (vASActivity6 != null) {
                    vASActivity6.setInnerContext(activity);
                }
                try {
                    Field declaredField2 = Activity.class.getDeclaredField("mApplication");
                    declaredField2.setAccessible(true);
                    declaredField2.set(this.f197740p, activity.getApplication());
                } catch (Throwable th6) {
                    m2.n(getF197751d(), th6, "onAttach application err", new Object[0]);
                }
                try {
                    Field declaredField3 = Activity.class.getDeclaredField("mMainThread");
                    declaredField3.setAccessible(true);
                    declaredField3.set(this.f197740p, declaredField3.get(activity));
                    Field declaredField4 = Activity.class.getDeclaredField("mInstrumentation");
                    declaredField4.setAccessible(true);
                    declaredField4.set(this.f197740p, declaredField4.get(activity));
                    Field declaredField5 = Activity.class.getDeclaredField("mComponent");
                    declaredField5.setAccessible(true);
                    Intent intent = this.A;
                    declaredField5.set(this.f197740p, intent != null ? intent.getComponent() : null);
                } catch (Throwable th7) {
                    m2.n(getF197751d(), th7, "bindRealActivityData err", new Object[0]);
                }
            }
            VASActivity vASActivity7 = this.f197740p;
            if (vASActivity7 != null) {
                vASActivity7.onInited();
            }
            VASActivity vASActivity8 = this.f197740p;
            if (vASActivity8 != null) {
                vASActivity8.initVasController();
            }
            VASActivity vASActivity9 = this.f197740p;
            if (vASActivity9 != null) {
                vASActivity9.fixStatusbar(true);
            }
        }
        super.onAttach(context);
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((l) it.next()).invoke(this.f197740p);
        }
    }
}
