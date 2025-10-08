package com.tencent.mm.pluginsdk.model.app;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import wq4.nh5;
import wq4.u7;
import wq4.v7;

/* loaded from: classes9.dex */
public class y implements f3, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final Map f178914d;

    /* renamed from: e */
    public final List f178915e;

    /* renamed from: f */
    public final List f178916f;

    /* renamed from: g */
    public volatile boolean f178917g = false;

    /* renamed from: h */
    public final com.tencent.mm.sdk.platformtools.e4 f178918h;

    public y() {
        this.f178914d = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new x(this), false);
        this.f178918h = e4Var;
        new ArrayList();
        new ArrayList();
        this.f178914d = new HashMap();
        this.f178915e = new Vector();
        this.f178916f = new ArrayList();
        e4Var.c(600000L, 600000L);
        f fVarFa = qd3.p.fa();
        fVarFa.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new g(fVarFa, 7, this));
    }

    @Override // com.tencent.mm.pluginsdk.model.app.f3
    public void a(int i16, int i17, String str, p3 p3Var) {
        if (p3Var.b() != 7) {
            return;
        }
        synchronized (this) {
            List list = this.f178916f;
            if (list != null && !((ArrayList) list).isEmpty()) {
                ((Vector) this.f178915e).removeAll(this.f178916f);
                ((ArrayList) this.f178916f).clear();
            }
        }
        this.f178917g = false;
        g();
    }

    public final synchronized void b(String str) {
        if (x8.K0(str) || ((Vector) this.f178915e).contains(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoService", "should not add this appid:[%s], it is already runing", str);
        } else if (!e(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoService", "this app has reach the max retry count, appid is %s", str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoService", "add appid:[%s]", str);
            ((Vector) this.f178915e).add(str);
        }
    }

    public void c(LinkedList linkedList) {
        if (linkedList == null || linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoService", "batch push appinfo err: null or nil applist", null);
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            b((String) it.next());
        }
        g();
    }

    public m d(String str, long j16) {
        if (str != null && str.length() != 0) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            r3 r3Var = new r3(linkedList);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new u7();
            lVar.f66575b = new v7();
            lVar.f66576c = "/cgi-bin/micromsg-bin/appcenter";
            lVar.f66577d = 452;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            u7 u7Var = (u7) oVarA.f66620a.f66594a;
            byte[] bArrC = r3Var.c();
            if (bArrC != null) {
                nh5 nh5Var = new nh5();
                nh5Var.d(bArrC);
                u7Var.f411384e = nh5Var;
            }
            u7Var.f411383d = 7;
            com.tencent.mm.modelbase.f fVarB = com.tencent.mm.modelbase.o3.b(oVarA, j16);
            if (fVarB == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoService", "getSync resp == null", null);
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoService", "call getAppInfoList cgi result, errType = %d, errCode = %d", Integer.valueOf(fVarB.f66520a), Integer.valueOf(fVarB.f66521b));
            if (fVarB.f66520a == 0 && fVarB.f66521b == 0) {
                r3Var.a(yy0.j1.d(((v7) fVarB.f66523d).f412311d));
                r3Var.onGYNetEnd(0, fVarB.f66520a, fVarB.f66521b, fVarB.f66522c, oVarA, new byte[0]);
                rd3.f fVarA = rd3.e.a();
                if (fVarA != null) {
                    return ((cs.a) fVarA).aa(str);
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoService", "getISubCorePluginBase() == null", null);
                return null;
            }
        }
        return null;
    }

    public final boolean e(String str) {
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoService", "increaseCounter fail, appId is null", null);
            return false;
        }
        Map map = this.f178914d;
        Integer numValueOf = Integer.valueOf(x8.j1((Integer) ((HashMap) map).get(str), 0));
        if (numValueOf.intValue() >= 5) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoService", "increaseCounter fail, has reached the max try count", null);
            return false;
        }
        ((HashMap) map).put(str, Integer.valueOf(numValueOf.intValue() + 1));
        return true;
    }

    public void f(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoService", "push fail, appId is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoService", "push appid : ".concat(str), null);
        b(str);
        g();
    }

    public final void g() {
        List list;
        if (this.f178917g || (list = this.f178915e) == null || ((Vector) list).isEmpty()) {
            return;
        }
        int size = ((Vector) this.f178915e).size();
        if (size > 20) {
            size = 20;
        }
        synchronized (this) {
            ((ArrayList) this.f178916f).addAll(((Vector) this.f178915e).subList(0, size));
        }
        List list2 = this.f178916f;
        if (list2 == null || ((ArrayList) list2).isEmpty()) {
            return;
        }
        this.f178917g = true;
        rg0.j1.n().f345592b.g(new q3(7, new r3(this.f178916f)));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        int type = n1Var.getType();
        if (type != 451) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoService", "error type: " + type, null);
            return;
        }
        synchronized (this) {
            List list = this.f178916f;
            if (list != null && !((ArrayList) list).isEmpty()) {
                ((Vector) this.f178915e).removeAll(this.f178916f);
                ((ArrayList) this.f178916f).clear();
            }
        }
        this.f178917g = false;
        g();
    }
}
