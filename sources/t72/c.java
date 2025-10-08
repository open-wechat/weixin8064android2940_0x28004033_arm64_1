package t72;

import android.content.Context;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.b0;
import com.tencent.mm.sdk.platformtools.x8;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import qb2.fd;
import s72.m0;
import s72.v0;
import tw4.e1;
import tw4.t4;
import yc2.q1;

/* loaded from: classes2.dex */
public final class c implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f361998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f361999e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fd f362000f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ PopupWindow.OnDismissListener f362001g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f362002h;

    public c(s0 s0Var, l lVar, fd fdVar, PopupWindow.OnDismissListener onDismissListener, Context context) {
        this.f361998d = s0Var;
        this.f361999e = lVar;
        this.f362000f = fdVar;
        this.f362001g = onDismissListener;
        this.f362002h = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        x0 x0Var;
        int itemId = menuItem.getItemId();
        i iVar = i.f362013a;
        fd bulletInfo = this.f362000f;
        l lVar = this.f361999e;
        PopupWindow.OnDismissListener onDismissListener = this.f362001g;
        s0 s0Var = this.f361998d;
        if (itemId == 1) {
            i.a(iVar, s0Var, q1.Y2);
            i.f362015c = false;
            v0 v0Var = (v0) lVar;
            v0Var.getClass();
            kotlin.jvm.internal.o.g(bulletInfo, "bulletInfo");
            s0 s0Var2 = v0Var.f369882d.f369890i;
            if (s0Var2 != null && (x0Var = s0Var2.f20430d) != null) {
                kotlinx.coroutines.l.d(x0Var, null, null, new m0(v0Var, bulletInfo, null), 3, null);
            }
            onDismissListener.onDismiss();
            return;
        }
        if (itemId != 3) {
            if (itemId != 4) {
                return;
            }
            i.a(iVar, s0Var, q1.W2);
            String strJ = bulletInfo.j();
            if (strJ == null) {
                strJ = "";
            }
            if (!x8.K0(strJ)) {
                b0.e(strJ);
                Context context = this.f362002h;
                e1.S(context, context.getString(R.string.f46332st));
            }
            onDismissListener.onDismiss();
            return;
        }
        i.a(iVar, s0Var, q1.X2);
        v0 v0Var2 = (v0) lVar;
        k kVar = v0Var2.f353394g;
        if (kVar != null) {
            kVar.onDetach();
        }
        v0Var2.f353394g = null;
        FrameLayout frameLayout = v0Var2.f353393f;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        q2 q2Var = v0Var2.f353403s;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        v0Var2.f353403s = null;
        onDismissListener.onDismiss();
    }
}
