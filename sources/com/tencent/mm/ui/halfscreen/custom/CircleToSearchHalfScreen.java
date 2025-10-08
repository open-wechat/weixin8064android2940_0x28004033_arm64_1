package com.tencent.mm.ui.halfscreen.custom;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SetMPHalfScreenHeightEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import com.tencent.mm.ui.vas.VASActivity;
import di5.a;
import di5.l;
import di5.p;
import dl.bu;
import j15.i;
import k15.a0;
import k15.b0;
import k15.k;
import k15.m;
import k15.n;
import k15.q;
import k15.r;
import k15.s;
import k15.t;
import k15.u;
import k15.v;
import k15.x;
import k15.y;
import k15.z;
import kotlin.Metadata;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import w65.d;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/ui/halfscreen/custom/CircleToSearchHalfScreen;", "Lcom/tencent/mm/ui/halfscreen/MMHalfScreenDialogFragment;", "Landroid/content/Context;", "activityContext", "Ll15/a;", "halfScreenParam", "<init>", "(Landroid/content/Context;Ll15/a;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CircleToSearchHalfScreen extends MMHalfScreenDialogFragment {
    public static final /* synthetic */ int I = 0;
    public final g A;
    public final g B;
    public final g C;
    public VASActivity D;
    public CircleToSearchDraggableLayout E;
    public float F;
    public final CircleToSearchHalfScreen$setHeightEventListener$1 G;
    public final a H;

    /* renamed from: v, reason: collision with root package name */
    public final g f195672v;

    /* renamed from: w, reason: collision with root package name */
    public final g f195673w;

    /* renamed from: x, reason: collision with root package name */
    public final g f195674x;

    /* renamed from: y, reason: collision with root package name */
    public final g f195675y;

    /* renamed from: z, reason: collision with root package name */
    public final g f195676z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen$setHeightEventListener$1] */
    public CircleToSearchHalfScreen(Context activityContext, l15.a halfScreenParam) {
        super(activityContext, halfScreenParam);
        o.g(activityContext, "activityContext");
        o.g(halfScreenParam, "halfScreenParam");
        hashCode();
        this.f195672v = h.a(new n(this));
        this.f195673w = h.a(new s(this));
        this.f195674x = h.a(new b0(this));
        this.f195675y = h.a(new t(this));
        this.f195676z = h.a(new a0(this));
        this.A = h.a(new r(this));
        this.B = h.a(new v(this));
        this.C = h.a(new u(this));
        this.G = new IListener<SetMPHalfScreenHeightEvent>() { // from class: com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen$setHeightEventListener$1
            {
                super(this.f195677d);
                this.__eventId = 1033669471;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SetMPHalfScreenHeightEvent event = (SetMPHalfScreenHeightEvent) iEvent;
                o.g(event, "event");
                bu buVar = event.f52109g;
                int i16 = buVar.f212441a;
                CircleToSearchHalfScreen circleToSearchHalfScreen = this.f195677d;
                if (i16 != ((Number) ((oh5.n) circleToSearchHalfScreen.C).getValue()).intValue()) {
                    return false;
                }
                CircleToSearchDraggableLayout circleToSearchDraggableLayout = circleToSearchHalfScreen.E;
                if (circleToSearchDraggableLayout != null) {
                    circleToSearchDraggableLayout.b(buVar.f212442b, buVar.f212443c, new z(buVar, circleToSearchHalfScreen));
                }
                event.f52110h.f212517a = true;
                return true;
            }
        };
        this.H = new q(this);
    }

    public static final d d0(CircleToSearchHalfScreen circleToSearchHalfScreen) {
        return (d) ((oh5.n) circleToSearchHalfScreen.A).getValue();
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public i O(Context context) {
        o.g(context, "context");
        return new k(context, 0, 2, null);
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public boolean P() {
        return ((Boolean) ((oh5.n) this.B).getValue()).booleanValue();
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public int T() {
        return ((Number) ((oh5.n) this.f195672v).getValue()).intValue();
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public float V() {
        return 0.0f;
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public void b0(VASActivity vASActivity) {
        super.b0(vASActivity);
        this.D = vASActivity;
        c0 c0Var = new c0();
        c0Var.f292771d = true;
        if (vASActivity != null) {
            vASActivity.setVasFinishInterceptor(new x(c0Var, this, vASActivity));
        }
        CircleToSearchDraggableLayout circleToSearchDraggableLayout = this.E;
        if (circleToSearchDraggableLayout != null) {
            circleToSearchDraggableLayout.setDragFinishInterceptor(new y(this));
        }
        CircleToSearchDraggableLayout circleToSearchDraggableLayout2 = this.E;
        if (circleToSearchDraggableLayout2 == null) {
            return;
        }
        circleToSearchDraggableLayout2.setDragStatusBlock((p) ((oh5.n) this.f195676z).getValue());
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public void c0(Window window) {
        o.g(window, "window");
        window.setWindowAnimations(0);
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public int getLayoutId() {
        return R.layout.dyq;
    }

    @Override // androidx.fragment.app.DialogFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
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
            window.setNavigationBarColor(0);
        }
        return dialogOnCreateDialog;
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflaterOri, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflaterOri, "inflaterOri");
        View viewOnCreateView = super.onCreateView(inflaterOri, viewGroup, bundle);
        viewOnCreateView.setOnClickListener(null);
        viewOnCreateView.setClickable(false);
        return viewOnCreateView;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dead();
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        o.g(dialog, "dialog");
        super.onDismiss(dialog);
        ((q) this.H).invoke();
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        l lVar = (l) ((oh5.n) this.f195674x).getValue();
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        l lVar = (l) ((oh5.n) this.f195674x).getValue();
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        CircleToSearchDraggableLayout circleToSearchDraggableLayout;
        ViewGroup.LayoutParams layoutParams;
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        if (!((Boolean) ((oh5.n) this.f195673w).getValue()).booleanValue() || (circleToSearchDraggableLayout = (CircleToSearchDraggableLayout) W().findViewById(R.id.f41681t84)) == null) {
            circleToSearchDraggableLayout = null;
        } else {
            circleToSearchDraggableLayout.f195664f = S();
            int iIntValue = ((Number) ((oh5.n) this.f195672v).getValue()).intValue();
            circleToSearchDraggableLayout.f195668m = iIntValue - 10;
            View view2 = circleToSearchDraggableLayout.f195664f;
            if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.height = iIntValue;
                View view3 = circleToSearchDraggableLayout.f195664f;
                if (view3 != null) {
                    view3.setLayoutParams(layoutParams);
                }
            }
            circleToSearchDraggableLayout.setDragTranslationListener(new k15.l(this));
            circleToSearchDraggableLayout.setDragFullScreenListener(new m(this));
        }
        this.E = circleToSearchDraggableLayout;
    }
}
