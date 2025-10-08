package w45;

import bv4.n0;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.LinkedList;
import java.util.Set;
import nt0.b2;
import p53.q1;
import rt.a0;
import wq4.sj5;
import wq4.uj5;
import yy0.j1;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n1 f388931d;

    /* renamed from: e */
    public final /* synthetic */ u f388932e;

    public j(u uVar, n1 n1Var) {
        this.f388932e = uVar;
        this.f388931d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        uj5 uj5VarK = ((q1) this.f388931d).K();
        int i16 = uj5VarK.D;
        u uVar = this.f388932e;
        if (i16 > 0) {
            for (sj5 sj5Var : uj5VarK.E) {
                int i17 = sj5Var.f409917q;
                Set set = b2.f314095a;
                if (d3.C3(i17)) {
                    if (uVar.f388956t == null) {
                        uVar.f388956t = new LinkedList();
                    }
                    uVar.f388956t.add(sj5Var);
                }
            }
        } else {
            String strG = j1.g(uj5VarK.f411670d);
            boolean z16 = x8.f182599a;
            if ((strG == null ? "" : strG).length() > 0) {
                sj5 sj5Var2 = new sj5();
                sj5Var2.f409907d = uj5VarK.f411670d;
                sj5Var2.f409917q = uj5VarK.f411680q;
                sj5Var2.f409915o = uj5VarK.f411678o;
                sj5Var2.f409908e = uj5VarK.f411671e;
                sj5Var2.f409920t = uj5VarK.f411683t;
                sj5Var2.A = uj5VarK.A;
                sj5Var2.f409914n = uj5VarK.f411677n;
                sj5Var2.f409913m = uj5VarK.f411676m;
                sj5Var2.f409911h = uj5VarK.f411674h;
                sj5Var2.f409918r = uj5VarK.f411681r;
                sj5Var2.f409922v = uj5VarK.f411685v;
                sj5Var2.f409919s = uj5VarK.f411682s;
                sj5Var2.f409921u = uj5VarK.f411684u;
                sj5Var2.f409926z = uj5VarK.f411689z;
                ((com.tencent.mm.feature.avatar.w) ((a0) n0.c(a0.class))).getClass();
                b1.da().s(strG, j1.d(uj5VarK.f411675i));
                if (uVar.f388956t == null) {
                    uVar.f388956t = new LinkedList();
                }
                uVar.f388956t.clear();
                int i18 = sj5Var2.f409917q;
                Set set2 = b2.f314095a;
                if (d3.C3(i18)) {
                    uVar.f388956t.add(sj5Var2);
                }
                uVar.f388956t.size();
            }
        }
        uVar.f388959w = false;
    }
}
