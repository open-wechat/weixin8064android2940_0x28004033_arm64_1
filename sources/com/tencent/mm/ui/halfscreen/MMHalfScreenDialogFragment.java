package com.tencent.mm.ui.halfscreen;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.x;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHalfScreenDialogFragment;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import eo.e0;
import j15.a0;
import j15.i;
import j15.j;
import j15.k;
import j15.l;
import j15.m;
import j15.q;
import j15.r;
import j15.s;
import j15.t;
import j15.u;
import j15.w;
import j15.y;
import j15.z;
import j45.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l15.a;
import oh5.g;
import oh5.h;
import oh5.n;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/ui/halfscreen/MMHalfScreenDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroidx/lifecycle/x;", "Landroid/content/Context;", "activityContext", "Ll15/a;", "halfScreenParam", "<init>", "(Landroid/content/Context;Ll15/a;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class MMHalfScreenDialogFragment extends DialogFragment implements x {

    /* renamed from: u */
    public static final /* synthetic */ int f195646u = 0;

    /* renamed from: d */
    public final Context f195647d;

    /* renamed from: e */
    public final a f195648e;

    /* renamed from: f */
    public final String f195649f;

    /* renamed from: g */
    public final g f195650g;

    /* renamed from: h */
    public final g f195651h;

    /* renamed from: i */
    public final g f195652i;

    /* renamed from: m */
    public final g f195653m;

    /* renamed from: n */
    public View f195654n;

    /* renamed from: o */
    public View f195655o;

    /* renamed from: p */
    public HalfScreenPullDownCloseLayout f195656p;

    /* renamed from: q */
    public View f195657q;

    /* renamed from: r */
    public final DialogInterface.OnShowListener f195658r;

    /* renamed from: s */
    public final g f195659s;

    /* renamed from: t */
    public boolean f195660t;

    public MMHalfScreenDialogFragment(Context activityContext, a halfScreenParam) {
        o.g(activityContext, "activityContext");
        o.g(halfScreenParam, "halfScreenParam");
        this.f195647d = activityContext;
        this.f195648e = halfScreenParam;
        this.f195649f = "MMHalfScreen.DialogFragment" + hashCode();
        setArguments(new Bundle());
        View view = getView();
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/halfscreen/MMHalfScreenDialogFragment", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/ui/halfscreen/param/HalfScreenStartParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/halfscreen/MMHalfScreenDialogFragment", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/ui/halfscreen/param/HalfScreenStartParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f195650g = h.a(new k(this));
        this.f195651h = h.a(z.f276105d);
        this.f195652i = h.a(y.f276104d);
        this.f195653m = h.a(new j(this));
        this.f195658r = a0.f276076d;
        this.f195659s = h.a(new j15.x(this));
    }

    public i O(Context context) {
        o.g(context, "context");
        m2.j(this.f195649f, "onCreateView() called with: isHonor:%s isHUAWEI:%s SDK_INT:%s", Boolean.valueOf(e0.b()), Boolean.valueOf(e0.c()), Integer.valueOf(Build.VERSION.SDK_INT));
        return new i(context, R.style.jb);
    }

    public boolean P() {
        return this instanceof FinderHalfScreenDialogFragment;
    }

    public final View S() {
        View view = this.f195655o;
        if (view != null) {
            return view;
        }
        o.o("activityContainer");
        throw null;
    }

    public int T() {
        return ((Number) ((n) this.f195653m).getValue()).intValue();
    }

    public int U() {
        return -1;
    }

    public float V() {
        return 0.5f;
    }

    public final View W() {
        View view = this.f195654n;
        if (view != null) {
            return view;
        }
        o.o("rootView");
        throw null;
    }

    public final r45.a X() {
        return (r45.a) ((n) this.f195659s).getValue();
    }

    public final int Y() {
        return ((Number) ((n) this.f195652i).getValue()).intValue();
    }

    /* renamed from: Z, reason: from getter */
    public DialogInterface.OnShowListener getF195658r() {
        return this.f195658r;
    }

    public void b0(VASActivity vASActivity) {
        HalfScreenPullDownCloseLayout halfScreenPullDownCloseLayout = this.f195656p;
        if (halfScreenPullDownCloseLayout != null) {
            halfScreenPullDownCloseLayout.setDragEnableBlock(new t(this));
        }
        if (this.f195648e.u() || vASActivity == null) {
            return;
        }
        vASActivity.setVasFinishInterceptor(new u(vASActivity, this));
    }

    public void c0(Window window) {
        o.g(window, "window");
        window.setWindowAnimations(R.style.ff);
    }

    public final Intent getIntent() {
        return (Intent) ((n) this.f195650g).getValue();
    }

    public int getLayoutId() {
        return R.layout.bj9;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        View decorView;
        Objects.toString(bundle);
        i iVarO = O(this.f195647d);
        iVarO.f276087d = new l(this);
        Window window2 = iVarO.getWindow();
        if (window2 != null) {
            c0(window2);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window2.setAttributes(attributes);
        }
        if (P() && (window = iVarO.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.setSystemUiVisibility(6);
        }
        return iVarO;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflaterOri, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        o.g(inflaterOri, "inflaterOri");
        inflaterOri.toString();
        Objects.toString(viewGroup);
        Objects.toString(bundle);
        HalfScreenPullDownCloseLayout halfScreenPullDownCloseLayout = null;
        View viewInflate = LayoutInflater.from(this.f195647d).inflate(getLayoutId(), (ViewGroup) null);
        o.d(viewInflate);
        this.f195654n = viewInflate;
        W().setOnClickListener(new m(this));
        View viewFindViewById = W().findViewById(R.id.gwe);
        o.f(viewFindViewById, "findViewById(...)");
        this.f195655o = viewFindViewById;
        View viewFindViewById2 = W().findViewById(R.id.ow1);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f195657q = viewFindViewById2;
        if (this.f195648e.m()) {
            halfScreenPullDownCloseLayout = (HalfScreenPullDownCloseLayout) W().findViewById(R.id.gwq);
        } else {
            View viewFindViewById3 = W().findViewById(R.id.gwq);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setOnTouchListener(j15.n.f276092d);
            }
        }
        this.f195656p = halfScreenPullDownCloseLayout;
        if (halfScreenPullDownCloseLayout != null) {
            halfScreenPullDownCloseLayout.f195637e = S();
        }
        View viewS = S();
        viewS.setOutlineProvider(new t55.a(true, false, is4.a.b(a3.f181960a, 12)));
        viewS.setClipToOutline(true);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(q.f276095d);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setDimAmount(V());
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        o.g(dialog, "dialog");
        m2.j(this.f195649f, "onDismiss", null);
        super.onDismiss(dialog);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        s sVar = s.f276097d;
        r rVar = new r(valueAnimatorOfFloat, sVar);
        valueAnimatorOfFloat.addUpdateListener(sVar);
        valueAnimatorOfFloat.addListener(rVar);
        valueAnimatorOfFloat.start();
        di5.a aVar = this.f195648e.f295157f;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        m2.j(this.f195649f, "onStart called", null);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(getF195658r());
        }
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        int iT = T();
        ViewGroup.LayoutParams layoutParams = S().getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iT;
            S().setLayoutParams(layoutParams);
        }
        int iU = U();
        ViewGroup.LayoutParams layoutParams2 = S().getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = iU;
            S().setLayoutParams(layoutParams2);
        }
        a aVar = this.f195648e;
        VASCommonFragment vASCommonFragmentB = o0.b(aVar.k(), getIntent(), false, 4, null);
        vASCommonFragmentB.V(new w(this));
        X().c(vASCommonFragmentB, aVar.s());
    }
}
