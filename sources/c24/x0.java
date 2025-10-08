package c24;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j1 f19253d;

    /* renamed from: e */
    public final /* synthetic */ int f19254e;

    public x0(j1 j1Var, int i16) {
        this.f19253d = j1Var;
        this.f19254e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j1 j1Var = this.f19253d;
        ArrayList arrayList = j1Var.f19176m;
        int i16 = this.f19254e;
        if (((i) arrayList.get(i16)).f19165a != 2) {
            j1Var.f19177n.add(j1Var.f19184u.get(i16));
        }
        int i17 = i16 + 1;
        if (i17 < j1Var.f19184u.size()) {
            j1Var.f19177n.add(j1Var.f19184u.get(i17));
            j1Var.n();
        }
        j1Var.getClass();
        v14.w.f377876t.l().post(new e1(j1Var));
    }
}
