package y62;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f430205d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f430206e;

    public a3(h3 h3Var, View view) {
        this.f430205d = h3Var;
        this.f430206e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.LayoutParams layoutParams;
        h3 h3Var = this.f430205d;
        View viewP3 = h3Var.P3();
        if (viewP3 == null) {
            return;
        }
        View viewP32 = h3Var.P3();
        if (viewP32 == null || (layoutParams = viewP32.getLayoutParams()) == null) {
            layoutParams = null;
        } else {
            layoutParams.width = this.f430206e.getWidth();
        }
        viewP3.setLayoutParams(layoutParams);
    }
}
