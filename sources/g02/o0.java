package g02;

import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wxmm.v2helper;
import java.util.HashMap;
import java.util.Map;
import rg0.j1;
import vz1.d2;
import vz1.f2;
import vz1.g4;
import vz1.m4;
import vz1.y1;

/* loaded from: classes13.dex */
public class o0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final Map f234650d = new HashMap();

    public o0() {
        j1.d().a(v2helper.EMethodSetAgcRxOn, this);
        j1.d().a(401, this);
    }

    public static void a(o0 o0Var, n0 n0Var, boolean z16) {
        int i16;
        o0Var.getClass();
        int i17 = n0Var.f234644d - 1;
        n0Var.f234644d = i17;
        if (i17 < 0) {
            if (SystemClock.elapsedRealtime() - n0Var.f234643c < 7200000) {
                m2.j("MicroMsg.Fav.FavEditService", "try mod item fail time limit, favid %d, localId %d, edit type %d", Integer.valueOf(n0Var.f234642b), Long.valueOf(n0Var.f234641a.field_localId), Integer.valueOf(n0Var.f234641a.field_type));
                return;
            } else {
                n0Var.f234643c = SystemClock.elapsedRealtime();
                n0Var.f234644d = 3;
            }
        }
        int i18 = n0Var.f234642b;
        if (i18 <= 0) {
            d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(n0Var.f234641a.field_localId);
            if (d2VarV == null || (i16 = d2VarV.field_id) <= 0) {
                m2.s("MicroMsg.Fav.FavEditService", "want to start mod item, but favid is invalid, local id %d", Long.valueOf(n0Var.f234641a.field_localId));
                return;
            } else {
                n0Var.f234642b = i16;
                m2.j("MicroMsg.Fav.FavEditService", "want mod item, find id %d by local id %d", Integer.valueOf(i16), Long.valueOf(n0Var.f234641a.field_localId));
            }
        } else if (!z16) {
            m2.s("MicroMsg.Fav.FavEditService", "want to mod item, favid %d, it is running, but not enforce, return", Integer.valueOf(i18));
            return;
        }
        m2.j("MicroMsg.Fav.FavEditService", "try mod item, enforce %B, favid %d, edit type %d", Boolean.valueOf(z16), Integer.valueOf(n0Var.f234642b), Integer.valueOf(n0Var.f234641a.field_type));
        j1.d().g(new m4(n0Var.f234642b, n0Var.f234641a));
    }

    public static String b(long j16, int i16) {
        return j16 + "&&" + i16;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var == null) {
            return;
        }
        m2.j("MicroMsg.Fav.FavEditService", "on edit service scene end, errType=%d errCode=%d, %s, scene type %d", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        if (n1Var.getType() == 401) {
            m2.j("MicroMsg.Fav.FavEditService", "on add fav item scene end, try mod item", null);
            j1.e().j(new l0(this));
            return;
        }
        m4 m4Var = (m4) n1Var;
        if (m4Var.f387392g != 0) {
            Map map = this.f234650d;
            y1 y1Var = m4Var.f387393h;
            if (i16 == 0 && i17 == 0) {
                String strB = b(y1Var == null ? -1L : y1Var.field_localId, y1Var == null ? -1 : y1Var.field_type);
                m2.j("MicroMsg.Fav.FavEditService", "clear job, key %s", strB);
                ((HashMap) map).remove(strB);
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Sa().F0(y1Var == null ? -1L : y1Var.field_localId, y1Var != null ? y1Var.field_type : -1);
                d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(y1Var != null ? y1Var.field_localId : -1L);
                if (d2VarV != null) {
                    f2.e(d2VarV.field_id, d2VarV.field_tagProto.f402530e.size(), y1Var == null ? 1 : y1Var.field_scene);
                    return;
                }
                return;
            }
            long j16 = y1Var != null ? y1Var.field_localId : -1L;
            int i18 = y1Var != null ? y1Var.field_type : -1;
            String strB2 = b(j16, i18);
            m2.j("MicroMsg.Fav.FavEditService", "retry job, key %s", strB2);
            n0 n0Var = (n0) ((HashMap) map).get(strB2);
            if (n0Var == null) {
                m2.s("MicroMsg.Fav.FavEditService", "want to retry mod item, localid %d, type %d", Long.valueOf(j16), Integer.valueOf(i18));
            } else {
                j1.e().k(new m0(this, n0Var), 3000L);
            }
        }
    }
}
