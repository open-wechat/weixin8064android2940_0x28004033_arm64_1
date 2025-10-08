package t35;

import android.view.MenuItem;
import bv4.n0;
import tw4.t4;
import x35.f0;

/* loaded from: classes7.dex */
public final class d0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u35.n f360664d;

    public d0(u35.n nVar) {
        this.f360664d = nVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            f0 f0Var = (f0) n0.c(f0.class);
            u35.n nVar = this.f360664d;
            String strY0 = nVar.f369731u.y0();
            kotlin.jvm.internal.o.f(strY0, "getChatRoomName(...)");
            f0Var.aa(strY0, nVar.f369731u.D0());
            nVar.f369713e = 3;
        }
    }
}
