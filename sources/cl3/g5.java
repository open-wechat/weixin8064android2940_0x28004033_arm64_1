package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerUDRUI;

/* loaded from: classes.dex */
public final class g5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerUDRUI f24827d;

    public g5(RepairerUDRUI repairerUDRUI) {
        this.f24827d = repairerUDRUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RepairerUDRUI repairerUDRUI = this.f24827d;
        d5 d5Var = repairerUDRUI.f;
        if (d5Var == null) {
            kotlin.jvm.internal.o.o("listAdapter");
            throw null;
        }
        ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).getClass();
        d5Var.f24795d = zv4.t.g().f();
        d5 d5Var2 = repairerUDRUI.f;
        if (d5Var2 != null) {
            d5Var2.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.o.o("listAdapter");
            throw null;
        }
    }
}
