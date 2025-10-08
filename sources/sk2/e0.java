package sk2;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.o3;

/* loaded from: classes2.dex */
public final class e0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f356959d;

    /* renamed from: e */
    public final /* synthetic */ View f356960e;

    public e0(f0 f0Var, View view) {
        this.f356959d = f0Var;
        this.f356960e = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        f0 f0Var = this.f356959d;
        f0Var.getClass();
        View layout = this.f356960e;
        kotlin.jvm.internal.o.g(layout, "layout");
        if (!f0Var.f356980f) {
            int height = layout.getHeight();
            f0Var.f356967v = height;
            if (height == 0) {
                f0Var.f356967v = layout.getMeasuredHeight();
            }
            m2.j(f0Var.f356963r, "bottomHeight=" + f0Var.f356967v, null);
            f0Var.T3(8);
            f0Var.L3((float) f0Var.R3(), 260L);
            f0Var.f356980f = true;
            o3.b(o3.f230525a, f0Var.getActivity(), 1, null, 4, null);
            layout.removeCallbacks(f0Var.f356965t);
            if (true ^ (f0Var instanceof h0)) {
                f0Var.f356965t = new d0(f0Var);
                a20 a20Var = a20.f118939a;
                layout.postDelayed(f0Var.f356965t, ((Number) ((o32.g) ((oh5.n) a20.B2).getValue()).p()).longValue());
            }
        }
        ViewTreeObserver viewTreeObserver = layout.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(f0Var.f356966u);
        }
    }
}
