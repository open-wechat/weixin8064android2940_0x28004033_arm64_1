package t72;

import android.content.Context;
import android.view.MenuItem;
import android.widget.PopupWindow;
import c75.s0;
import com.tencent.mm.ui.widget.dialog.i1;
import qb2.fd;
import s72.v0;
import tw4.t4;
import yc2.q1;
import yc2.r1;

/* loaded from: classes2.dex */
public final class e implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f362005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fd f362006e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f362007f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f362008g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ PopupWindow.OnDismissListener f362009h;

    public e(l lVar, fd fdVar, s0 s0Var, Context context, PopupWindow.OnDismissListener onDismissListener) {
        this.f362005d = lVar;
        this.f362006e = fdVar;
        this.f362007f = s0Var;
        this.f362008g = context;
        this.f362009h = onDismissListener;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        i iVar = i.f362013a;
        s0 s0Var = this.f362007f;
        if (itemId != 2) {
            if (itemId != 5) {
                return;
            }
            i.f362015c = false;
            ((v0) this.f362005d).M3(this.f362006e);
            i.a(iVar, s0Var, q1.U2);
            return;
        }
        i.a(iVar, s0Var, q1.V2);
        i.f362015c = true;
        Context context = this.f362008g;
        i1 i1Var = new i1(context, 1, false);
        i1Var.f198461i = new b(context.getResources());
        Context context2 = this.f362008g;
        s0 s0Var2 = this.f362007f;
        fd fdVar = this.f362006e;
        l lVar = this.f362005d;
        PopupWindow.OnDismissListener onDismissListener = this.f362009h;
        i1Var.f198469q = new c(s0Var2, lVar, fdVar, onDismissListener, context2);
        i1Var.f198453d = new d(onDismissListener, s0Var2);
        i1Var.u();
        iVar.b(s0Var, r1.V2);
    }
}
