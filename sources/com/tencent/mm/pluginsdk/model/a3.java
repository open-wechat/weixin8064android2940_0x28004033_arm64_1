package com.tencent.mm.pluginsdk.model;

import android.text.TextUtils;
import com.tencent.mm.repairer.config.global.RepairerConfigVerifyUserWithLabelIdList;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.al6;
import wq4.dp3;
import wq4.dw4;
import wq4.el6;
import wq4.fl6;
import wq4.hs6;
import wq4.nh5;
import wq4.q30;
import wq4.zk6;

/* loaded from: classes13.dex */
public class a3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, gr.l {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f178568d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f178569e;

    /* renamed from: f */
    public final List f178570f;

    /* renamed from: g */
    public final int f178571g;

    /* renamed from: h */
    public final String f178572h;

    /* renamed from: i */
    public final HashMap f178573i;

    public a3(int i16, String str, String str2, int i17, String str3, int i18, List list, dw4 dw4Var) {
        this.f178570f = null;
        this.f178571g = 0;
        this.f178573i = new HashMap();
        nh5.a.g("This NetSceneVerifyUser init MUST use opcode == MM_VERIFYUSER_VERIFYOK", i16 == 3);
        LinkedList linkedList = new LinkedList();
        this.f178570f = linkedList;
        linkedList.add(str);
        this.f178571g = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new el6();
        lVar.f66575b = new fl6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/verifyuser";
        lVar.f66577d = 137;
        lVar.f66578e = 44;
        lVar.f66579f = 1000000044;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f178569e = oVarA;
        el6 el6Var = (el6) oVarA.f66620a.f66594a;
        el6Var.f398271d = i16;
        el6Var.f398274g = "";
        LinkedList linkedList2 = new LinkedList();
        zk6 zk6Var = new zk6();
        zk6Var.f416143d = str;
        zk6Var.f416144e = str2;
        zk6Var.f416145f = e11.e.da().aa().G0(str, i17);
        zk6Var.f416147h = str3;
        if (!x8.L0(list) && O()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneVerifyUser.dkverify", "getLabelIdList, %s", e16.getMessage());
                }
            }
            if (!x8.L0(arrayList)) {
                zk6Var.f416159w = P(arrayList);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneVerifyUser.dkverify", "NetSceneVerifyUser:LabelIdList:%s ", zk6Var.f416159w);
        zk6Var.f416160x = dw4Var;
        if (i18 > 0) {
            zk6Var.f416146g = i18;
        }
        linkedList2.add(zk6Var);
        el6Var.f398273f = linkedList2;
        el6Var.f398272e = linkedList2.size();
        LinkedList linkedList3 = new LinkedList();
        linkedList3.add(Integer.valueOf(i17));
        el6Var.f398276i = linkedList3;
        el6Var.f398275h = linkedList3.size();
        xc3.r rVar = xc3.r.INSTANCE;
        if (rVar.Sd("ie_ver_usr")) {
            rVar.W6("ie_ver_usr");
        }
        hs6 hs6Var = new hs6();
        nh5 nh5Var = new nh5();
        nh5Var.d(rVar.mg("ie_ver_usr"));
        hs6Var.f401005d = nh5Var;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(rVar.Ug("ce_ver_usr"));
        hs6Var.f401006e = nh5Var2;
        nh5 nh5Var3 = new nh5();
        nh5Var3.d(rVar.a5(1));
        hs6Var.f401007f = nh5Var3;
        String strUe = rVar.ue("ce_ver_usr");
        if (strUe != null) {
            nh5 nh5Var4 = new nh5();
            nh5Var4.d(strUe.getBytes());
            hs6Var.f401012n = nh5Var4;
        }
        try {
            nh5 nh5Var5 = new nh5();
            nh5Var5.d(hs6Var.toByteArray());
            el6Var.f398280p = nh5Var5;
            yo3.l.INSTANCE.b9(3);
        } catch (Throwable unused) {
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneVerifyUser.dkverify", "dkverify1 opCode:%s user:%d scene:%s ticket:%s anti:%s, friendFlag:%d %s", Integer.valueOf(i16), Integer.valueOf(el6Var.f398273f.size()), el6Var.f398276i, str2, zk6Var.f416145f, Integer.valueOf(i18), new c4());
    }

    public q30 K() {
        Iterator it = ((el6) this.f178569e.f66620a.f66594a).f398273f.iterator();
        while (it.hasNext()) {
            dp3 dp3Var = ((zk6) it.next()).f416161y;
            if (dp3Var != null && dp3Var.f397476d > 0) {
                return (q30) dp3Var.f397477e.get(0);
            }
        }
        return null;
    }

    public String L() {
        com.tencent.mm.modelbase.n nVar;
        com.tencent.mm.modelbase.o oVar = this.f178569e;
        return (oVar == null || (nVar = oVar.f66621b) == null) ? "" : ((fl6) nVar.f66604a).f399155d;
    }

    public List M() {
        return this.f178570f;
    }

    public int N() {
        return this.f178571g;
    }

    public final boolean O() {
        boolean z16 = qy1.d.g().c(new RepairerConfigVerifyUserWithLabelIdList()) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneVerifyUser.dkverify", "isVerifyUserWithLabelIdList:%s ", Boolean.valueOf(z16));
        return z16;
    }

    public final String P(List list) {
        if (x8.L0(list)) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 0; i16 < list.size(); i16++) {
            sb6.append(list.get(i16));
            if (i16 < list.size() - 1) {
                sb6.append(",");
            }
        }
        return sb6.toString();
    }

    public void Q(al6 al6Var) {
        if (al6Var == null) {
            return;
        }
        Iterator it = ((el6) this.f178569e.f66620a.f66594a).f398273f.iterator();
        while (it.hasNext()) {
            zk6 zk6Var = (zk6) it.next();
            try {
                nh5 nh5Var = new nh5();
                nh5Var.d(al6Var.toByteArray());
                zk6Var.f416156t = nh5Var;
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneVerifyUser.dkverify", "setBizReportInfo %s", e16.getMessage());
            }
        }
    }

    public void R(dp3 dp3Var) {
        Object[] objArr = new Object[1];
        objArr[0] = dp3Var != null ? Integer.valueOf(dp3Var.f397476d) : "null";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneVerifyUser.dkverify", "setImgInfoList imgInfoList:%s", objArr);
        el6 el6Var = (el6) this.f178569e.f66620a.f66594a;
        Iterator it = el6Var.f398273f.iterator();
        while (it.hasNext()) {
            ((zk6) it.next()).f416161y = dp3Var;
        }
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneVerifyUser.dkverify", "doNetSceneVerifyUser() called request:%s", el6Var.toJSON());
        }
    }

    public void S(boolean z16) {
        el6 el6Var = (el6) this.f178569e.f66620a.f66594a;
        if (z16) {
            el6Var.f398281q = 1;
        } else {
            el6Var.f398281q = 0;
        }
    }

    public void T(String str) {
        Iterator it = ((el6) this.f178569e.f66620a.f66594a).f398273f.iterator();
        while (it.hasNext()) {
            ((zk6) it.next()).f416154r = str;
        }
    }

    public void U(String str, String str2) {
        Iterator it = ((el6) this.f178569e.f66620a.f66594a).f398273f.iterator();
        while (it.hasNext()) {
            zk6 zk6Var = (zk6) it.next();
            zk6Var.f416148i = str;
            zk6Var.f416149m = str2;
        }
    }

    public void V(int i16) {
        Iterator it = ((el6) this.f178569e.f66620a.f66594a).f398273f.iterator();
        while (it.hasNext()) {
            ((zk6) it.next()).f416155s = i16;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f178568d = u0Var;
        return dispatch(sVar, this.f178569e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 30;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneVerifyUser.dkverify", "errType:%d, errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
        }
        this.f178568d.onSceneEnd(i17, i18, str, this);
    }

    public a3(int i16, List list, List list2, List list3, String str, String str2, Map map, String str3, String str4) {
        this(i16, list, list2, list3, str, str2, map, str3, str4, null, null);
    }

    public a3(int i16, List list, List list2, List list3, String str, String str2, Map map, String str3, String str4, String str5, List list4) {
        boolean z16;
        List list5 = list;
        Map map2 = map;
        this.f178570f = null;
        this.f178571g = 0;
        this.f178573i = new HashMap();
        nh5.a.g("This NetSceneVerifyUser init NEVER use opcode == MM_VERIFYUSER_VERIFYOK", i16 != 3);
        this.f178571g = i16;
        this.f178570f = list5;
        List linkedList = (list3 == null || list3.size() == 0) ? new LinkedList() : list3;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new el6();
        lVar.f66575b = new fl6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/verifyuser";
        lVar.f66577d = 137;
        lVar.f66578e = 44;
        lVar.f66579f = 1000000044;
        this.f178569e = lVar.a();
        if (linkedList.size() > 0) {
            if (linkedList.size() != list.size()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneVerifyUser.dkverify", "dkverify Error lstAntispamTicket:%d lstVerifyUser:%d", Integer.valueOf(linkedList.size()), Integer.valueOf(list.size()));
            } else {
                for (int i17 = 0; i17 < linkedList.size(); i17++) {
                    e11.e.da().aa().x0((String) list5.get(i17), 2147483633, (String) linkedList.get(i17));
                }
            }
        }
        if (i16 == 2) {
            for (int i18 = 0; i18 < list.size(); i18++) {
                String strG0 = e11.e.da().aa().G0((String) list5.get(i18), 2147483633);
                if (strG0 == null) {
                    strG0 = "";
                }
                linkedList.add(strG0);
            }
            yo3.l.INSTANCE.b9(4);
        }
        el6 el6Var = (el6) this.f178569e.f66620a.f66594a;
        el6Var.f398271d = i16;
        el6Var.f398274g = str;
        this.f178572h = str;
        if (!x8.K0(str5)) {
            el6Var.f398282r = str5;
        }
        LinkedList linkedList2 = new LinkedList();
        int i19 = 0;
        while (i19 < list.size()) {
            zk6 zk6Var = new zk6();
            zk6Var.f416143d = (String) list5.get(i19);
            zk6Var.f416144e = str2 == null ? "" : str2;
            String strG02 = e11.e.da().aa().G0(zk6Var.f416143d, ((Integer) list2.get(i19)).intValue());
            strG02 = strG02 == null ? "" : strG02;
            zk6Var.f416145f = strG02;
            if (TextUtils.isEmpty(strG02) && linkedList.size() > i19) {
                zk6Var.f416145f = (String) linkedList.get(i19);
            }
            zk6Var.f416147h = str3;
            if (map2 != null && map2.containsKey(zk6Var.f416143d)) {
                zk6Var.f416146g = ((Integer) map2.get(zk6Var.f416143d)).intValue();
            }
            zk6Var.f416151o = str4;
            try {
                if (!x8.L0(list4) && list4.get(i19) != null && O()) {
                    zk6Var.f416159w = P(new LinkedList((Collection) list4.get(i19)));
                }
                z16 = false;
            } catch (Throwable th6) {
                z16 = false;
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneVerifyUser.dkverify", th6, "VerifyUser LabelIdList", new Object[0]);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneVerifyUser.dkverify", "dkverify op:%s idx:%s user:%s anti:%s chatroom:%s, reportInfo:%s, friendflag:%d LabelIdList:%s", Integer.valueOf(this.f178571g), Integer.valueOf(i19), zk6Var.f416143d, zk6Var.f416145f, str3, str4, Integer.valueOf(zk6Var.f416146g), zk6Var.f416159w);
            linkedList2.add(zk6Var);
            i19++;
            map2 = map;
            list5 = list;
        }
        el6Var.f398273f = linkedList2;
        el6Var.f398272e = linkedList2.size();
        LinkedList linkedList3 = new LinkedList();
        linkedList3.addAll(list2);
        el6Var.f398276i = linkedList3;
        el6Var.f398275h = linkedList3.size();
        xc3.r rVar = xc3.r.INSTANCE;
        if (rVar.Sd("ie_ver_usr")) {
            rVar.W6("ie_ver_usr");
        }
        hs6 hs6Var = new hs6();
        nh5 nh5Var = new nh5();
        nh5Var.d(rVar.mg("ie_ver_usr"));
        hs6Var.f401005d = nh5Var;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(rVar.Ug("ce_ver_usr"));
        hs6Var.f401006e = nh5Var2;
        nh5 nh5Var3 = new nh5();
        nh5Var3.d(rVar.a5(1));
        hs6Var.f401007f = nh5Var3;
        String strUe = rVar.ue("ce_ver_usr");
        if (strUe != null) {
            nh5 nh5Var4 = new nh5();
            nh5Var4.d(strUe.getBytes());
            hs6Var.f401012n = nh5Var4;
        }
        try {
            nh5 nh5Var5 = new nh5();
            nh5Var5.d(hs6Var.toByteArray());
            el6Var.f398280p = nh5Var5;
        } catch (Throwable unused) {
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneVerifyUser.dkverify", "dkverify2 op:%s usersize:%s scene:%s antitickets:%s chatroom:%s stack:%s", Integer.valueOf(this.f178571g), Integer.valueOf(el6Var.f398273f.size()), el6Var.f398276i, x8.c1(linkedList, ","), str3, new c4());
    }

    public a3(int i16, List list, List list2, String str, String str2, Map map, String str3, List list3) {
        this(i16, list, list2, null, str, str2, map, str3, "", null, list3);
    }

    public a3(int i16, String str, String str2, int i17) {
        this(i16, str, str2, i17, (String) null, 0, (List) null, (dw4) null);
    }

    public a3(int i16, List list, List list2, String str, String str2) {
        this(i16, list, list2, null, str, str2, null, null, "");
    }
}
