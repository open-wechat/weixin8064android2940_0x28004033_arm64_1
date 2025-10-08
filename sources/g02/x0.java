package g02;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import rg0.j1;
import vz1.d2;
import vz1.g4;
import vz1.i4;
import vz1.s1;
import vz1.y3;

/* loaded from: classes13.dex */
public class x0 implements com.tencent.mm.modelbase.u0, y3 {

    /* renamed from: m */
    public static final Map f234700m = new HashMap();

    /* renamed from: n */
    public static final Map f234701n = new HashMap();

    /* renamed from: o */
    public static final Set f234702o = new HashSet();

    /* renamed from: d */
    public boolean f234703d = false;

    /* renamed from: e */
    public int f234704e = 0;

    /* renamed from: f */
    public long f234705f = 0;

    /* renamed from: g */
    public boolean f234706g = false;

    /* renamed from: h */
    public final Queue f234707h = new LinkedList();

    /* renamed from: i */
    public final e4 f234708i = new e4(j1.e().a(), (d4) new a1(this), false);

    public x0() {
        j1.d().a(401, this);
    }

    public static boolean a(x0 x0Var) {
        d2 d2Var;
        List listU7;
        Map map;
        boolean z16;
        x0Var.getClass();
        m2.j("MicroMsg.Fav.FavSendService", "tryStartNetscene", null);
        x0Var.f234705f = System.currentTimeMillis();
        boolean z17 = x0Var.f234706g;
        Queue queue = x0Var.f234707h;
        if (!z17) {
            LinkedList linkedList = (LinkedList) queue;
            if (linkedList.size() == 0 && (listU7 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().u7()) != null && listU7.size() != 0) {
                Iterator it = listU7.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    map = f234700m;
                    if (!zHasNext) {
                        break;
                    }
                    d2 d2Var2 = (d2) it.next();
                    Iterator it5 = p02.a.a(d2Var2.field_localId).iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z16 = true;
                            break;
                        }
                        s1 s1Var = (s1) it5.next();
                        if (s1Var.field_type == 0 && s1Var.field_status != 3) {
                            m2.j("MicroMsg.Fav.FavSendService", "cdnInfo is not upload end %s", s1Var.field_dataId);
                            z16 = false;
                            break;
                        }
                    }
                    if (!z16) {
                        m2.j("MicroMsg.Fav.FavSendService", "cdn info is not upload end", null);
                    } else if (((HashSet) f234702o).contains(Long.valueOf(d2Var2.field_localId))) {
                        m2.j("MicroMsg.Fav.FavSendService", "info has existed, id %d, localId %d, sourceType %d, sourceId %s", Integer.valueOf(d2Var2.field_id), Long.valueOf(d2Var2.field_localId), Integer.valueOf(d2Var2.field_sourceType), d2Var2.field_sourceId);
                    } else {
                        HashMap map2 = (HashMap) map;
                        if (map2.containsKey(Long.valueOf(d2Var2.field_localId))) {
                            m2.j("MicroMsg.Fav.FavSendService", "File is Already running:" + d2Var2.field_localId, null);
                        } else {
                            HashMap map3 = (HashMap) f234701n;
                            if (!map3.containsKey(Long.valueOf(d2Var2.field_localId))) {
                                map3.put(Long.valueOf(d2Var2.field_localId), 3);
                            }
                            linkedList.add(d2Var2);
                            map2.put(Long.valueOf(d2Var2.field_localId), null);
                        }
                    }
                }
                m2.j("MicroMsg.Fav.FavSendService", "klem GetNeedRun procing:" + ((HashMap) map).size() + ",send:" + linkedList.size() + "]", null);
                linkedList.size();
            }
        }
        if (x0Var.f234706g || ((LinkedList) queue).size() > 0) {
            LinkedList linkedList2 = (LinkedList) queue;
            m2.j("MicroMsg.Fav.FavSendService", "Has Data, start service %d", Integer.valueOf(linkedList2.size()));
            if (!x0Var.f234706g && linkedList2.size() > 0 && (d2Var = (d2) linkedList2.poll()) != null && d2Var.field_localId > 0) {
                x0Var.f234706g = true;
                j1.d().g(new i4(d2Var));
                return true;
            }
        } else {
            x0Var.b();
            m2.j("MicroMsg.Fav.FavSendService", "klem No Data Any More , Stop Service", null);
        }
        return false;
    }

    public final void b() {
        m2.j("MicroMsg.Fav.FavSendService", "on finish", null);
        ((LinkedList) this.f234707h).clear();
        ((HashMap) f234700m).clear();
        this.f234703d = false;
        this.f234706g = false;
        ((HashMap) f234701n).clear();
    }

    public void c() {
        if (m2.k()) {
            boolean z16 = x8.f182599a;
            c4.b(true);
        }
        j1.e().j(new z0(this));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.Fav.FavSendService", "on scene end, errType %d, errCode %d", Integer.valueOf(i16), Integer.valueOf(i17));
        j1.e().j(new y0(this, n1Var, i16, i17));
    }
}
