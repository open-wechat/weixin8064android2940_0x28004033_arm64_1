package gz1;

import com.tencent.mm.plugin.finder.viewmodel.component.oa0;
import com.tencent.mm.plugin.finder.viewmodel.component.pr;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import gf5.a80;
import gf5.dw;
import gf5.t70;
import gf5.v70;
import gf5.y70;
import wq4.eg4;

/* loaded from: classes9.dex */
public final class d0 implements u50.e {
    @Override // u50.e
    public Class get(int i16) {
        if (i16 == 25) {
            return oa0.class;
        }
        if (i16 != 27) {
            return null;
        }
        return pr.class;
    }

    @Override // u50.e
    public MultiTaskInfo k4(dw localStarData) {
        kotlin.jvm.internal.o.g(localStarData, "localStarData");
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        multiTaskInfo.E0().set(1, localStarData.b().getTitle());
        if (localStarData.b().f245300r[9]) {
            if (localStarData.b().b().f244546d == 3) {
                if (localStarData.b().b().f244551i[5]) {
                    eg4 eg4VarE0 = multiTaskInfo.E0();
                    t70 t70VarB = localStarData.b().b();
                    y70 y70Var = t70VarB.f244551i[5] ? t70VarB.f244549g : new y70();
                    eg4VarE0.set(5, y70Var.f246333g[2] ? y70Var.f246331e : "");
                    eg4 eg4VarE02 = multiTaskInfo.E0();
                    t70 t70VarB2 = localStarData.b().b();
                    y70 y70Var2 = t70VarB2.f244551i[5] ? t70VarB2.f244549g : new y70();
                    eg4VarE02.set(10, y70Var2.f246333g[1] ? y70Var2.f246330d : "");
                    eg4 eg4VarE03 = multiTaskInfo.E0();
                    t70 t70VarB3 = localStarData.b().b();
                    y70 y70Var3 = t70VarB3.f244551i[5] ? t70VarB3.f244549g : new y70();
                    eg4VarE03.set(0, y70Var3.f246333g[3] ? y70Var3.f246332f : "");
                }
            } else if (localStarData.b().b().f244546d == 2 && localStarData.b().b().f244551i[4]) {
                eg4 eg4VarE04 = multiTaskInfo.E0();
                t70 t70VarB4 = localStarData.b().b();
                a80 a80Var = t70VarB4.f244551i[4] ? t70VarB4.f244548f : new a80();
                eg4VarE04.set(5, a80Var.f238196g[2] ? a80Var.f238194e : "");
                eg4 eg4VarE05 = multiTaskInfo.E0();
                t70 t70VarB5 = localStarData.b().b();
                a80 a80Var2 = t70VarB5.f244551i[4] ? t70VarB5.f244548f : new a80();
                eg4VarE05.set(10, a80Var2.f238196g[1] ? a80Var2.f238193d : "");
                eg4 eg4VarE06 = multiTaskInfo.E0();
                t70 t70VarB6 = localStarData.b().b();
                a80 a80Var3 = t70VarB6.f244551i[4] ? t70VarB6.f244548f : new a80();
                eg4VarE06.set(0, a80Var3.f238196g[3] ? a80Var3.f238195f : "");
            }
        }
        return multiTaskInfo;
    }

    @Override // u50.e
    public dw w3(MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
        dw dwVar = new dw();
        v70 v70Var = new v70();
        t70 t70Var = new t70();
        int i16 = multiTaskInfo.field_type;
        boolean[] zArr = t70Var.f244551i;
        if (i16 == 25) {
            t70Var.f244546d = 3;
            zArr[1] = true;
            y70 y70Var = new y70();
            y70Var.f246330d = multiTaskInfo.E0().getString(10);
            boolean[] zArr2 = y70Var.f246333g;
            zArr2[1] = true;
            y70Var.f246331e = multiTaskInfo.E0().getString(5);
            zArr2[2] = true;
            y70Var.f246332f = multiTaskInfo.E0().getString(0);
            zArr2[3] = true;
            t70Var.f244549g = y70Var;
            zArr[5] = true;
        } else if (i16 == 27) {
            t70Var.f244546d = 2;
            zArr[1] = true;
            a80 a80Var = new a80();
            a80Var.f238193d = multiTaskInfo.E0().getString(10);
            boolean[] zArr3 = a80Var.f238196g;
            zArr3[1] = true;
            a80Var.f238194e = multiTaskInfo.E0().getString(5);
            zArr3[2] = true;
            a80Var.f238195f = multiTaskInfo.E0().getString(0);
            zArr3[3] = true;
            t70Var.f244548f = a80Var;
            zArr[4] = true;
        }
        v70Var.f245297o = t70Var;
        v70Var.f245300r[9] = true;
        dwVar.f239421d = v70Var;
        dwVar.f239423f[1] = true;
        return dwVar;
    }
}
