package pb0;

import android.content.Context;

@cv4.b
/* loaded from: classes4.dex */
public final class g3 extends bv4.w {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(of4.b.class);
        }
        of4.b bVar = (of4.b) c1VarA;
        bVar.getClass();
        bVar.B3(rg0.j1.u().h() + "WalletCoreDB-2.db");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
    }
}
