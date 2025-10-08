package x94;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.a95;
import wq4.di6;
import wq4.lm6;
import wq4.ma6;
import wq4.oa6;
import wq4.os;
import wq4.ul6;

/* loaded from: classes4.dex */
public class s0 implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ a95 f421745d;

    /* renamed from: e */
    public final /* synthetic */ t0 f421746e;

    public s0(t0 t0Var, a95 a95Var) {
        this.f421746e = t0Var;
        this.f421745d = a95Var;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "requestVideoUrlResultParse";
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        int i16;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f421745d.f394556d.f403265d.iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            lm6 lm6Var = (lm6) it.next();
            ma6 ma6Var = new ma6();
            if (!x8.K0(lm6Var.f404242d.f408040d)) {
                ma6Var.f404806h = lm6Var.f404242d.f408040d;
                ul6 ul6Var = lm6Var.f404244f;
                if (ul6Var != null && ul6Var.f411752d == 1) {
                    os osVar = ul6Var.f411754f;
                    if (osVar != null && !x8.L0(osVar.f406762d)) {
                        ma6Var.K.clear();
                        ul6 ul6Var2 = lm6Var.f404244f;
                        ma6Var.Q = ul6Var2.f411755g;
                        Iterator it5 = ul6Var2.f411754f.f406762d.iterator();
                        while (it5.hasNext()) {
                            di6 di6Var = (di6) it5.next();
                            oa6 oa6Var = new oa6();
                            oa6Var.f406399d = di6Var.f397374d.i();
                            oa6Var.f406400e = 0;
                            ma6Var.K.add(oa6Var);
                            ma6Var.f404801J = di6Var.f397376f;
                        }
                        oa6 oa6VarF = h94.b0.f(ma6Var.K);
                        if (oa6VarF != null) {
                            ma6Var.f404803e = oa6VarF.f406399d;
                            ma6Var.U = oa6VarF.f406400e;
                        }
                    }
                } else if (ul6Var != null && ul6Var.f411752d == 2) {
                    os osVar2 = ul6Var.f411753e;
                    if (osVar2 != null && !x8.L0(osVar2.f406762d)) {
                        ma6Var.K.clear();
                        ul6 ul6Var3 = lm6Var.f404244f;
                        ma6Var.Q = ul6Var3.f411755g;
                        Iterator it6 = ul6Var3.f411753e.f406762d.iterator();
                        while (it6.hasNext()) {
                            di6 di6Var2 = (di6) it6.next();
                            oa6 oa6Var2 = new oa6();
                            oa6Var2.f406399d = di6Var2.f397374d.i();
                            oa6Var2.f406400e = 0;
                            ma6Var.K.add(oa6Var2);
                            ma6Var.f404801J = di6Var2.f397376f;
                        }
                        oa6 oa6VarF2 = h94.b0.f(ma6Var.K);
                        if (oa6VarF2 != null) {
                            ma6Var.f404803e = oa6VarF2.f406399d;
                            ma6Var.U = oa6VarF2.f406400e;
                        }
                    }
                } else if (!x8.K0(lm6Var.f404245g)) {
                    ma6Var.K.clear();
                    z0.s(ma6Var, lm6Var.f404245g, "");
                    oa6 oa6VarF3 = h94.b0.f(ma6Var.K);
                    if (oa6VarF3 != null) {
                        ma6Var.f404803e = oa6VarF3.f406399d;
                        ma6Var.U = oa6VarF3.f406400e;
                        ul6 ul6Var4 = lm6Var.f404244f;
                        if (ul6Var4 != null) {
                            ma6Var.Q = ul6Var4.f411755g;
                        }
                    }
                }
                arrayList.add(ma6Var);
            }
        }
        synchronized (this.f421746e.f421749e) {
            List listB = this.f421746e.f421749e.b();
            if (x8.L0(listB)) {
                return;
            }
            while (true) {
                LinkedList linkedList = (LinkedList) listB;
                if (i16 >= linkedList.size()) {
                    return;
                }
                ma6 ma6Var2 = (ma6) linkedList.get(i16);
                Iterator it7 = arrayList.iterator();
                while (it7.hasNext()) {
                    ma6 ma6Var3 = (ma6) it7.next();
                    if (ma6Var2.f404806h.equals(ma6Var3.f404806h)) {
                        ma6Var2.K = ma6Var3.K;
                        ma6Var2.f404801J = ma6Var3.f404801J;
                        ma6Var2.f404803e = ma6Var3.f404803e;
                        ma6Var2.Q = ma6Var3.Q;
                    }
                }
                i16++;
            }
        }
    }
}
