package bf;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.ui.lk;

/* loaded from: classes8.dex */
public final class c2 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final AppBrandRuntime f14877d;

    /* renamed from: e */
    public final boolean f14878e;

    /* renamed from: f */
    public final c1 f14879f;

    /* renamed from: g */
    public Dialog f14880g;

    /* renamed from: h */
    public final Context f14881h;

    /* renamed from: i */
    public View f14882i;

    /* renamed from: m */
    public v1 f14883m;

    /* renamed from: n */
    public int f14884n;

    /* renamed from: o */
    public BottomSheetBehavior f14885o;

    /* renamed from: p */
    public boolean f14886p;

    /* renamed from: q */
    public int f14887q;

    /* renamed from: r */
    public final View f14888r;

    /* renamed from: s */
    public ViewTreeObserver f14889s;

    /* renamed from: t */
    public final boolean f14890t;

    /* renamed from: u */
    public final boolean f14891u;

    /* renamed from: v */
    public di5.a f14892v;

    /* renamed from: w */
    public di5.p f14893w;

    /* renamed from: x */
    public di5.l f14894x;

    /* renamed from: y */
    public final w1 f14895y;

    public c2(Context context, AppBrandRuntime appBrandRuntime, boolean z16, boolean z17, c1 deviceManager, int i16, kotlin.jvm.internal.i iVar) throws Resources.NotFoundException {
        Dialog iVar2;
        int i17;
        int iE;
        boolean z18 = (i16 & 4) != 0 ? true : z16;
        kotlin.jvm.internal.o.g(deviceManager, "deviceManager");
        this.f14877d = appBrandRuntime;
        this.f14878e = z17;
        this.f14879f = deviceManager;
        this.f14881h = context;
        this.f14890t = true;
        this.f14891u = z18;
        this.f14894x = b2.f14862d;
        w1 w1Var = new w1(this);
        this.f14895y = w1Var;
        if (context instanceof Activity) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            View decorView = ((Activity) context).getWindow().getDecorView();
            kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            this.f14888r = ((ViewGroup) decorView).findViewById(R.id.content);
        }
        if (z18) {
            kotlin.jvm.internal.o.d(context);
            iVar2 = new com.tencent.mm.ui.widget.dialog.c(context);
        } else {
            kotlin.jvm.internal.o.d(context);
            iVar2 = new o9.i(context, 0);
        }
        this.f14880g = iVar2;
        View viewInflate = View.inflate(context, com.tencent.mm.R.layout.bpl, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f14882i = viewInflate;
        qd1.j jVar = qd1.m.f335553l;
        View viewFindViewById = viewInflate.findViewById(com.tencent.mm.R.id.oqh);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        jVar.a(viewFindViewById, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : Boolean.TRUE, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        View view = this.f14882i;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(com.tencent.mm.R.id.ong);
        viewFindViewById2.setOnClickListener(new x1(this, context));
        jVar.a(viewFindViewById2, (4090 & 2) != 0 ? null : Button.class, (4090 & 4) != 0 ? null : Integer.valueOf(com.tencent.mm.R.string.aws), (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        View view2 = this.f14882i;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        RecyclerView recyclerView = (RecyclerView) view2.findViewById(com.tencent.mm.R.id.avc);
        recyclerView.setHasFixedSize(true);
        View view3 = this.f14882i;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById3 = view3.findViewById(com.tencent.mm.R.id.hkt);
        viewFindViewById3.setOnClickListener(new y1(this));
        jVar.a(viewFindViewById3, (4090 & 2) != 0 ? null : Button.class, (4090 & 4) != 0 ? null : Integer.valueOf(com.tencent.mm.R.string.s5), (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        View view4 = this.f14882i;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        ImageView imageView = (ImageView) view4.findViewById(com.tencent.mm.R.id.hks);
        ue.z zVar = ue.y.f372556b;
        if (zVar != null ? zVar.isDarkMode() : false) {
            kotlin.jvm.internal.o.d(context);
            Object obj = u3.j.f369215a;
            imageView.setImageDrawable(u3.e.b(context, com.tencent.mm.R.drawable.buc));
        } else {
            kotlin.jvm.internal.o.d(context);
            Object obj2 = u3.j.f369215a;
            imageView.setImageDrawable(u3.e.b(context, com.tencent.mm.R.drawable.bu9));
        }
        this.f14886p = d();
        int iE2 = lk.e(context, com.tencent.mm.R.dimen.pj);
        if (this.f14886p) {
            i17 = (int) (iE2 * 4.5d);
            iE = lk.e(context, com.tencent.mm.R.dimen.pc);
        } else {
            i17 = (int) (iE2 * 6.5d);
            iE = lk.e(context, com.tencent.mm.R.dimen.pc);
        }
        this.f14884n = i17 + iE;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setFocusable(false);
        v1 v1Var = new v1(this);
        this.f14883m = v1Var;
        recyclerView.setAdapter(v1Var);
        recyclerView.setOverScrollMode(1);
        Dialog dialog = this.f14880g;
        if (dialog == null) {
            kotlin.jvm.internal.o.o("mBottomSheetDialog");
            throw null;
        }
        View view5 = this.f14882i;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        dialog.setContentView(view5);
        if (!z18) {
            View view6 = this.f14882i;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            Object parent = view6.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
            BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) parent);
            this.f14885o = bottomSheetBehaviorY;
            kotlin.jvm.internal.o.d(bottomSheetBehaviorY);
            bottomSheetBehaviorY.A(this.f14884n);
        }
        Dialog dialog2 = this.f14880g;
        if (dialog2 == null) {
            kotlin.jvm.internal.o.o("mBottomSheetDialog");
            throw null;
        }
        dialog2.setOnCancelListener(new z1(this));
        Dialog dialog3 = this.f14880g;
        if (dialog3 == null) {
            kotlin.jvm.internal.o.o("mBottomSheetDialog");
            throw null;
        }
        dialog3.setOnDismissListener(new a2(this));
        Dialog dialog4 = this.f14880g;
        if (dialog4 == null) {
            kotlin.jvm.internal.o.o("mBottomSheetDialog");
            throw null;
        }
        dialog4.setCancelable(false);
        if (appBrandRuntime != null) {
            appBrandRuntime.j(4, -1, w1Var);
        }
        deviceManager.f14869e = new q1(this);
    }

    public static final boolean a(c2 c2Var) {
        return !c2Var.f14879f.f14868d.isEmpty();
    }

    public static final void b(c2 c2Var, t21.h hVar, int i16) {
        if (hVar != null) {
            c1 c1Var = c2Var.f14879f;
            c1Var.getClass();
            ((gi5.b) c1Var.f14866b).d(c1Var, c1.f14864m[0], hVar);
        }
        di5.p pVar = c2Var.f14893w;
        if (pVar != null) {
            pVar.invoke(hVar, Integer.valueOf(i16));
        }
    }

    public final int c() {
        Context context = this.f14881h;
        if (!(context instanceof Activity)) {
            return 0;
        }
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        return ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation();
    }

    public final boolean d() {
        Context context = this.f14881h;
        kotlin.jvm.internal.o.d(context);
        return context.getResources().getConfiguration().orientation == 2;
    }

    public final boolean e() {
        Dialog dialog = this.f14880g;
        if (dialog != null) {
            if (dialog == null) {
                kotlin.jvm.internal.o.o("mBottomSheetDialog");
                throw null;
            }
            if (dialog.isShowing()) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (this.f14880g != null) {
            BottomSheetBehavior bottomSheetBehavior = this.f14885o;
            if (bottomSheetBehavior != null) {
                kotlin.jvm.internal.o.d(bottomSheetBehavior);
                bottomSheetBehavior.f26074p = true;
            }
            Context context = this.f14881h;
            if (context != null && (context instanceof Activity)) {
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                if (!((Activity) context).isFinishing()) {
                    Dialog dialog = this.f14880g;
                    if (dialog == null) {
                        kotlin.jvm.internal.o.o("mBottomSheetDialog");
                        throw null;
                    }
                    dialog.dismiss();
                }
            }
        }
        AppBrandRuntime appBrandRuntime = this.f14877d;
        if (appBrandRuntime != null) {
            appBrandRuntime.Y0(this.f14895y);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (e()) {
            View view = this.f14888r;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                f();
            } else if (e()) {
                if (this.f14886p == d() && this.f14887q == c()) {
                    return;
                }
                f();
            }
        }
    }
}
