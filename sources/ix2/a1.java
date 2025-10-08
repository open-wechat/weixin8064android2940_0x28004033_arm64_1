package ix2;

import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public class a1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ f1 f274888d;

    public a1(f1 f1Var) {
        this.f274888d = f1Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f274888d.f274908f.postDelayed(new z0(this), 175L);
    }
}
