package od2;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class e6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f6 f318103d;

    public e6(f6 f6Var) {
        this.f318103d = f6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f6 f6Var = this.f318103d;
        ViewGroup viewGroup = f6Var.I;
        if (viewGroup != null) {
            viewGroup.getGlobalVisibleRect(f6Var.Y);
        }
        f6Var.f318139h.setInterceptTouchRect(f6Var.Y);
    }
}
