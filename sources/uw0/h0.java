package uw0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowManager;

/* loaded from: classes3.dex */
public final class h0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f376320d;

    public h0(p1 p1Var) {
        this.f376320d = p1Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        p1 p1Var = this.f376320d;
        ViewParent parent = p1Var.f376355g.getParent();
        if (parent != null) {
            ViewGroup viewGroup = (ViewGroup) parent;
            Context context = p1Var.f376352d;
            Object systemService = context.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
            View view = p1Var.f376355g;
            if (rotation == 1 || rotation == 3) {
                if (view.getLayoutParams().height != -2) {
                    view.getLayoutParams().height = -2;
                    view.requestLayout();
                    return;
                }
                return;
            }
            int iK = (is4.a.k(context) * 3) / 4;
            boolean z16 = view.getHeight() > iK;
            p1Var.K = z16;
            if (z16) {
                Context context2 = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                p1Var.b(context2);
                view.getLayoutParams().height = Math.min(iK, view.getHeight());
                view.requestLayout();
            }
        }
    }
}
