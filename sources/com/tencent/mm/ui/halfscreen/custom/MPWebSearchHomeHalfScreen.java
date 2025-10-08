package com.tencent.mm.ui.halfscreen.custom;

import ah0.v;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SetMPHalfScreenHeightEvent;
import com.tencent.mm.autogen.events.SetMPHalfScreenNotAnimEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import di5.a;
import di5.l;
import dl.bu;
import g4.p0;
import k15.c0;
import k15.c1;
import k15.d0;
import k15.e0;
import k15.h0;
import k15.i0;
import k15.j0;
import k15.j1;
import k15.k0;
import k15.l0;
import k15.m0;
import k15.n0;
import k15.o0;
import k15.r0;
import k15.s0;
import k15.v0;
import k15.w0;
import k15.x0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import w65.d;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/ui/halfscreen/custom/MPWebSearchHomeHalfScreen;", "Lcom/tencent/mm/ui/halfscreen/MMHalfScreenDialogFragment;", "Landroid/content/Context;", "activityContext", "Ll15/a;", "halfScreenParam", "<init>", "(Landroid/content/Context;Ll15/a;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MPWebSearchHomeHalfScreen extends MMHalfScreenDialogFragment {
    public static final /* synthetic */ int L = 0;
    public final g A;
    public final g B;
    public final g C;
    public WSHalfScreenDraggableLayout D;
    public float E;
    public final g F;
    public final double G;
    public final IListener H;
    public final MPWebSearchHomeHalfScreen$setHeightEventListener$1 I;

    /* renamed from: J, reason: collision with root package name */
    public final DialogInterface.OnShowListener f195678J;
    public final a K;

    /* renamed from: v, reason: collision with root package name */
    public final g f195679v;

    /* renamed from: w, reason: collision with root package name */
    public final g f195680w;

    /* renamed from: x, reason: collision with root package name */
    public final g f195681x;

    /* renamed from: y, reason: collision with root package name */
    public final g f195682y;

    /* renamed from: z, reason: collision with root package name */
    public final g f195683z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen$setHeightEventListener$1] */
    public MPWebSearchHomeHalfScreen(Context activityContext, l15.a halfScreenParam) {
        super(activityContext, halfScreenParam);
        o.g(activityContext, "activityContext");
        o.g(halfScreenParam, "halfScreenParam");
        this.f195679v = h.a(new e0(this));
        this.f195680w = h.a(new j0(this));
        this.f195681x = h.a(new x0(this));
        this.f195682y = h.a(new k0(this));
        this.f195683z = h.a(new w0(this));
        this.A = h.a(new i0(this));
        this.B = h.a(new l0(this));
        this.C = h.a(new m0(this));
        this.F = h.a(new s0(activityContext));
        this.G = getIntent().getDoubleExtra("INTENT_KEY_HALFSCREEN_HEIGHT_RATIO", 0.75d);
        this.H = new IListener<SetMPHalfScreenNotAnimEvent>() { // from class: com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen$eventListener$1
            {
                super(this.f195684d);
                this.__eventId = 1560711498;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                Window window;
                SetMPHalfScreenNotAnimEvent event = (SetMPHalfScreenNotAnimEvent) iEvent;
                o.g(event, "event");
                Dialog dialog = this.f195684d.getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(0);
                }
                return false;
            }
        };
        this.I = new IListener<SetMPHalfScreenHeightEvent>() { // from class: com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen$setHeightEventListener$1
            {
                super(this.f195685d);
                this.__eventId = 1033669471;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SetMPHalfScreenHeightEvent event = (SetMPHalfScreenHeightEvent) iEvent;
                o.g(event, "event");
                bu buVar = event.f52109g;
                int i16 = buVar.f212441a;
                MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen = this.f195685d;
                if (i16 != ((Number) ((n) mPWebSearchHomeHalfScreen.B).getValue()).intValue()) {
                    return false;
                }
                WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = mPWebSearchHomeHalfScreen.D;
                if (wSHalfScreenDraggableLayout != null) {
                    float f16 = buVar.f212444d;
                    float f17 = buVar.f212442b;
                    float f18 = buVar.f212443c;
                    wSHalfScreenDraggableLayout.f195694n = buVar.f212445e;
                    v.V(new j1(f16, wSHalfScreenDraggableLayout, f17, f18));
                    event.f52110h.f212517a = true;
                }
                return true;
            }
        };
        this.f195678J = new v0(this);
        this.K = new h0(this);
    }

    public static final d d0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        return (d) ((n) mPWebSearchHomeHalfScreen.A).getValue();
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public int T() {
        Context context = getContext();
        if (context == null) {
            context = a3.f181960a;
        }
        return (int) ((Y() - nk.c(context)) * this.G);
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public float V() {
        return 0.0f;
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    /* renamed from: Z, reason: from getter */
    public DialogInterface.OnShowListener getF195678J() {
        return this.f195678J;
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public void b0(VASActivity vASActivity) {
        super.b0(vASActivity);
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.D;
        if (wSHalfScreenDraggableLayout != null) {
            wSHalfScreenDraggableLayout.setDragEnableBlock(n0.f285684d);
        }
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout2 = this.D;
        if (wSHalfScreenDraggableLayout2 == null) {
            return;
        }
        wSHalfScreenDraggableLayout2.setDragStatusBlock(new o0(this));
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public void c0(Window window) {
        o.g(window, "window");
        window.setWindowAnimations(R.style.f49675ff);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        super.dismiss();
        View view = (View) ((n) this.F).getValue();
        if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null) {
            return;
        }
        viewPropertyAnimatorAlpha.setInterpolator(lw4.h.f301234a.a());
        viewPropertyAnimatorAlpha.setDuration(300L);
        viewPropertyAnimatorAlpha.start();
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public int getLayoutId() {
        return R.layout.e7j;
    }

    @Override // androidx.fragment.app.DialogFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.H.alive();
        alive();
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.getDecorView().setSystemUiVisibility(1280);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        return dialogOnCreateDialog;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.H.dead();
        dead();
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        o.g(dialog, "dialog");
        super.onDismiss(dialog);
        ((h0) this.K).invoke();
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        l lVar = (l) ((n) this.f195681x).getValue();
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        l lVar = (l) ((n) this.f195681x).getValue();
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout;
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        p0.a(view, new k15.p0(this));
        if (!((Boolean) ((n) this.f195680w).getValue()).booleanValue() || (wSHalfScreenDraggableLayout = (WSHalfScreenDraggableLayout) W().findViewById(R.id.f41681t84)) == null) {
            wSHalfScreenDraggableLayout = null;
        } else {
            wSHalfScreenDraggableLayout.f195689f = S();
            T();
            wSHalfScreenDraggableLayout.f195693m = Y() - nk.c(this.f195647d);
            wSHalfScreenDraggableLayout.f195694n = true;
            wSHalfScreenDraggableLayout.getViewTreeObserver().addOnGlobalLayoutListener(new c1(wSHalfScreenDraggableLayout));
            wSHalfScreenDraggableLayout.setDragTranslationListener(new c0(this));
            wSHalfScreenDraggableLayout.setDragFullScreenListener(new d0(this));
        }
        this.D = wSHalfScreenDraggableLayout;
        VASCommonFragment vASCommonFragmentB = X().b();
        if (vASCommonFragmentB != null) {
            vASCommonFragmentB.V(new r0(this));
        }
    }
}
