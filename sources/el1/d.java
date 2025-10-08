package el1;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import yt.i3;

/* loaded from: classes6.dex */
public final class d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f221969d;

    /* renamed from: e, reason: collision with root package name */
    public Dialog f221970e;

    /* renamed from: f, reason: collision with root package name */
    public View f221971f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f221972g;

    /* renamed from: h, reason: collision with root package name */
    public int f221973h;

    /* renamed from: i, reason: collision with root package name */
    public final View f221974i;

    /* renamed from: m, reason: collision with root package name */
    public ViewTreeObserver f221975m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f221976n;

    /* renamed from: o, reason: collision with root package name */
    public BottomSheetBehavior f221977o;

    /* renamed from: p, reason: collision with root package name */
    public i3 f221978p;

    /* renamed from: q, reason: collision with root package name */
    public final int f221979q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f221980r;

    /* renamed from: s, reason: collision with root package name */
    public ViewGroup f221981s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f221982t;

    /* renamed from: u, reason: collision with root package name */
    public View f221983u;

    public d(Context context, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? 0 : i16;
        this.f221969d = context;
        if (context instanceof Activity) {
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            View decorView = ((Activity) context).getWindow().getDecorView();
            o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            this.f221974i = ((ViewGroup) decorView).findViewById(R.id.content);
        }
        this.f221979q = i16;
        if (context == null) {
            m2.s("BizBottomSheet", "initView context is null", null);
            return;
        }
        this.f221970e = new o9.i(context, com.tencent.mm.R.style.do_res_0x7f1100fe);
        View viewInflate = View.inflate(context, com.tencent.mm.R.layout.dyl, null);
        o.f(viewInflate, "inflate(...)");
        this.f221971f = viewInflate;
        this.f221981s = (ViewGroup) a().findViewById(com.tencent.mm.R.id.av5);
        this.f221982t = (ViewGroup) a().findViewById(com.tencent.mm.R.id.gxy);
        this.f221983u = a().findViewById(com.tencent.mm.R.id.f41689gy1);
        this.f221972g = c();
        Dialog dialog = this.f221970e;
        o.d(dialog);
        dialog.requestWindowFeature(1);
        Dialog dialog2 = this.f221970e;
        o.d(dialog2);
        dialog2.setContentView(a());
        Object parent = a().getParent();
        o.e(parent, "null cannot be cast to non-null type android.view.View");
        this.f221977o = BottomSheetBehavior.y((View) parent);
        e();
        Dialog dialog3 = this.f221970e;
        o.d(dialog3);
        dialog3.setOnDismissListener(new b(this));
    }

    public final View a() {
        View view = this.f221971f;
        if (view != null) {
            return view;
        }
        o.o("rootView");
        throw null;
    }

    public final int b() {
        Context context = this.f221969d;
        if (!(context instanceof Activity)) {
            return 0;
        }
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        return ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation();
    }

    public final boolean c() {
        Context context = this.f221969d;
        o.d(context);
        return context.getResources().getConfiguration().orientation == 2;
    }

    public final boolean d() {
        Dialog dialog = this.f221970e;
        if (dialog == null) {
            return false;
        }
        o.d(dialog);
        return dialog.isShowing();
    }

    public final void e() {
        BottomSheetBehavior bottomSheetBehavior = this.f221977o;
        if (bottomSheetBehavior != null) {
            int i16 = this.f221979q;
            if (i16 > 0) {
                o.d(bottomSheetBehavior);
                bottomSheetBehavior.B(4);
                BottomSheetBehavior bottomSheetBehavior2 = this.f221977o;
                o.d(bottomSheetBehavior2);
                bottomSheetBehavior2.A(i16);
                return;
            }
            o.d(bottomSheetBehavior);
            bottomSheetBehavior.B(3);
            BottomSheetBehavior bottomSheetBehavior3 = this.f221977o;
            o.d(bottomSheetBehavior3);
            bottomSheetBehavior3.f26075q = true;
            BottomSheetBehavior bottomSheetBehavior4 = this.f221977o;
            o.d(bottomSheetBehavior4);
            bottomSheetBehavior4.f26074p = true;
        }
    }

    public final void f() {
        Dialog dialog = this.f221970e;
        if (dialog != null) {
            Context context = this.f221969d;
            if (!(context instanceof Activity)) {
                o.d(dialog);
                dialog.dismiss();
            } else if (context != null) {
                o.e(context, "null cannot be cast to non-null type android.app.Activity");
                if (!((Activity) context).isFinishing()) {
                    o.e(context, "null cannot be cast to non-null type android.app.Activity");
                    if (!((Activity) context).isDestroyed()) {
                        Dialog dialog2 = this.f221970e;
                        o.d(dialog2);
                        dialog2.dismiss();
                    }
                }
            }
            BottomSheetBehavior bottomSheetBehavior = this.f221977o;
            if (bottomSheetBehavior != null) {
                o.d(bottomSheetBehavior);
                bottomSheetBehavior.f26074p = true;
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (d()) {
            View view = this.f221974i;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                f();
            } else if (d()) {
                if (this.f221972g == c() && this.f221973h == b()) {
                    return;
                }
                f();
            }
        }
    }
}
