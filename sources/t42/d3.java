package t42;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class d3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360850d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j3 f360851e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f360852f;

    public d3(c75.s0 s0Var, j3 j3Var, View view) {
        this.f360850d = s0Var;
        this.f360851e = j3Var;
        this.f360852f = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f360850d;
        ImageView imageView = (ImageView) s0Var.n(R.id.r2o);
        View view = this.f360852f;
        j3 j3Var = this.f360851e;
        if (imageView != null) {
            j3.F(j3Var, s0Var, imageView, "onConfigurationChanged");
            j3Var.H(s0Var, view, true, "onConfigurationChanged");
        }
        j3Var.f361015w = true;
        view.getViewTreeObserver().addOnPreDrawListener(j3Var);
    }
}
