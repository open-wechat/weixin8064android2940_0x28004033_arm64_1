package com.tencent.mm.plugin.ting;

import android.R;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.i2;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.vas.VASCommonFragment;
import d94.c;
import d94.d;
import f74.c5;
import f74.d5;
import f74.e5;
import f74.g5;
import f74.h5;
import f74.i5;
import f74.j5;
import f74.k5;
import f74.l5;
import is4.a;
import j45.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m00.p0;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0004\u001a\u00020\u0003H\u0007\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/ting/TingPlayerHalfProfileDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroidx/lifecycle/x;", "Loh5/f0;", "onFragmentViewCreate", "Landroid/content/Context;", "activityContext", "Landroid/content/Intent;", "intent", "Lf74/l5;", "tingPlayerHalfProfileDialogType", "<init>", "(Landroid/content/Context;Landroid/content/Intent;Lf74/l5;)V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingPlayerHalfProfileDialogFragment extends DialogFragment implements x {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f164632p = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Context f164633d;

    /* renamed from: e, reason: collision with root package name */
    public final Intent f164634e;

    /* renamed from: f, reason: collision with root package name */
    public final l5 f164635f;

    /* renamed from: g, reason: collision with root package name */
    public View f164636g;

    /* renamed from: h, reason: collision with root package name */
    public VASCommonFragment f164637h;

    /* renamed from: i, reason: collision with root package name */
    public int f164638i;

    /* renamed from: m, reason: collision with root package name */
    public float f164639m;

    /* renamed from: n, reason: collision with root package name */
    public p0 f164640n;

    /* renamed from: o, reason: collision with root package name */
    public final Runnable f164641o;

    public TingPlayerHalfProfileDialogFragment(Context activityContext, Intent intent, l5 tingPlayerHalfProfileDialogType) {
        o.g(activityContext, "activityContext");
        o.g(intent, "intent");
        o.g(tingPlayerHalfProfileDialogType, "tingPlayerHalfProfileDialogType");
        this.f164633d = activityContext;
        this.f164634e = intent;
        this.f164635f = tingPlayerHalfProfileDialogType;
        this.f164641o = new k5(this);
    }

    @Override // androidx.fragment.app.DialogFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.Theme.Translucent);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(com.tencent.mm.R.layout.a4a, (ViewGroup) null);
        Dialog dialog = getDialog();
        o.d(dialog);
        dialog.requestWindowFeature(1);
        Dialog dialog2 = getDialog();
        o.d(dialog2);
        Window window = dialog2.getWindow();
        o.d(window);
        window.requestFeature(1);
        window.setWindowAnimations(com.tencent.mm.R.style.f49675ff);
        FragmentActivity activity = getActivity();
        Object systemService = activity != null ? activity.getSystemService("window") : null;
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        Point point = new Point();
        if (defaultDisplay != null) {
            defaultDisplay.getRealSize(point);
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = (int) (point.y * 0.0d);
        attributes.gravity = 80;
        window.setAttributes(attributes);
        View decorView = window.getDecorView();
        float fB = a.b(a3.f181960a, 12);
        if (decorView != null) {
            decorView.setOutlineProvider(new t55.a(true, false, fB));
        }
        if (decorView != null) {
            decorView.setClipToOutline(true);
        }
        window.setBackgroundDrawableResource(com.tencent.mm.R.color.a9e);
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.getDecorView().setBackgroundResource(com.tencent.mm.R.color.a9e);
        o.d(viewInflate);
        this.f164636g = viewInflate;
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setOnShowListener(new c5(this));
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        View view = this.f164636g;
        if (view != null) {
            view.removeCallbacks(this.f164641o);
        } else {
            o.o("contentView");
            throw null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        o.g(dialog, "dialog");
        super.onDismiss(dialog);
        float f16 = this.f164639m;
        if (f16 >= 1.0f) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new d5(this));
        valueAnimatorOfFloat.start();
    }

    @l0(m.ON_RESUME)
    public final void onFragmentViewCreate() {
        if (this.f164635f == l5.f226822e) {
            VASCommonFragment vASCommonFragment = this.f164637h;
            if (vASCommonFragment == null) {
                o.o("profileFragment");
                throw null;
            }
            View view = vASCommonFragment.f197756i;
            AppBarLayout appBarLayout = view != null ? (AppBarLayout) view.findViewWithTag("com.tencent.mm.plugin.profile.ui.DialogContactInfoUI#AppBarLayout") : null;
            if (appBarLayout != null) {
                appBarLayout.a(new e5(this));
            }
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
        View view = this.f164636g;
        if (view != null) {
            view.postDelayed(this.f164641o, 200L);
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
        View view3 = this.f164636g;
        if (view3 == null) {
            o.o("contentView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        layoutParams.height = -1;
        View view4 = this.f164636g;
        if (view4 == null) {
            o.o("contentView");
            throw null;
        }
        view4.setLayoutParams(layoutParams);
        View view5 = this.f164636g;
        if (view5 == null) {
            o.o("contentView");
            throw null;
        }
        view5.setBackgroundResource(com.tencent.mm.R.color.BW_100);
        i2 i2VarBeginTransaction = getChildFragmentManager().beginTransaction();
        o.f(i2VarBeginTransaction, "beginTransaction(...)");
        VASCommonFragment vASCommonFragmentB = o0.b(this.f164635f == l5.f226821d ? "com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI" : "com.tencent.mm.plugin.profile.ui.DialogContactInfoUI", this.f164634e, false, 4, null);
        this.f164637h = vASCommonFragmentB;
        vASCommonFragmentB.V(new g5(this));
        VASCommonFragment vASCommonFragment = this.f164637h;
        if (vASCommonFragment == null) {
            o.o("profileFragment");
            throw null;
        }
        vASCommonFragment.getLifecycle().a(this);
        VASCommonFragment vASCommonFragment2 = this.f164637h;
        if (vASCommonFragment2 == null) {
            o.o("profileFragment");
            throw null;
        }
        i2VarBeginTransaction.k(com.tencent.mm.R.id.l8l, vASCommonFragment2, null);
        i2VarBeginTransaction.e();
        Dialog dialog2 = getDialog();
        o.d(dialog2);
        Window window = dialog2.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            d dVar = new d(this.f164633d, viewGroup, new h5(this), new i5(this));
            dVar.setOnDragToClose(new j5(this));
            dVar.setBackgroundResource(com.tencent.mm.R.color.a9e);
            ViewGroup viewGroup2 = dVar.f209263d;
            View childAt = viewGroup2.getChildAt(0);
            dVar.f209266g = childAt;
            viewGroup2.removeView(childAt);
            dVar.addView(dVar.f209266g);
            viewGroup2.addView(dVar);
            View view6 = dVar.f209266g;
            float fB = a.b(a3.f181960a, 12);
            if (fB > 0.0f) {
                if (view6 != null) {
                    view6.setOutlineProvider(new c(true, false, fB));
                }
                if (view6 != null) {
                    view6.setClipToOutline(true);
                }
            }
            int iK = a.k(a3.f181960a);
            dVar.f209269m = iK;
            dVar.f209268i = iK * 0.3f;
        }
    }
}
