package androidx.appcompat.widget;

import android.R;
import android.view.View;
import android.view.Window;

/* loaded from: classes12.dex */
public class x2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final l0.a f5595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z2 f5596e;

    public x2(z2 z2Var) {
        this.f5596e = z2Var;
        this.f5595d = new l0.a(z2Var.f5606a.getContext(), 0, R.id.home, 0, 0, z2Var.f5614i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        z2 z2Var = this.f5596e;
        Window.Callback callback = z2Var.f5617l;
        if (callback == null || !z2Var.f5618m) {
            return;
        }
        callback.onMenuItemSelected(0, this.f5595d);
    }
}
