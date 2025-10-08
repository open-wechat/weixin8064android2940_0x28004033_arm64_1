package cp2;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.t1;
import wq4.m62;
import wq4.n62;
import zd2.x0;

/* loaded from: classes.dex */
public final class h0 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f205160a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n62 f205161b;

    public h0(k0 k0Var, n62 n62Var) {
        this.f205160a = k0Var;
        this.f205161b = n62Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            m62 m62Var = new m62();
            n62 n62Var = this.f205161b;
            m62Var.set(4, n62Var != null ? n62Var.getString(5) : null);
            m62Var.set(1, n62Var != null ? n62Var.getString(1) : null);
            m62Var.set(0, Integer.valueOf(n62Var != null ? n62Var.getInteger(0) : 0));
            m62Var.set(3, Integer.valueOf(n62Var != null ? n62Var.getInteger(7) : 0));
            k0 k0Var = this.f205160a;
            k0Var.A.a();
            x0 x0Var = (x0) k0Var.P0(x0.class);
            ma5.g gVarJ = new bp2.b(x0Var.f444317q.getLong(0), x0Var.f444313m, x0Var.f444321u, m62Var, 1).j();
            gVarJ.K(new g0(k0Var, n62Var));
            Context context = k0Var.f3734d.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) context);
        }
    }
}
