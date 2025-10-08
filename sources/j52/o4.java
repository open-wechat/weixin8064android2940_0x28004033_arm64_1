package j52;

import android.app.Activity;
import android.view.MenuItem;

/* loaded from: classes.dex */
public final class o4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q4 f277149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f277150e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f277151f;

    public o4(q4 q4Var, Activity activity, di5.l lVar) {
        this.f277149d = q4Var;
        this.f277150e = activity;
        this.f277151f = lVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
            q4 q4Var = this.f277149d;
            String str = q4Var.f277191e;
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            z3Var.b(str, fx1.b.c(), "person_page_more_recent_switch_pop_close_clear", "");
            q4.B3(q4Var, 5, new n4(this.f277150e, this.f277151f));
        }
    }
}
