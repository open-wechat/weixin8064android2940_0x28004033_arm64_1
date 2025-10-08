package b32;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.storage.y2;
import pp2.f5;
import tw4.t4;
import wq4.m92;

/* loaded from: classes.dex */
public final class o implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f11588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f11589e;

    public o(int i16, di5.l lVar, Context context) {
        this.f11588d = lVar;
        this.f11589e = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            di5.l lVar = this.f11588d;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
            ((f5) bv4.n0.c(f5.class)).getClass();
            Context context = this.f11589e;
            kotlin.jvm.internal.o.g(context, "context");
            rg0.j1.u().d().x(y2.USERINFO_ACCOUNT_SELF_CONTINUE_WATCH_INT_SYNC, 0);
            k32.e eVar = k32.e.f285996e;
            m mVar = new m(context);
            eVar.getClass();
            m92 m92Var = new m92();
            m92Var.set(0, 2);
            k32.u0.r(eVar, m92Var, mVar, false, false, null, null, 60, null);
        }
    }
}
