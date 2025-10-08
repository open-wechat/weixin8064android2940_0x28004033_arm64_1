package xg3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public class q0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final HashMap f423506d;

    /* renamed from: e */
    public final HashMap f423507e;

    /* renamed from: f */
    public final HashMap f423508f;

    /* renamed from: g */
    public int f423509g;

    public q0() {
        new HashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        new HashMap();
        this.f423506d = new HashMap();
        this.f423507e = new HashMap();
        this.f423508f = new HashMap();
        this.f423509g = 0;
        new ArrayList();
        new HashMap();
        rg0.j1.n().f345592b.a(483, this);
        rg0.j1.n().f345592b.a(484, this);
        rg0.j1.n().f345592b.a(485, this);
    }

    public final ArrayList a(HashMap map) {
        ArrayList arrayList = new ArrayList();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((Long) it.next());
        }
        return arrayList;
    }

    public final void b(d0 d0Var) {
        HashMap map;
        int i16 = this.f423509g + 1;
        this.f423509g = i16;
        m2.j("MicroMsg.ShareModeMailAppService", "processCheckImgStatusSceneEnd, checkTimes: %d", Integer.valueOf(i16));
        Iterator it = ((d) d0Var.f423421e.f66621b.f66604a).f423419e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.f423506d;
            if (!zHasNext) {
                break;
            }
            g gVar = (g) it.next();
            long j16 = gVar.f423439d;
            int i17 = gVar.f423441f;
            if (map.containsKey(Long.valueOf(j16))) {
                m2.j("MicroMsg.ShareModeMailAppService", "msgSvrId: %d, status: %d", Long.valueOf(j16), Integer.valueOf(i17));
                if (i17 == 0) {
                    map.remove(Long.valueOf(j16));
                    if (gVar.f423440e != null) {
                        m2.j("MicroMsg.ShareModeMailAppService", "msgSvrId: %d, attachId: %s", Long.valueOf(j16), gVar.f423440e);
                        this.f423507e.put(Long.valueOf(j16), gVar.f423440e);
                        this.f423508f.put(gVar.f423440e, Integer.valueOf(gVar.f423442g));
                    }
                } else {
                    map.put(Long.valueOf(j16), Integer.valueOf(i17));
                }
            }
        }
        if (map.isEmpty()) {
            m2.j("MicroMsg.ShareModeMailAppService", "all image is in server", null);
        } else {
            if (this.f423509g >= 3) {
                a(map);
                throw null;
            }
            m2.j("MicroMsg.ShareModeMailAppService", "checkTime small than limit, doScene again", null);
            rg0.j1.n().f345592b.g(new d0(a(map)));
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.ShareModeMailAppService", "onSceneEnd, errType: %d, errCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.ShareModeMailAppService", "errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
            if (n1Var.getType() == 483) {
                b((d0) n1Var);
                return;
            }
            return;
        }
        if (n1Var.getType() == 483) {
            b((d0) n1Var);
        } else if (n1Var.getType() == 484) {
            s.e.a(n1Var);
        } else if (n1Var.getType() == 485) {
            s.e.a(n1Var);
        }
    }
}
