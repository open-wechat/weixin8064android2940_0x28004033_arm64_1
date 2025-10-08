package g02;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import vz1.d2;
import vz1.f2;
import vz1.g4;
import vz1.m4;
import vz1.o1;
import wq4.wl0;
import wq4.yn0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class q0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n1 f234660d;

    /* renamed from: e */
    public final /* synthetic */ int f234661e;

    /* renamed from: f */
    public final /* synthetic */ int f234662f;

    /* renamed from: g */
    public final /* synthetic */ p0 f234663g;

    public q0(p0 p0Var, n1 n1Var, int i16, int i17) {
        this.f234663g = p0Var;
        this.f234660d = n1Var;
        this.f234661e = i16;
        this.f234662f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        p0 p0Var = this.f234663g;
        p0Var.f234657g = false;
        int i17 = ((m4) this.f234660d).f387391f;
        ((HashMap) p0.f234652m).remove(Integer.valueOf(i17));
        int i18 = this.f234661e;
        if (i18 != 3 || i18 != 0) {
            p0Var.f234655e--;
        }
        d2 d2VarZ7 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().z7(i17);
        if (d2VarZ7 == null || (i16 = d2VarZ7.field_itemStatus) == 10) {
            return;
        }
        int i19 = this.f234662f;
        if (i19 != 0 || i18 != 0) {
            HashMap map = (HashMap) p0.f234653n;
            Integer numValueOf = Integer.valueOf(x8.j1((Integer) map.get(Integer.valueOf(i17)), 0));
            if (i19 != 1 && i19 != 0) {
                numValueOf = Integer.valueOf(numValueOf.intValue() - 1);
            }
            if (numValueOf.intValue() <= 0) {
                Map map2 = f2.f387329a;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10659, 0, Integer.valueOf(d2VarZ7.field_type), Integer.valueOf(i18 == -401 ? -4 : i19 == 4 ? -2 : -1), Long.valueOf(o1.K(d2VarZ7)), Long.valueOf(f2.a(d2VarZ7.field_localId)));
                map.remove(Integer.valueOf(i17));
                m2.e("MicroMsg.Fav.FavModService", "achieved retry limit, set error, favId:%d", Integer.valueOf(i17));
                d2VarZ7.field_itemStatus = 18;
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2VarZ7, d4.COL_LOCALID);
            }
        } else if (i16 == 17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10659, 0, Integer.valueOf(d2VarZ7.field_type), 0, Long.valueOf(o1.K(d2VarZ7)), Long.valueOf(f2.a(d2VarZ7.field_localId)));
            m2.j("MicroMsg.Fav.FavModService", "mod end set status done. favId:%d localId:%s", Integer.valueOf(d2VarZ7.field_id), Long.valueOf(d2VarZ7.field_localId));
            d2VarZ7.field_itemStatus = 10;
            wl0 wl0Var = new wl0();
            StringBuffer stringBuffer = new StringBuffer();
            wl0Var.f413521d = d2VarZ7.field_id;
            stringBuffer.append("favid:" + d2VarZ7.field_id);
            wl0Var.f413522e = new LinkedList();
            Iterator it = d2VarZ7.field_favProto.f410838f.iterator();
            while (it.hasNext()) {
                zk0 zk0Var = (zk0) it.next();
                if (zk0Var.S1 != 0) {
                    yn0 yn0Var = new yn0();
                    int i26 = zk0Var.S1;
                    if (i26 > 0) {
                        yn0Var.f415360d = zk0Var.T;
                        yn0Var.f415361e = 0;
                        yn0Var.f415362f = i26;
                    } else {
                        yn0Var.f415360d = zk0Var.T;
                        yn0Var.f415361e = 1;
                        yn0Var.f415362f = -i26;
                    }
                    stringBuffer.append(" fileId:" + yn0Var.f415360d + " IsThumb:" + yn0Var.f415361e + " status:" + yn0Var.f415362f);
                    wl0Var.f413522e.add(yn0Var);
                    zk0Var.S1 = 0;
                    zk0Var.T1 = true;
                }
            }
            m2.j("MicroMsg.Fav.FavModService", "checkFavItem %s", stringBuffer.toString());
            if (wl0Var.f413522e.size() > 0) {
                com.tencent.mm.plugin.fav.o oVar = (com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class));
                oVar.getClass();
                x3.h(new com.tencent.mm.plugin.fav.m(oVar, new e02.a(wl0Var)));
            }
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2VarZ7, d4.COL_LOCALID);
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().U5(d2VarZ7.field_localId);
        }
        if (p0Var.f234655e <= 0) {
            m2.j("MicroMsg.Fav.FavModService", "klem stopFlag <= 0 , Stop Service", null);
            p0Var.b();
        } else {
            if (p0.a(p0Var)) {
                return;
            }
            ((zz1.a0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).ob()).R3(5, 3, new p0$$a());
        }
    }

    public String toString() {
        return super.toString() + "|onSceneEnd";
    }
}
