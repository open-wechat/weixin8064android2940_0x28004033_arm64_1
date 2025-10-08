package e32;

import android.view.MenuItem;
import android.widget.PopupWindow;
import com.tencent.mm.ui.MMFragmentActivity;
import pp2.f5;
import sf2.r1;
import tw4.t4;
import wq4.al2;
import wq4.sm;

/* loaded from: classes2.dex */
public final class l implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sm f218198d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f218199e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PopupWindow.OnDismissListener f218200f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f218201g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ al2 f218202h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f218203i;

    public l(sm smVar, r1 r1Var, PopupWindow.OnDismissListener onDismissListener, MMFragmentActivity mMFragmentActivity, al2 al2Var, boolean z16) {
        this.f218198d = smVar;
        this.f218199e = r1Var;
        this.f218200f = onDismissListener;
        this.f218201g = mMFragmentActivity;
        this.f218202h = al2Var;
        this.f218203i = z16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 11) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            k32.w wVar = k32.w.f286066e;
            long j16 = this.f218198d.getLong(0);
            r1 r1Var = this.f218199e;
            wVar.s(j16, r1Var.getFeedObject().getId(), r1Var.getFeedObject().getObjectNonceId(), true, new k(this.f218201g, this.f218202h, this.f218203i, this.f218198d, this.f218199e));
        }
        this.f218200f.onDismiss();
    }
}
