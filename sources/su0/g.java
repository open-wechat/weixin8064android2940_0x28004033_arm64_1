package su0;

import android.database.Cursor;
import android.util.Pair;
import android.util.SparseArray;
import bv4.n0;
import com.tencent.mm.app.f7;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import dv0.b1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.w1;
import nt0.y7;
import nt0.z7;
import rd5.t0;
import rg0.j1;
import vr.v1;
import wq4.m43;
import wq4.oh5;

/* loaded from: classes7.dex */
public final class g implements z7 {

    /* renamed from: a */
    public boolean f358981a = false;

    /* renamed from: b */
    public final rj.j f358982b = new mn0.i(200);

    /* renamed from: c */
    public final Map f358983c = new HashMap();

    /* renamed from: d */
    public final List f358984d = new ArrayList(512);

    /* renamed from: e */
    public final List f358985e = new ArrayList(512);

    /* renamed from: f */
    public long f358986f = 0;

    /* renamed from: g */
    public long f358987g = 0;

    /* renamed from: h */
    public final e4 f358988h = new e4(j1.e().a(), new d4() { // from class: su0.g$$b
        /* JADX WARN: Removed duplicated region for block: B:27:0x0094 A[Catch: all -> 0x01b3, TryCatch #0 {, blocks: (B:4:0x0006, B:6:0x0021, B:9:0x002c, B:11:0x0037, B:13:0x0042, B:14:0x0054, B:16:0x0058, B:19:0x0073, B:21:0x007d, B:23:0x008a, B:25:0x008e, B:31:0x00a9, B:33:0x00ad, B:36:0x00b5, B:37:0x00c9, B:39:0x00cf, B:41:0x00df, B:42:0x00e2, B:44:0x00e8, B:45:0x00ec, B:47:0x00f2, B:49:0x00fe, B:50:0x011c, B:52:0x0122, B:54:0x0135, B:56:0x013b, B:57:0x0147, B:58:0x0177, B:61:0x019d, B:65:0x01a8, B:27:0x0094, B:29:0x009e), top: B:71:0x0006 }] */
        @Override // com.tencent.mm.sdk.platformtools.d4
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean onTimerExpired() {
            /*
                Method dump skipped, instructions count: 438
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: su0.g$$b.onTimerExpired():boolean");
        }
    }, false);

    /* renamed from: i */
    public final e4 f358989i = new e4(j1.e().a(), (d4) new n(this), true);

    public static Object m(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    @Override // nt0.z7
    public void a(String str, String str2, y7 y7Var) {
        StringBuilder sb6 = new StringBuilder("dkverify getNow :");
        sb6.append(str);
        sb6.append(" chatroom: ");
        sb6.append(str2);
        sb6.append(" stack:");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.GetContactService", sb6.toString(), null);
        if (j(str, str2)) {
            h(str, y7Var);
            this.f358988h.c(0L, 0L);
        }
    }

    @Override // nt0.z7
    public void b(String str, int i16, y7 y7Var) {
        StringBuilder sb6 = new StringBuilder("dkverify getNow :");
        sb6.append(str);
        sb6.append(" scene: ");
        sb6.append(i16);
        sb6.append(" stack:");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.GetContactService", sb6.toString(), null);
        if (i(str, i16, null)) {
            h(str, y7Var);
            this.f358988h.c(0L, 0L);
        }
    }

    @Override // nt0.z7
    public void c() {
        ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).getClass();
        m2.j("MicroMsg.GetContactService", "[checkPendingGetContact] %s", Boolean.valueOf(b1.b()));
        this.f358988h.c(500L, 500L);
        if (j1.u().d().q(92, 0) != 1) {
            return;
        }
        ((t0) t0.f344539d).j(new g$$a(), 1000L);
    }

    @Override // nt0.z7
    public void d(String str) {
        j1.e().j(new h(this, str));
    }

    @Override // nt0.z7
    public void e(String str) {
        synchronized (this) {
            ((HashMap) this.f358983c).remove(str);
        }
    }

    @Override // nt0.z7
    public void f(String str, String str2) {
        StringBuilder sb6 = new StringBuilder("dkverify add Contact :");
        sb6.append(str);
        sb6.append(" chatroom: ");
        sb6.append(str2);
        sb6.append(" stack:");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.GetContactService", sb6.toString(), null);
        if (j(str, str2)) {
            this.f358988h.c(500L, 500L);
        }
    }

    @Override // nt0.z7
    public void g(String str, int i16, String str2) {
        if (i(str, i16, str2)) {
            this.f358988h.c(500L, 500L);
        }
    }

    public final void h(String str, y7 y7Var) {
        if (y7Var == null) {
            Object[] objArr = new Object[1];
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            m2.j("MicroMsg.GetContactService", "addGetContactCallBack %s, addGetContactCallBack is null", objArr);
            return;
        }
        synchronized (this) {
            LinkedList linkedList = (LinkedList) ((HashMap) this.f358983c).get(str);
            if (linkedList == null) {
                Map map = this.f358983c;
                LinkedList linkedList2 = new LinkedList();
                ((HashMap) map).put(str, linkedList2);
                linkedList = linkedList2;
            }
            if (linkedList.contains(y7Var)) {
                return;
            }
            linkedList.add(y7Var);
        }
    }

    public final boolean i(String str, int i16, String str2) {
        if (x8.K0(str)) {
            return false;
        }
        String strS = w1.s();
        String strD = w1.d();
        if (!str.equals(strS) && !str.equals(strD)) {
            e eVar = new e();
            eVar.f358970a = str;
            if (str2 == null) {
                str2 = "";
            }
            eVar.f358977h = str2;
            eVar.f358975f = x8.q1(Integer.valueOf(i16));
            eVar.f358971b = System.currentTimeMillis();
            return p.da().q0(eVar);
        }
        m2.j("MicroMsg.GetContactService", "addToStg username: " + str + " equal to user: " + strS + " alias: " + strD + " ret", null);
        return false;
    }

    public final boolean j(String str, String str2) {
        if (x8.K0(str)) {
            return false;
        }
        String strS = w1.s();
        String strD = w1.d();
        if (!str.equals(strS) && !str.equals(strD)) {
            e eVar = new e();
            eVar.f358970a = str;
            if (str2 == null) {
                str2 = "";
            }
            eVar.f358976g = str2;
            eVar.f358971b = System.currentTimeMillis();
            return p.da().q0(eVar);
        }
        m2.j("MicroMsg.GetContactService", "addToStg username: " + str + " equal to user: " + strS + " alias: " + strD + " ret", null);
        return false;
    }

    public final void k(String str, boolean z16) {
        x3.h(new i(this, str, z16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l() {
        List list;
        int i16;
        List linkedList;
        f fVarDa = p.da();
        long j16 = this.f358986f;
        fVarDa.getClass();
        int i17 = 0;
        Cursor cursorA = fVarDa.f358980d.a("select getcontactinfov2.username,getcontactinfov2.inserttime,getcontactinfov2.type,getcontactinfov2.lastgettime,getcontactinfov2.reserved1,getcontactinfov2.reserved2,getcontactinfov2.reserved3,getcontactinfov2.reserved4 from getcontactinfov2 where inserttime> ?  order by inserttime asc limit ?", new String[]{String.valueOf(j16), String.valueOf(80)}, 0);
        if (cursorA == null) {
            return;
        }
        int count = cursorA.getCount();
        m2.j("MicroMsg.GetContactService", "getFromDb count:%d", Integer.valueOf(count));
        if (count <= 0) {
            cursorA.close();
            return;
        }
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        LinkedList linkedList4 = new LinkedList();
        SparseArray sparseArray = new SparseArray();
        LinkedList linkedList5 = new LinkedList();
        while (true) {
            boolean zMoveToNext = cursorA.moveToNext();
            list = this.f358984d;
            if (!zMoveToNext) {
                break;
            }
            String string = cursorA.getString(i17);
            long j17 = cursorA.getLong(1);
            cursorA.getInt(2);
            cursorA.getInt(3);
            cursorA.getInt(4);
            int i18 = cursorA.getInt(5);
            String string2 = cursorA.getString(6);
            String string3 = cursorA.getString(7);
            if (string == null) {
                string = "";
            }
            Cursor cursor = cursorA;
            m2.j("MicroMsg.GetContactService", "getFromDb usr = " + string, null);
            if (string2 == null) {
                string2 = "";
            }
            int iQ1 = x8.q1(Integer.valueOf(i18));
            if (string3 == null) {
                string3 = "";
            }
            this.f358986f = j17;
            String str = string + "#" + string2;
            rj.j jVar = this.f358982b;
            int iJ1 = x8.j1((Integer) ((on0.f) jVar).i(str), 0);
            if (iJ1 < 3) {
                ((on0.f) jVar).j(str, Integer.valueOf(iJ1 + 1));
                if (d3.h4(string)) {
                    m43 m43Var = new m43();
                    oh5 oh5Var = new oh5();
                    oh5Var.f406577d = string;
                    oh5Var.f406578e = true;
                    linkedList2.add(oh5Var);
                    oh5 oh5Var2 = new oh5();
                    oh5Var2.f406577d = string2;
                    oh5Var2.f406578e = true;
                    linkedList3.add(oh5Var2);
                    m43Var.f404644e = linkedList2;
                    m43Var.f404648i = linkedList3;
                    ((ArrayList) list).add(m43Var);
                    linkedList2 = new LinkedList();
                    linkedList3 = new LinkedList();
                    m2.j("MicroMsg.GetContactService", "getFromDb this is openRoom now reqlist size:%d , this req usr count:%d usr %s", Integer.valueOf(((ArrayList) list).size()), Integer.valueOf(m43Var.f404644e.size()), string);
                } else if (d3.d4(string)) {
                    m43 m43Var2 = new m43();
                    oh5 oh5Var3 = new oh5();
                    oh5Var3.f406577d = string;
                    oh5Var3.f406578e = true;
                    linkedList2.add(oh5Var3);
                    oh5 oh5Var4 = new oh5();
                    oh5Var4.f406577d = string2;
                    oh5Var4.f406578e = true;
                    linkedList3.add(oh5Var4);
                    m43Var2.f404644e = linkedList2;
                    m43Var2.f404648i = linkedList3;
                    ((ArrayList) list).add(m43Var2);
                    linkedList2 = new LinkedList();
                    linkedList3 = new LinkedList();
                    m2.j("MicroMsg.GetContactService", "getFromDb this is isOpenIM now reqlist size:%d , this req usr count:%d usr %s", Integer.valueOf(((ArrayList) list).size()), Integer.valueOf(m43Var2.f404644e.size()), string);
                } else if (iQ1 == 1) {
                    oh5 oh5Var5 = new oh5();
                    oh5Var5.f406577d = string;
                    oh5Var5.f406578e = true;
                    oh5 oh5Var6 = new oh5();
                    oh5Var6.f406577d = string3;
                    oh5Var6.f406578e = true;
                    linkedList4.add(new Pair(oh5Var5, oh5Var6));
                    m2.j("MicroMsg.GetContactService", "getFromDb add user:%s scene:%s ticket:%s", string, Integer.valueOf(iQ1), string3);
                } else if (iQ1 != 0) {
                    if (sparseArray.indexOfKey(iQ1) < 0) {
                        linkedList = new LinkedList();
                        sparseArray.put(iQ1, linkedList);
                    } else {
                        linkedList = (List) sparseArray.get(iQ1);
                    }
                    linkedList.add(string);
                } else {
                    oh5 oh5Var7 = new oh5();
                    oh5Var7.f406577d = string;
                    oh5Var7.f406578e = true;
                    linkedList2.add(oh5Var7);
                    oh5 oh5Var8 = new oh5();
                    oh5Var8.f406577d = string2;
                    oh5Var8.f406578e = true;
                    linkedList3.add(oh5Var8);
                    m2.j("MicroMsg.GetContactService", "getFromDb add user:%s getScene:%s room:%s", string, Integer.valueOf(iQ1), string2);
                }
                i16 = 0;
            } else {
                linkedList5.add(string);
                i16 = 0;
                k(string, false);
            }
            if (linkedList2.size() >= 20 || cursor.isLast()) {
                m43 m43Var3 = new m43();
                m43Var3.f404644e = linkedList2;
                m43Var3.f404643d = linkedList2.size();
                m43Var3.f404648i = linkedList3;
                m43Var3.f404647h = linkedList3.size();
                ((ArrayList) list).add(m43Var3);
                linkedList2 = new LinkedList();
                linkedList3 = new LinkedList();
                m2.j("MicroMsg.GetContactService", "getFromDb now reqlist size:%d , this req usr count:%d getScene=%s", Integer.valueOf(((ArrayList) list).size()), Integer.valueOf(m43Var3.f404644e.size()), Integer.valueOf(iQ1));
            }
            i17 = i16;
            cursorA = cursor;
        }
        int i19 = i17;
        cursorA.close();
        for (int i26 = i19; i26 < sparseArray.size(); i26++) {
            m43 m43Var4 = new m43();
            int iKeyAt = sparseArray.keyAt(i26);
            List<String> list2 = (List) sparseArray.valueAt(i26);
            ArrayList arrayList = new ArrayList(list2.size() + 2);
            for (String str2 : list2) {
                oh5 oh5Var9 = new oh5();
                oh5Var9.f406577d = str2;
                oh5Var9.f406578e = true;
                arrayList.add(oh5Var9);
            }
            m43Var4.f404644e.addAll(arrayList);
            m43Var4.f404643d = m43Var4.f404644e.size();
            m43Var4.f404649m = iKeyAt;
            ArrayList arrayList2 = (ArrayList) list;
            arrayList2.add(m43Var4);
            m2.j("MicroMsg.GetContactService", "[buildSceneReqList] scene=%s count=%s req size=%s", Integer.valueOf(m43Var4.f404649m), Integer.valueOf(m43Var4.f404643d), Integer.valueOf(arrayList2.size()));
        }
        sparseArray.clear();
        Iterator it = linkedList4.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            m43 m43Var5 = new m43();
            LinkedList linkedList6 = new LinkedList();
            linkedList6.add(pair.first);
            m43Var5.f404644e = linkedList6;
            m43Var5.f404643d = linkedList6.size();
            m43Var5.f404649m = 1;
            m43Var5.f404650n = (oh5) pair.second;
            ((ArrayList) list).add(m43Var5);
        }
        linkedList4.clear();
        for (int i27 = i19; i27 < linkedList5.size(); i27++) {
            String str3 = (String) linkedList5.get(i27);
            boolean zE4 = d3.E4(str3);
            m2.s("MicroMsg.GetContactService", "getFromDb try getContact Too much room usr:%s; remove from table:%s ", str3, Boolean.valueOf(zE4));
            if (zE4) {
                p.da().e0(str3);
            }
            int iEndsWith = (str3 == null || str3.length() <= 0) ? i19 : str3.endsWith("@qy_u");
            m2.s("MicroMsg.GetContactService", "getFromDb try getContact Too much biz usr:%s; remove from table:%s ", str3, Boolean.valueOf(zE4));
            if (iEndsWith != 0) {
                p.da().e0(str3);
                ql3.f.INSTANCE.idkeyStat(832L, 3L, 1L, false);
            }
        }
    }
}
