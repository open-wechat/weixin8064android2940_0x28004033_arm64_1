package u81;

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
public final class w implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final t81.u f371415d;

    /* renamed from: e, reason: collision with root package name */
    public final k1 f371416e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f371417f;

    /* renamed from: g, reason: collision with root package name */
    public Dialog f371418g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f371419h;

    /* renamed from: i, reason: collision with root package name */
    public View f371420i;

    /* renamed from: m, reason: collision with root package name */
    public p f371421m;

    /* renamed from: n, reason: collision with root package name */
    public int f371422n;

    /* renamed from: o, reason: collision with root package name */
    public BottomSheetBehavior f371423o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f371424p;

    /* renamed from: q, reason: collision with root package name */
    public int f371425q;

    /* renamed from: r, reason: collision with root package name */
    public final View f371426r;

    /* renamed from: s, reason: collision with root package name */
    public ViewTreeObserver f371427s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f371428t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f371429u;

    /* renamed from: v, reason: collision with root package name */
    public di5.p f371430v;

    /* renamed from: w, reason: collision with root package name */
    public di5.l f371431w;

    /* renamed from: x, reason: collision with root package name */
    public di5.a f371432x;

    /* renamed from: y, reason: collision with root package name */
    public final q f371433y;

    public w(Context context, boolean z16, t81.u videoCastHandler, k1 videoCastDeviceManager, boolean z17, int i16, kotlin.jvm.internal.i iVar) throws Resources.NotFoundException {
        int i17;
        int iE;
        boolean z18 = (i16 & 2) != 0 ? true : z16;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(videoCastHandler, "videoCastHandler");
        kotlin.jvm.internal.o.g(videoCastDeviceManager, "videoCastDeviceManager");
        this.f371415d = videoCastHandler;
        this.f371416e = videoCastDeviceManager;
        this.f371417f = z17;
        this.f371419h = context;
        this.f371428t = true;
        this.f371429u = z18;
        this.f371431w = v.f371413d;
        q qVar = new q(this);
        this.f371433y = qVar;
        if (context instanceof Activity) {
            View decorView = ((Activity) context).getWindow().getDecorView();
            kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            this.f371426r = ((ViewGroup) decorView).findViewById(R.id.content);
        }
        this.f371418g = z18 ? new com.tencent.mm.ui.widget.dialog.c(context) : new o9.i(context, 0);
        View viewInflate = View.inflate(context, com.tencent.mm.R.layout.bpl, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f371420i = viewInflate;
        qd1.j jVar = qd1.m.f335553l;
        View viewFindViewById = viewInflate.findViewById(com.tencent.mm.R.id.oqh);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        jVar.a(viewFindViewById, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : Boolean.TRUE, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        View view = this.f371420i;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(com.tencent.mm.R.id.ong);
        viewFindViewById2.setOnClickListener(new r(this));
        jVar.a(viewFindViewById2, (4090 & 2) != 0 ? null : Button.class, (4090 & 4) != 0 ? null : Integer.valueOf(com.tencent.mm.R.string.aws), (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        View view2 = this.f371420i;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        RecyclerView recyclerView = (RecyclerView) view2.findViewById(com.tencent.mm.R.id.avc);
        recyclerView.setHasFixedSize(true);
        View view3 = this.f371420i;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById3 = view3.findViewById(com.tencent.mm.R.id.hkt);
        viewFindViewById3.setOnClickListener(new s(this));
        jVar.a(viewFindViewById3, (4090 & 2) != 0 ? null : Button.class, (4090 & 4) != 0 ? null : Integer.valueOf(com.tencent.mm.R.string.f46308s5), (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        View view4 = this.f371420i;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        ImageView imageView = (ImageView) view4.findViewById(com.tencent.mm.R.id.hks);
        ue.z zVar = ue.y.f372556b;
        if (zVar != null ? zVar.isDarkMode() : false) {
            Object obj = u3.j.f369215a;
            imageView.setImageDrawable(u3.e.b(context, com.tencent.mm.R.drawable.buc));
        } else {
            Object obj2 = u3.j.f369215a;
            imageView.setImageDrawable(u3.e.b(context, com.tencent.mm.R.drawable.bu9));
        }
        this.f371424p = c();
        int iE2 = lk.e(context, com.tencent.mm.R.dimen.f36956pj);
        if (this.f371424p) {
            i17 = (int) (iE2 * 4.5d);
            iE = lk.e(context, com.tencent.mm.R.dimen.f36949pc);
        } else {
            i17 = (int) (iE2 * 6.5d);
            iE = lk.e(context, com.tencent.mm.R.dimen.f36949pc);
        }
        this.f371422n = i17 + iE;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setFocusable(false);
        p pVar = new p(this);
        this.f371421m = pVar;
        recyclerView.setAdapter(pVar);
        recyclerView.setOverScrollMode(1);
        Dialog dialog = this.f371418g;
        if (dialog == null) {
            kotlin.jvm.internal.o.o("mBottomSheetDialog");
            throw null;
        }
        View view5 = this.f371420i;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        dialog.setContentView(view5);
        if (!z18) {
            View view6 = this.f371420i;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            Object parent = view6.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
            BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) parent);
            this.f371423o = bottomSheetBehaviorY;
            kotlin.jvm.internal.o.d(bottomSheetBehaviorY);
            bottomSheetBehaviorY.A(this.f371422n);
        }
        Dialog dialog2 = this.f371418g;
        if (dialog2 == null) {
            kotlin.jvm.internal.o.o("mBottomSheetDialog");
            throw null;
        }
        dialog2.setOnCancelListener(new t(this));
        Dialog dialog3 = this.f371418g;
        if (dialog3 == null) {
            kotlin.jvm.internal.o.o("mBottomSheetDialog");
            throw null;
        }
        dialog3.setOnDismissListener(new u(this));
        Dialog dialog4 = this.f371418g;
        if (dialog4 == null) {
            kotlin.jvm.internal.o.o("mBottomSheetDialog");
            throw null;
        }
        dialog4.setCancelable(false);
        AppBrandRuntime appBrandRuntimeA = videoCastHandler.a();
        if (appBrandRuntimeA != null) {
            appBrandRuntimeA.j(4, -1, qVar);
        }
    }

    public static final boolean a(w wVar) {
        return !wVar.f371416e.f371373e.isEmpty();
    }

    public final int b() {
        Context context = this.f371419h;
        if (!(context instanceof Activity)) {
            return 0;
        }
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        return ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation();
    }

    public final boolean c() {
        Context context = this.f371419h;
        kotlin.jvm.internal.o.d(context);
        return context.getResources().getConfiguration().orientation == 2;
    }

    public final boolean d() {
        Dialog dialog = this.f371418g;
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

    public final void e() {
        if (this.f371418g != null) {
            BottomSheetBehavior bottomSheetBehavior = this.f371423o;
            if (bottomSheetBehavior != null) {
                kotlin.jvm.internal.o.d(bottomSheetBehavior);
                bottomSheetBehavior.f26074p = true;
            }
            Context context = this.f371419h;
            if (context != null) {
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                if (!((Activity) context).isFinishing()) {
                    Dialog dialog = this.f371418g;
                    if (dialog == null) {
                        kotlin.jvm.internal.o.o("mBottomSheetDialog");
                        throw null;
                    }
                    dialog.dismiss();
                }
            }
        }
        AppBrandRuntime appBrandRuntimeA = this.f371415d.a();
        if (appBrandRuntimeA != null) {
            appBrandRuntimeA.Y0(this.f371433y);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (d()) {
            View view = this.f371426r;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                e();
            } else if (d()) {
                if (this.f371424p == c() && this.f371425q == b()) {
                    return;
                }
                e();
            }
        }
    }
}
