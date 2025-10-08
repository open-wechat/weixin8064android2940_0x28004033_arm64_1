package t42;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class q3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f361178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t3 f361179e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f361180f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f361181g;

    public q3(View view, t3 t3Var, View view2, View view3) {
        this.f361178d = view;
        this.f361179e = t3Var;
        this.f361180f = view2;
        this.f361181g = view3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f361178d;
        if (view instanceof ViewGroup) {
            int childCount = ((ViewGroup) view).getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = ((ViewGroup) view).getChildAt(i16);
                if (childAt != null) {
                    childAt.animate().alpha(0.0f).setDuration(250L).start();
                }
            }
        }
        t3 t3Var = this.f361179e;
        View view2 = this.f361178d;
        View view3 = this.f361180f;
        b52.h.E(t3Var, view2, view3, 250L, null, new p3(this.f361181g, view3, view2), 8, null);
    }
}
