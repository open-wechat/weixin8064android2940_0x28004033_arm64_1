package g02;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import vz1.d2;
import vz1.f2;
import vz1.g4;
import vz1.i4;
import vz1.o1;

/* loaded from: classes13.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f234710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f234711e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f234712f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x0 f234713g;

    public y0(x0 x0Var, n1 n1Var, int i16, int i17) {
        this.f234713g = x0Var;
        this.f234710d = n1Var;
        this.f234711e = i16;
        this.f234712f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        n1 n1Var = this.f234710d;
        if (n1Var.getType() == 401 && (n1Var instanceof i4)) {
            x0 x0Var = this.f234713g;
            x0Var.f234706g = false;
            d2 d2Var = ((i4) n1Var).f387352f;
            long j16 = d2Var.field_localId;
            ((HashMap) x0.f234700m).remove(Long.valueOf(j16));
            int i16 = this.f234712f;
            int i17 = this.f234711e;
            if ((i17 == 0 && i16 == 0) || i16 == -400) {
                ((HashSet) x0.f234702o).add(Long.valueOf(j16));
            }
            int i18 = -1;
            if (i17 != 0 && i16 != -400) {
                x0Var.f234704e--;
            }
            HashMap map = (HashMap) x0.f234701n;
            Integer numValueOf = Integer.valueOf(x8.j1((Integer) map.get(Long.valueOf(j16)), 0));
            if (i17 != 1 && i17 != 0) {
                numValueOf = Integer.valueOf(numValueOf.intValue() - 1);
                map.put(Long.valueOf(d2Var.field_localId), numValueOf);
            }
            if (numValueOf.intValue() <= 0) {
                Map map2 = f2.f387329a;
                if (i16 == -401) {
                    i18 = -4;
                } else if (i17 == 4) {
                    i18 = -2;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10659, 0, Integer.valueOf(d2Var.field_type), Integer.valueOf(i18), Long.valueOf(o1.K(d2Var)), Long.valueOf(f2.a(d2Var.field_localId)));
                map.remove(Long.valueOf(j16));
                m2.e("MicroMsg.Fav.FavSendService", "achieved retry limit, set error, localId:%d", Long.valueOf(j16));
                if (d2Var.field_itemStatus == 12) {
                    ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(14, d2Var.field_localId);
                }
                if (d2Var.field_itemStatus == 9) {
                    ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(11, d2Var.field_localId);
                }
            }
            if (x0Var.f234704e <= 0) {
                m2.j("MicroMsg.Fav.FavSendService", "klem stopFlag <= 0 , Stop Service", null);
                x0Var.b();
            } else {
                if (x0.a(x0Var)) {
                    return;
                }
                ((zz1.a0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).ob()).R3(5, 2, new x0$$a());
            }
        }
    }

    public String toString() {
        return super.toString() + "|onSceneEnd";
    }
}
