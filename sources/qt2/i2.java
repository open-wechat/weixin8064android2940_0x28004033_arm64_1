package qt2;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class i2 implements ft2.p2 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f339860a;

    public i2(s2 s2Var, r2 r2Var) {
        this.f339860a = new WeakReference(r2Var.f340002e);
    }

    @Override // ft2.p2
    public void a(ft2.q2 q2Var) {
        View view = (View) this.f339860a.get();
        if (view == null || !q2Var.equals(view.getTag())) {
            return;
        }
        view.setTag(null);
    }
}
