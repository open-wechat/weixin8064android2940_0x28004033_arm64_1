package su0;

import android.os.Looper;
import bv4.n0;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.messenger.foundation.t;
import com.tencent.mm.plugin.messenger.foundation.u;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.n8;
import nt0.s1;
import qo4.q1;
import r53.c3;
import r53.i3;
import rg0.j1;
import vr.v1;
import wq4.hl6;
import wq4.n43;
import wq4.sm5;
import wq4.uc4;

/* loaded from: classes7.dex */
public class n implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f359007d;

    public n(g gVar) {
        this.f359007d = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16;
        boolean z16;
        String str;
        int i17;
        boolean z17;
        g gVar = this.f359007d;
        Object[] objArr = null;
        int i18 = 0;
        if (((ArrayList) gVar.f358985e).isEmpty()) {
            m2.j("MicroMsg.GetContactService", "tryStartNetscene respHandler queue maybe this time is null , wait doscene!", null);
            return false;
        }
        boolean z18 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i19 = gVar.f358981a ? 5 : 15;
        ArrayList arrayList = new ArrayList(i19 * 2);
        int i26 = 0;
        while (i26 < i19) {
            o oVar = (o) ((ArrayList) gVar.f358985e).get(i18);
            if (oVar == null) {
                m2.j("MicroMsg.GetContactService", "tryStartNetscene respHandler queue maybe this time is null , break and wait doscene!", objArr);
            } else {
                n43 n43Var = oVar.f359008a;
                LinkedList linkedList = n43Var.f405374e;
                LinkedList linkedList2 = n43Var.f405375f;
                LinkedList linkedList3 = n43Var.f405377h;
                if (linkedList3 != null && linkedList3.size() > 0) {
                    Iterator it = linkedList3.iterator();
                    while (it.hasNext()) {
                        sm5 sm5Var = (sm5) it.next();
                        if (sm5Var != null) {
                            ((u1) ((i3) j1.s(i3.class))).fa().q0(sm5Var.f410025d, sm5Var.f410026e);
                        }
                    }
                }
                int i27 = oVar.f359009b;
                if (linkedList2.size() != linkedList.size()) {
                    m2.s("MicroMsg.GetContactService", "find warn %s %s", Integer.valueOf(linkedList2.size()), Integer.valueOf(linkedList.size()));
                }
                int iMin = Math.min(linkedList2.size(), linkedList.size());
                if (iMin <= i27) {
                    g.m(gVar.f358985e);
                    if (((ArrayList) gVar.f358985e).isEmpty()) {
                        m2.j("MicroMsg.GetContactService", "tryStartNetscene respHandler resp proc fin gr.curIdx:%d size:%d and retList is empty break", Integer.valueOf(i27), Integer.valueOf(iMin));
                        gVar.f358986f = 0L;
                        gVar.f358988h.c(0L, 0L);
                    } else {
                        m2.j("MicroMsg.GetContactService", "tryStartNetscene respHandler resp proc fin gr.curIdx:%d size:%d and retList is not empty continue next", Integer.valueOf(i27), Integer.valueOf(iMin));
                        i17 = i18;
                    }
                } else {
                    uc4 uc4Var = (uc4) linkedList.get(i27);
                    int iIntValue = ((Integer) linkedList2.get(i27)).intValue();
                    String strG = yy0.j1.g(uc4Var.f411507d);
                    str = "";
                    if (strG == null) {
                        strG = "";
                    }
                    String str2 = uc4Var.f411506J;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = uc4Var.Z;
                    if (str3 == null) {
                        str3 = "";
                    }
                    arrayList.add(strG);
                    arrayList.add(str2);
                    arrayList.add(str3);
                    if (iIntValue == -477) {
                        i17 = 0;
                        m2.e("MicroMsg.GetContactService", "respHandler getFailed USERNAME_INVAILD :%d ErrName: %s %s %s %s %s", Integer.valueOf(iIntValue), strG, str2, Boolean.valueOf(p.da().e0(strG)), Boolean.valueOf(p.da().e0(str2)), Boolean.valueOf(s1.N(strG)));
                        ql3.f.INSTANCE.idkeyStat(832L, 1L, 1L, false);
                        z17 = false;
                    } else if (iIntValue != 0) {
                        m2.e("MicroMsg.GetContactService", "respHandler getFailed :%d ErrName: %s %s %s", Integer.valueOf(iIntValue), strG, str2, Boolean.valueOf(s1.N(strG)));
                        ql3.f.INSTANCE.idkeyStat(832L, 2L, 1L, false);
                        z17 = false;
                        i17 = 0;
                    } else {
                        LinkedList linkedList4 = oVar.f359008a.f405376g;
                        if (linkedList4 == null || linkedList4.size() <= i27 || !strG.equals(((hl6) oVar.f359008a.f405376g.get(i27)).f400892d)) {
                            Object[] objArr2 = new Object[3];
                            LinkedList linkedList5 = oVar.f359008a.f405376g;
                            i17 = 0;
                            objArr2[0] = linkedList5 == null ? "null" : Integer.valueOf(linkedList5.size());
                            objArr2[1] = Integer.valueOf(i27);
                            objArr2[2] = strG;
                            m2.s("MicroMsg.GetContactService", "get antispamticket from resp failed: list:%s idx:%d  user:%s", objArr2);
                        } else {
                            String str4 = ((hl6) oVar.f359008a.f405376g.get(i27)).f400893e;
                            str = str4 != null ? str4 : "";
                            i17 = 0;
                        }
                        m2.j("MicroMsg.GetContactService", "dkverify respHandler mod contact: %s %s %s %s", strG, str2, str, Integer.valueOf(oVar.f359010c));
                        q1 q1VarAa = ((ur.d) ((v1) n0.c(v1.class))).aa();
                        int i28 = oVar.f359010c;
                        ((f7) q1VarAa).getClass();
                        ((u) ((c3) n0.c(c3.class))).getClass();
                        t.b(uc4Var, str, null, true, false, i28);
                        ql3.f.INSTANCE.idkeyStat(832L, 0L, 1L, false);
                        z17 = true;
                    }
                    new q3(Looper.getMainLooper()).post(new m(this, strG, str2, z17));
                    oVar.f359009b++;
                }
                i26++;
                i18 = i17;
                objArr = null;
            }
            int i29 = i18;
            i16 = i29 == true ? 1 : 0;
            z16 = i29;
            break;
        }
        i16 = i18;
        z16 = 1;
        int size = arrayList.size();
        if (size > 0) {
            long jB = n8.b().t().b(Thread.currentThread().getId());
            f fVarDa = p.da();
            for (int i36 = i16; i36 < size; i36++) {
                fVarDa.e0((String) arrayList.get(i36));
            }
            n8.b().t().h(jB);
        }
        m2.j("MicroMsg.GetContactService", "tryStartNetscene respHandler onTimerExpired netSceneRunning : " + gVar.f358981a + " ret: " + z16 + " maxCnt: " + i19 + " deleteCount: " + size + " take: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
        return z16;
    }
}
