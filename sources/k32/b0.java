package k32;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes2.dex */
public final class b0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f285984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f285985e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f285986f;

    public b0(androidx.lifecycle.y yVar, long j16, c0 c0Var) {
        this.f285984d = yVar;
        this.f285985e = j16;
        this.f285986f = c0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            d0.f285994e.s(this.f285984d, false, this.f285985e, this.f285986f);
        }
    }
}
