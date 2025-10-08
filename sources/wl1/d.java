package wl1;

import bv4.n0;
import c30.i;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.modelimage.o0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import d30.c0;
import java.util.ArrayList;
import java.util.List;
import nt1.z;
import p53.t0;
import qt1.u;
import v55.t;
import v55.w;

/* loaded from: classes3.dex */
public class d implements c {
    @Override // wl1.c
    public List b(i8 i8Var) {
        if (i8Var == null) {
            return null;
        }
        ((i) ((c0) n0.c(c0.class))).getClass();
        o0 o0VarYa = c2.ya();
        t0 t0Var = (t0) n0.c(t0.class);
        e0 e0VarV2 = o0VarYa.v2(i8Var);
        if (e0VarV2 == null || e0VarV2.f66876a == 0) {
            m2.s("MicroMsg.ImageMsgHandler", "can not get imgInfo", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        w wVar = w.f378984i;
        y40.b bVar = (y40.b) t0Var;
        String strBa = bVar.Ba(i8Var, wVar, e0VarV2.f66882g, "", "");
        c.a(arrayList, i8Var, strBa, 21);
        w wVar2 = w.f378985m;
        String strBa2 = bVar.Ba(i8Var, wVar2, e0VarV2.f66882g, "", "");
        c.a(arrayList, i8Var, strBa2, 22);
        if (e0VarV2.j()) {
            e0 e0VarI2 = o0VarYa.i2(Long.valueOf(e0VarV2.f66894s));
            String strBa3 = bVar.Ba(i8Var, w.f378982g, e0VarI2.f66880e, "", "");
            if (!e0VarI2.f66880e.startsWith("SERVERID://")) {
                c.a(arrayList, i8Var, strBa3, 23);
            }
            String strBa4 = bVar.Ba(i8Var, wVar, e0VarI2.f66882g, "", "");
            if (!x8.D0(strBa4, strBa)) {
                c.a(arrayList, i8Var, strBa4, 24);
            }
            String strBa5 = bVar.Ba(i8Var, wVar2, e0VarI2.f66882g, "", "");
            if (!x8.D0(strBa5, strBa2)) {
                c.a(arrayList, i8Var, strBa5, 25);
            }
            c.a(arrayList, i8Var, bVar.Ka(e0VarI2.f66880e + "_lp", "", "", false), 68);
        }
        String strBa6 = bVar.Ba(i8Var, t.f378974a.d(e0VarV2.l()), e0VarV2.f66880e, "", "");
        c.a(arrayList, i8Var, strBa6, 20);
        String strBa7 = bVar.Ba(i8Var, w.f378983h, e0VarV2.f66881f, "", "");
        c.a(arrayList, i8Var, strBa7, 26);
        z zVar = (z) ((u) n0.c(u.class));
        c.a(arrayList, i8Var, zVar.fa(strBa6), 27);
        c.a(arrayList, i8Var, zVar.fa(strBa7), 28);
        c.a(arrayList, i8Var, bVar.Ba(i8Var, w.f378988p, e0VarV2.f66880e, "", ""), 67);
        return arrayList;
    }
}
