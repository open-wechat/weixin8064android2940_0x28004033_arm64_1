package t8;

import com.google.android.exoplayer2.Format;

/* loaded from: classes15.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u f362193d;

    public n(u uVar) {
        this.f362193d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f362193d;
        if (uVar.P || uVar.A || uVar.f362243w == null || !uVar.f362246z) {
            return;
        }
        for (k0 k0Var : uVar.f362244x) {
            if (k0Var.i() == null) {
                return;
            }
        }
        j9.g gVar = uVar.f362238r;
        synchronized (gVar) {
            gVar.f278593a = false;
        }
        int length = uVar.f362244x.length;
        p0[] p0VarArr = new p0[length];
        uVar.H = new boolean[length];
        uVar.G = new boolean[length];
        uVar.F = uVar.f362243w.g();
        int i16 = 0;
        while (true) {
            boolean z16 = true;
            if (i16 >= length) {
                uVar.E = new q0(p0VarArr);
                uVar.A = true;
                ((w) uVar.f362232i).g(uVar.F, uVar.f362243w.b());
                uVar.f362242v.b(uVar);
                return;
            }
            Format formatI = uVar.f362244x[i16].i();
            p0VarArr[i16] = new p0(formatI);
            String str = formatI.f25709i;
            if (!j9.k.e(str) && !j9.k.d(str)) {
                z16 = false;
            }
            uVar.H[i16] = z16;
            uVar.I = z16 | uVar.I;
            i16++;
        }
    }
}
