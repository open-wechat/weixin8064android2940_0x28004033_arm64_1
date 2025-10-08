package com.tencent.mm.plugin.webview.luggage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes6.dex */
public final class z3 extends s83.i {

    /* renamed from: q, reason: collision with root package name */
    public final e0 f172690q;

    /* renamed from: r, reason: collision with root package name */
    public final Intent f172691r;

    /* renamed from: s, reason: collision with root package name */
    public Activity f172692s;

    /* JADX WARN: Illegal instructions before constructor call */
    public z3(e0 page) {
        kotlin.jvm.internal.o.g(page, "page");
        Context context = page.f443406d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        super((Activity) context);
        this.f172690q = page;
        Intent intent = new Intent();
        this.f172691r = intent;
        intent.putExtras(page.f443453n);
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        this.f172692s = (Activity) context;
    }

    @Override // s83.i, s83.c
    public ViewGroup a() {
        Window window;
        if (!u()) {
            ViewParent parent = this.f172690q.f443450h.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) parent;
        }
        Activity activity = this.f172692s;
        View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) decorView;
    }

    @Override // s83.i, s83.c
    public int b() {
        return u() ? -1 : 0;
    }

    @Override // s83.i, s83.c
    public void f(s83.b bVar) {
        if (u()) {
            super.f(bVar);
        } else if (bVar != null) {
            bVar.onComplete(true);
        }
    }

    @Override // s83.i, s83.c
    public boolean g() {
        return getContentView() != null;
    }

    @Override // s83.i, s83.c
    public Activity getActivity() {
        return this.f172692s;
    }

    @Override // s83.i, s83.c
    public View getContentView() {
        if (u()) {
            Activity activity = this.f172692s;
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            return ((MMActivity) activity).getSwipeBackLayout();
        }
        View view = this.f172690q.f443450h;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type me.imid.swipebacklayout.lib.SwipeBackLayout");
        return (SwipeBackLayout) view;
    }

    @Override // s83.i, s83.c
    public Intent getIntent() {
        return this.f172691r;
    }

    @Override // s83.i, s83.c
    public View getMaskView() {
        if (u()) {
            Activity activity = this.f172692s;
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            return ((MMActivity) activity).getSwipeBackLayout().getTargetContentView();
        }
        View view = this.f172690q.f443450h;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type me.imid.swipebacklayout.lib.SwipeBackLayout");
        return ((SwipeBackLayout) view).getTargetView();
    }

    @Override // s83.i, s83.c
    public void h(s83.a aVar) {
        this.f353839h = aVar;
        if (!u()) {
            View view = this.f172690q.f443450h;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type me.imid.swipebacklayout.lib.SwipeBackLayout");
            ((SwipeBackLayout) view).d(new y3(aVar));
            return;
        }
        Activity activity = this.f172692s;
        if (activity instanceof MMActivity) {
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            if (((MMActivity) activity).getSwipeBackLayout() != null) {
                Activity activity2 = this.f172692s;
                kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((MMActivity) activity2).getSwipeBackLayout().setSwipeBackListener(this.f353838g);
            }
        }
    }

    @Override // s83.i, s83.c
    public void i(boolean z16) {
    }

    @Override // s83.i, s83.c
    public void k(boolean z16, b93.e helper) {
        Intent intent;
        Intent intent2;
        Intent intent3;
        Intent intent4;
        kotlin.jvm.internal.o.g(helper, "helper");
        if (((zc.u) this.f172690q.f443408f).f443449a.f(false)) {
            return;
        }
        if (z16) {
            Activity activity = this.f172692s;
            if (activity != null && (intent4 = activity.getIntent()) != null) {
                intent4.putExtra("MMActivity.OverrideExitAnimation", R.anim.f34695d6);
            }
            Activity activity2 = this.f172692s;
            if (activity2 != null && (intent3 = activity2.getIntent()) != null) {
                intent3.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.f34573p);
            }
        } else {
            Activity activity3 = this.f172692s;
            if (activity3 != null && (intent2 = activity3.getIntent()) != null) {
                intent2.putExtra("MMActivity.OverrideExitAnimation", 0);
            }
            Activity activity4 = this.f172692s;
            if (activity4 != null && (intent = activity4.getIntent()) != null) {
                intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, 0);
            }
        }
        Activity activity5 = this.f172692s;
        if (activity5 != null) {
            activity5.finish();
        }
    }

    @Override // s83.i
    public void r(Activity activity) {
        this.f172692s = activity;
    }

    public final boolean u() {
        StringBuilder sb6 = new StringBuilder("useActivityEnv: ");
        e0 e0Var = this.f172690q;
        sb6.append(((zc.u) e0Var.f443408f).f443449a.f443459d.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageWebViewMultiTaskPageAdapter", sb6.toString(), null);
        return ((zc.u) e0Var.f443408f).f443449a.f443459d.size() <= 1;
    }
}
