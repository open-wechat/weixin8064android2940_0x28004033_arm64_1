package t42;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class e3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j3 f360872e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f360873f;

    public e3(c75.s0 s0Var, j3 j3Var, View view) {
        this.f360871d = s0Var;
        this.f360872e = j3Var;
        this.f360873f = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f360871d;
        ImageView imageView = (ImageView) s0Var.n(R.id.r2o);
        if (imageView != null) {
            j3 j3Var = this.f360872e;
            j3.F(j3Var, s0Var, imageView, "onPreDraw");
            j3Var.H(s0Var, this.f360873f, true, "onPreDraw");
        }
    }
}
