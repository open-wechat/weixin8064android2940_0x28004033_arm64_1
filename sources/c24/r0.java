package c24;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j1 f19230d;

    /* renamed from: e */
    public final /* synthetic */ int f19231e;

    public r0(j1 j1Var, int i16) {
        this.f19230d = j1Var;
        this.f19231e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j1 j1Var = this.f19230d;
        ArrayList arrayList = j1Var.f19176m;
        int i16 = this.f19231e;
        if (((i) arrayList.get(i16)).f19165a != 2) {
            j1Var.f19177n.add(j1Var.f19184u.get(i16));
        }
        int i17 = i16 + 1;
        if (i17 < j1Var.f19184u.size()) {
            j1Var.f19177n.add(j1Var.f19184u.get(i17));
            j1Var.n();
        }
    }
}
