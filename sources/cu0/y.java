package cu0;

import bu0.d2;
import bu0.x2;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.media.i2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import rd5.t0;
import rg0.j1;
import wq4.hm;
import wq4.ji;
import wq4.jw2;
import wq4.li;
import wq4.ri;

/* loaded from: classes7.dex */
public class y implements u0 {

    /* renamed from: d */
    public final HashSet f206101d = new HashSet();

    /* renamed from: e */
    public final HashSet f206102e = new HashSet();

    /* renamed from: f */
    public final Object f206103f = new Object();

    /* renamed from: g */
    public final rj.j f206104g = new rj.l(64);

    /* renamed from: h */
    public final HashSet f206105h = new HashSet();

    /* renamed from: i */
    public final HashSet f206106i = new HashSet();

    /* renamed from: m */
    public final Object f206107m = new Object();

    /* renamed from: n */
    public final rj.j f206108n = new rj.l(64);

    public y() {
        j1.n().f345592b.a(1352, this);
        j1.n().f345592b.a(1365, this);
        j1.n().f345592b.a(k61.b.CTRL_INDEX, this);
        j1.n().f345592b.a(1354, this);
        j1.n().f345592b.a(1357, this);
        j1.n().f345592b.a(x31.e.CTRL_INDEX, this);
        j1.n().f345592b.a(1355, this);
        j1.n().f345592b.a(1358, this);
        j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.finder.c.CTRL_INDEX, this);
        j1.n().f345592b.a(1361, this);
        j1.n().f345592b.a(i2.CTRL_INDEX, this);
        j1.n().f345592b.a(z41.u.CTRL_INDEX, this);
    }

    public void a(LinkedList linkedList, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.f206103f) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                x xVar = new x(str, str2);
                if (!this.f206102e.contains(xVar)) {
                    this.f206101d.add(xVar);
                    ((u2) this.f206104g).put(str2, new Long(jCurrentTimeMillis));
                }
            }
            c();
        }
    }

    public void b(LinkedList linkedList, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.f206107m) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                x xVar = new x(str, str2);
                if (this.f206106i.contains(xVar)) {
                    return;
                }
                this.f206105h.add(xVar);
                ((u2) this.f206108n).put(str2, new Long(jCurrentTimeMillis));
            }
            d();
        }
    }

    public final void c() {
        LinkedList linkedList = new LinkedList();
        synchronized (this.f206103f) {
            if (this.f206102e.isEmpty()) {
                if (this.f206101d.isEmpty()) {
                    return;
                }
                Iterator it = this.f206101d.iterator();
                while (it.hasNext()) {
                    x xVar = (x) it.next();
                    li liVar = new li();
                    liVar.f404077d = xVar.f206099a;
                    liVar.f404078e = xVar.f206100b;
                    linkedList.add(liVar);
                }
                if (linkedList.isEmpty()) {
                    return;
                }
                this.f206102e.addAll(this.f206101d);
                this.f206101d.clear();
                j1.n().f345592b.g(new i0(linkedList));
            }
        }
    }

    public final void d() {
        LinkedList linkedList = new LinkedList();
        synchronized (this.f206107m) {
            if (this.f206106i.isEmpty()) {
                if (this.f206105h.isEmpty()) {
                    return;
                }
                HashMap map = new HashMap();
                Iterator it = this.f206105h.iterator();
                while (it.hasNext()) {
                    x xVar = (x) it.next();
                    LinkedList linkedList2 = (LinkedList) map.get(xVar.f206099a);
                    if (linkedList2 == null) {
                        linkedList2 = new LinkedList();
                        map.put(xVar.f206099a, linkedList2);
                    }
                    linkedList2.add(xVar.f206100b);
                }
                for (String str : map.keySet()) {
                    LinkedList linkedList3 = (LinkedList) map.get(str);
                    if (linkedList3 != null && !linkedList3.isEmpty()) {
                        hm hmVar = new hm();
                        hmVar.f400894d = str;
                        hmVar.f400895e = linkedList3;
                        linkedList.add(hmVar);
                    }
                }
                this.f206106i.addAll(this.f206105h);
                this.f206105h.clear();
                j1.n().f345592b.g(new k0(linkedList, null));
            }
        }
    }

    public g0 e(String str, jw2 jw2Var, d2 d2Var) {
        g0 g0Var = new g0(str, jw2Var, d2Var);
        j1.n().f345592b.g(g0Var);
        return g0Var;
    }

    public void f(String str, String str2, int i16) {
        Long l16 = (Long) ((rj.l) this.f206104g).get(str);
        if (l16 == null || l16.longValue() + i16 < System.currentTimeMillis()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this.f206103f) {
                x xVar = new x(str2, str);
                if (!this.f206102e.contains(xVar)) {
                    this.f206101d.add(xVar);
                    ((u2) this.f206104g).put(str, new Long(jCurrentTimeMillis));
                    c();
                }
            }
        }
    }

    public void finalize() throws Throwable {
        j1.n().f345592b.s(1352, this);
        j1.n().f345592b.s(1365, this);
        j1.n().f345592b.s(k61.b.CTRL_INDEX, this);
        j1.n().f345592b.s(1354, this);
        j1.n().f345592b.s(1357, this);
        j1.n().f345592b.s(x31.e.CTRL_INDEX, this);
        j1.n().f345592b.s(1355, this);
        j1.n().f345592b.s(1358, this);
        j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.finder.c.CTRL_INDEX, this);
        j1.n().f345592b.s(1361, this);
        j1.n().f345592b.s(i2.CTRL_INDEX, this);
        j1.n().f345592b.s(z41.u.CTRL_INDEX, this);
        super.finalize();
    }

    public void g(String str, String str2, int i16) {
        Long l16 = (Long) ((rj.l) this.f206108n).get(str);
        if (l16 == null || l16.longValue() + i16 < System.currentTimeMillis()) {
            j(str, str2);
        }
    }

    public void h(String str, d2 d2Var) {
        j1.n().f345592b.g(new j0(str, d2Var));
    }

    public void i(String str, String str2, d2 d2Var) {
        if (d2Var == null) {
            return;
        }
        a0 a0VarD = r.d(str2);
        if (a0VarD == null || a0VarD.field_userId.equals(str)) {
            h(str2, d2Var);
            return;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        hm hmVar = new hm();
        hmVar.f400894d = str2;
        hmVar.f400895e = linkedList;
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(hmVar);
        j1.n().f345592b.g(new k0(linkedList2, d2Var));
    }

    public void j(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.f206107m) {
            x xVar = new x(str2, str);
            if (this.f206106i.contains(xVar)) {
                return;
            }
            this.f206105h.add(xVar);
            ((u2) this.f206108n).put(str, new Long(jCurrentTimeMillis));
            d();
        }
    }

    public boolean k(jw2 jw2Var, String str, boolean z16) {
        if (jw2Var == null || jw2Var.f402720d == null || x8.K0(str)) {
            m2.s("MicroMsg.BizChatNetworkMgr", "fullBizChat or fullBizChat.chat or brandUserName == null", null);
            return false;
        }
        if (jw2Var.f402721e == null) {
            m2.s("MicroMsg.BizChatNetworkMgr", "members==null", null);
            return false;
        }
        ((t0) t0.f344539d).h(new w(this, jw2Var, str, z16), "Thread-internalHandleFullBizChatInfo");
        return true;
    }

    public boolean l(ri riVar, String str) {
        if (x8.K0(str) || x8.K0(riVar.f409062d)) {
            return false;
        }
        a0 a0Var = new a0();
        a0Var.field_userId = riVar.f409062d;
        a0Var.field_userName = riVar.f409063e;
        a0Var.field_brandUserName = str;
        a0Var.field_headImageUrl = riVar.f409065g;
        a0Var.field_profileUrl = riVar.f409066h;
        a0Var.field_UserVersion = riVar.f409064f;
        a0Var.field_addMemberUrl = riVar.f409068m;
        if (!x2.Ba().R0(a0Var)) {
            x2.Ba().insert(a0Var);
        }
        h hVar = new h();
        hVar.field_bizChatServId = a0Var.field_userId;
        hVar.field_brandUserName = a0Var.field_brandUserName;
        hVar.field_chatName = a0Var.field_userName;
        hVar.field_chatType = 1;
        return r.m(hVar) != null;
    }

    public p0 m(String str, ji jiVar, d2 d2Var) {
        p0 p0Var = new p0(str, jiVar, d2Var);
        j1.n().f345592b.g(p0Var);
        return p0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:810:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:946:0x0712  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r11, int r12, java.lang.String r13, com.tencent.mm.modelbase.n1 r14) {
        /*
            Method dump skipped, instructions count: 1838
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cu0.y.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
