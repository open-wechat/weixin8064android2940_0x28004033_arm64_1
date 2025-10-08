package q40;

import android.content.Context;
import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes2.dex */
public final class x0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f333019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f333020e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r40.m0 f333021f;

    public x0(b1 b1Var, Context context, r40.m0 m0Var) {
        this.f333019d = b1Var;
        this.f333020e = context;
        this.f333021f = m0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        b1.da(this.f333019d, this.f333020e, menuItem, i16, this.f333021f);
    }
}
