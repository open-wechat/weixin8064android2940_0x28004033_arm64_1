package com.tencent.mm.plugin.brandservice.ui.profile;

import android.R;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.i2;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import bv4.n0;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.vas.VASCommonFragment;
import is4.a;
import j45.o0;
import kk1.b;
import kk1.c;
import kk1.f;
import kk1.g;
import kk1.h;
import kk1.i;
import kk1.j;
import kk1.k;
import kk1.n;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.v;
import w65.d;
import yi1.e;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0005\u001a\u00020\u0004H\u0007\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/ui/profile/BizContactInfoDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroidx/lifecycle/x;", "Lkk1/n;", "Loh5/f0;", "onFragmentViewCreate", "Landroid/content/Context;", "activityContext", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Context;Landroid/content/Intent;)V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class BizContactInfoDialogFragment extends DialogFragment implements x, n {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f88630r = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Context f88631d;

    /* renamed from: e, reason: collision with root package name */
    public final Intent f88632e;

    /* renamed from: f, reason: collision with root package name */
    public View f88633f;

    /* renamed from: g, reason: collision with root package name */
    public VASCommonFragment f88634g;

    /* renamed from: h, reason: collision with root package name */
    public AppBarLayout f88635h;

    /* renamed from: i, reason: collision with root package name */
    public k f88636i;

    /* renamed from: m, reason: collision with root package name */
    public int f88637m;

    /* renamed from: n, reason: collision with root package name */
    public float f88638n;

    /* renamed from: o, reason: collision with root package name */
    public d f88639o;

    /* renamed from: p, reason: collision with root package name */
    public int f88640p;

    /* renamed from: q, reason: collision with root package name */
    public final Runnable f88641q;

    public BizContactInfoDialogFragment(Context activityContext, Intent intent) {
        o.g(activityContext, "activityContext");
        o.g(intent, "intent");
        this.f88631d = activityContext;
        this.f88632e = intent;
        this.f88641q = new j(this);
    }

    @Override // androidx.fragment.app.DialogFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.Theme.Translucent);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(com.tencent.mm.R.layout.a47, (ViewGroup) null);
        Dialog dialog = getDialog();
        o.d(dialog);
        dialog.requestWindowFeature(1);
        Dialog dialog2 = getDialog();
        o.d(dialog2);
        Window window = dialog2.getWindow();
        o.d(window);
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.setWindowAnimations(com.tencent.mm.R.style.f49675ff);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 80;
        window.setAttributes(attributes);
        window.setLayout(-1, -2);
        e.f437041a.g(window.getDecorView(), a.b(a3.f181960a, 12), true, false);
        window.setBackgroundDrawableResource(com.tencent.mm.R.color.a9e);
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.getDecorView().setBackgroundResource(com.tencent.mm.R.color.a9e);
        o.d(viewInflate);
        this.f88633f = viewInflate;
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setOnShowListener(new b(this));
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        View view = this.f88633f;
        if (view == null) {
            o.o("contentView");
            throw null;
        }
        view.removeCallbacks(this.f88641q);
        VASCommonFragment vASCommonFragment = this.f88634g;
        if (vASCommonFragment != null) {
            vASCommonFragment.getLifecycle().c(this);
        } else {
            o.o("profileFragment");
            throw null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        o.g(dialog, "dialog");
        super.onDismiss(dialog);
        ((kq1.a) ((v) n0.c(v.class))).t4(this);
        float f16 = this.f88638n;
        if (f16 < 1.0f) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, 1.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new c(this));
            valueAnimatorOfFloat.start();
            return;
        }
        d dVar = this.f88639o;
        if (dVar != null) {
            dVar.a(1.0f);
        }
        d dVar2 = this.f88639o;
        if (dVar2 != null) {
            dVar2.c(false, false, 0);
        }
        d dVar3 = this.f88639o;
        if (dVar3 != null) {
            dVar3.b();
        }
    }

    @l0(m.ON_RESUME)
    public final void onFragmentViewCreate() {
        if (this.f88635h == null) {
            VASCommonFragment vASCommonFragment = this.f88634g;
            if (vASCommonFragment == null) {
                o.o("profileFragment");
                throw null;
            }
            View view = vASCommonFragment.f197756i;
            AppBarLayout appBarLayout = view != null ? (AppBarLayout) view.findViewWithTag("com.tencent.mm.plugin.profile.ui.DialogContactInfoUI#AppBarLayout") : null;
            this.f88635h = appBarLayout;
            if (appBarLayout != null) {
                appBarLayout.a(new kk1.d(this));
            }
        }
        if (this.f88636i == null) {
            VASCommonFragment vASCommonFragment2 = this.f88634g;
            if (vASCommonFragment2 == null) {
                o.o("profileFragment");
                throw null;
            }
            View view2 = vASCommonFragment2.f197756i;
            View viewFindViewWithTag = view2 != null ? view2.findViewWithTag("com.tencent.mm.plugin.profile.ui.DialogContactInfoUI#DragBarContainer") : null;
            VASCommonFragment vASCommonFragment3 = this.f88634g;
            if (vASCommonFragment3 == null) {
                o.o("profileFragment");
                throw null;
            }
            View view3 = vASCommonFragment3.f197756i;
            View viewFindViewWithTag2 = view3 != null ? view3.findViewWithTag("com.tencent.mm.plugin.profile.ui.DialogContactInfoUI#DragBarLine") : null;
            VASCommonFragment vASCommonFragment4 = this.f88634g;
            if (vASCommonFragment4 == null) {
                o.o("profileFragment");
                throw null;
            }
            View view4 = vASCommonFragment4.f197756i;
            View viewFindViewWithTag3 = view4 != null ? view4.findViewWithTag("com.tencent.mm.plugin.profile.ui.DialogContactInfoUI#DragBarArrow") : null;
            if (viewFindViewWithTag == null || viewFindViewWithTag2 == null || viewFindViewWithTag3 == null) {
                return;
            }
            this.f88636i = new k(viewFindViewWithTag, viewFindViewWithTag2, viewFindViewWithTag3);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        Window window;
        super.onPause();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(0);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        View view = this.f88633f;
        if (view != null) {
            view.postDelayed(this.f88641q, 200L);
        } else {
            o.o("contentView");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view2.setBackgroundResource(com.tencent.mm.R.color.a9e);
        }
        int iK = a.k(a3.f181960a);
        View view3 = this.f88633f;
        if (view3 == null) {
            o.o("contentView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        int i16 = this.f88640p;
        if (i16 <= 0) {
            i16 = (int) (iK * 0.75d);
        }
        layoutParams.height = i16;
        View view4 = this.f88633f;
        if (view4 == null) {
            o.o("contentView");
            throw null;
        }
        view4.setLayoutParams(layoutParams);
        View view5 = this.f88633f;
        if (view5 == null) {
            o.o("contentView");
            throw null;
        }
        view5.setBackgroundResource(com.tencent.mm.R.color.BW_100);
        i2 i2VarBeginTransaction = getChildFragmentManager().beginTransaction();
        o.f(i2VarBeginTransaction, "beginTransaction(...)");
        VASCommonFragment vASCommonFragmentB = o0.b("com.tencent.mm.plugin.profile.ui.DialogContactInfoUI", this.f88632e, false, 4, null);
        this.f88634g = vASCommonFragmentB;
        vASCommonFragmentB.V(new f(this));
        VASCommonFragment vASCommonFragment = this.f88634g;
        if (vASCommonFragment == null) {
            o.o("profileFragment");
            throw null;
        }
        vASCommonFragment.getLifecycle().a(this);
        VASCommonFragment vASCommonFragment2 = this.f88634g;
        if (vASCommonFragment2 == null) {
            o.o("profileFragment");
            throw null;
        }
        i2VarBeginTransaction.k(com.tencent.mm.R.id.akg, vASCommonFragment2, null);
        i2VarBeginTransaction.e();
        Dialog dialog2 = getDialog();
        o.d(dialog2);
        Window window = dialog2.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            kk1.m mVar = new kk1.m(this.f88631d, viewGroup, new g(this), new h(this));
            mVar.setOnDragToClose(new i(this));
            mVar.setBackgroundResource(com.tencent.mm.R.color.a9e);
            ViewGroup viewGroup2 = mVar.f290843d;
            View childAt = viewGroup2.getChildAt(0);
            mVar.f290846g = childAt;
            viewGroup2.removeView(childAt);
            mVar.addView(mVar.f290846g);
            viewGroup2.addView(mVar);
            e.f437041a.g(mVar.f290846g, a.b(a3.f181960a, 12), true, false);
            int iK2 = a.k(a3.f181960a);
            mVar.f290849m = iK2;
            mVar.f290848i = iK2 * 0.3f;
        }
    }
}
