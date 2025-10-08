package e32;

import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.ui.MMFragmentActivity;
import sf2.r1;
import tw4.t4;
import wq4.al2;
import wq4.sm;

/* loaded from: classes2.dex */
public final class g implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ al2 f218167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f218168e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sm f218169f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f218170g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ PopupWindow.OnDismissListener f218171h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f218172i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f218173m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f218174n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f218175o;

    public g(al2 al2Var, r1 r1Var, sm smVar, MMFragmentActivity mMFragmentActivity, PopupWindow.OnDismissListener onDismissListener, View view, di5.a aVar, boolean z16, int i16) {
        this.f218167d = al2Var;
        this.f218168e = r1Var;
        this.f218169f = smVar;
        this.f218170g = mMFragmentActivity;
        this.f218171h = onDismissListener;
        this.f218172i = view;
        this.f218173m = aVar;
        this.f218174n = z16;
        this.f218175o = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 10) {
            new zo.i0(this.f218167d, this.f218168e.getItemId(), this.f218169f.getLong(0), 1L).j().s(new f(this.f218172i, this.f218168e, this.f218169f, this.f218173m, this.f218170g, this.f218167d, this.f218174n, this.f218175o)).m(this.f218170g);
        }
        this.f218171h.onDismiss();
    }
}
