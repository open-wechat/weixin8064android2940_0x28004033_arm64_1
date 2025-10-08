package qw2;

import android.content.Context;
import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes.dex */
public final class l0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f340623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f340624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f340625f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Runnable f340626g;

    public l0(Context context, v0 v0Var, String str, Runnable runnable) {
        this.f340623d = context;
        this.f340624e = v0Var;
        this.f340625f = str;
        this.f340626g = runnable;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Context context = this.f340623d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
        i1Var.f198461i = new j0(context);
        i1Var.f198469q = new k0(this.f340624e, this.f340625f, context, this.f340626g);
        i1Var.u();
    }
}
