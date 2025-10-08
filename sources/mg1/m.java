package mg1;

import android.util.Pair;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.h9;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.o3;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import nt0.b2;
import s53.e0;
import s53.j0;
import wq4.gc;
import wq4.nh5;
import wq4.oh5;

/* loaded from: classes7.dex */
public abstract class m {
    public static gc a(i8 i8Var, boolean z16, String str, PLong pLong, LinkedList linkedList, HashMap map, boolean z17, boolean z18, long j16) {
        int iB;
        if (i8Var.P0() == 0) {
            m2.e("MicroMsg.BackupPackMsgLogic", "packedMsg msgSvrId is 0, talker[%s], type[%d]", i8Var.V0(), Integer.valueOf(i8Var.getType()));
            return null;
        }
        gc gcVar = new gc();
        gcVar.f399782v = i8Var.P0();
        if (i8Var.J0() == 1) {
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = str;
            oh5Var.f406578e = true;
            gcVar.f399769f = oh5Var;
            oh5 oh5Var2 = new oh5();
            oh5Var2.f406577d = i8Var.V0();
            oh5Var2.f406578e = true;
            gcVar.f399770g = oh5Var2;
            gcVar.f399772i = 2;
        } else {
            oh5 oh5Var3 = new oh5();
            oh5Var3.f406577d = i8Var.V0();
            oh5Var3.f406578e = true;
            gcVar.f399769f = oh5Var3;
            oh5 oh5Var4 = new oh5();
            oh5Var4.f406577d = str;
            oh5Var4.f406578e = true;
            gcVar.f399770g = oh5Var4;
            gcVar.f399772i = z17 ? 3 : 4;
        }
        gcVar.f399779s = new nh5();
        gcVar.f399780t = 0;
        gcVar.f399781u = 0;
        gcVar.f399774n = "";
        gcVar.f399767d = t0.c(i8Var.getType());
        gcVar.f399773m = (int) (i8Var.getCreateTime() / 1000);
        gcVar.f399784x = i8Var.getCreateTime();
        gcVar.f399783w = (int) i8Var.L0();
        gcVar.f399785y = i8Var.F0();
        oh5 oh5Var5 = new oh5();
        String strJ = i8Var.j();
        boolean z19 = x8.f182599a;
        oh5Var5.c(strJ != null ? strJ : "");
        gcVar.f399771h = oh5Var5;
        if (g.f304865c == null) {
            g gVar = new g();
            g.f304865c = gVar;
            zf1.a.a(gVar);
        }
        p pVarC = g.f304865c.c(t0.c(i8Var.getType()));
        if (pVarC == null || (iB = pVarC.b(gcVar, z16, i8Var, str, linkedList, map, z18, j16)) < 0) {
            return null;
        }
        pLong.value = pLong.value + iB + 60;
        return gcVar;
    }

    public static i8 b(gc gcVar, HashMap map, HashSet hashSet, HashMap map2) {
        int i16;
        int i17;
        Pair pair;
        pg1.n nVarH = pg1.k.g().h();
        if (nVarH.f327022o == 0) {
            throw new nt0.c();
        }
        String str = (String) nVarH.f327008a.l(2, null);
        e0 e0VarG = pg1.k.g().h().g();
        String str2 = gcVar.f399769f.f406577d;
        String str3 = gcVar.f399770g.f406577d;
        if (x8.K0(str2) || x8.K0(str3)) {
            Object[] objArr = new Object[2];
            if (str2 == null) {
                str2 = "null";
            }
            objArr[0] = str2;
            if (str3 == null) {
                str3 = "null";
            }
            objArr[1] = str3;
            m2.s("MicroMsg.BackupPackMsgLogic", "recoverMsg fromUserName or toUserName is null, fromUserName[%s], toUserName[%s]", objArr);
            return null;
        }
        m2.j("MicroMsg.BackupPackMsgLogic", "recoverMsg, type[%d], from[%s], to[%s]", Integer.valueOf(gcVar.f399767d), str2, str3);
        pg1.n nVarH2 = pg1.k.g().h();
        if (nVarH2.f327022o == 0) {
            throw new nt0.c();
        }
        j0 j0Var = nVarH2.f327014g;
        pg1.n nVarH3 = pg1.k.g().h();
        if (nVarH3.f327022o == 0) {
            throw new nt0.c();
        }
        h7 h7Var = nVarH3.f327009b;
        int i18 = (((h9) j0Var).s0(str2) || str.equals(str2)) ? 1 : 0;
        String str4 = i18 != 0 ? str3 : str2;
        long j16 = gcVar.f399784x;
        if (j16 == 0) {
            j16 = gcVar.f399773m * 1000;
        }
        if (map2 != null && (pair = (Pair) map2.get(str4)) != null && (j16 < ((Long) pair.first).longValue() || j16 > ((Long) pair.second).longValue())) {
            return null;
        }
        if (hashSet != null) {
            hashSet.add(str4);
        }
        List list = kg1.a.f289158a;
        if (list == null) {
            kg1.a.f289158a = new LinkedList();
            String[] strArr = b2.f314110p;
            int length = strArr.length;
            int i19 = 0;
            while (i19 < length) {
                ((LinkedList) kg1.a.f289158a).add(strArr[i19]);
                i19++;
                strArr = strArr;
            }
            ((LinkedList) kg1.a.f289158a).add("weixin");
            ((LinkedList) kg1.a.f289158a).add("weibo");
            ((LinkedList) kg1.a.f289158a).add("qqmail");
            ((LinkedList) kg1.a.f289158a).add("fmessage");
            ((LinkedList) kg1.a.f289158a).add("tmessage");
            ((LinkedList) kg1.a.f289158a).add("qmessage");
            ((LinkedList) kg1.a.f289158a).add("qqsync");
            ((LinkedList) kg1.a.f289158a).add("floatbottle");
            ((LinkedList) kg1.a.f289158a).add("lbsapp");
            ((LinkedList) kg1.a.f289158a).add("shakeapp");
            ((LinkedList) kg1.a.f289158a).add("medianote");
            ((LinkedList) kg1.a.f289158a).add("qqfriend");
            ((LinkedList) kg1.a.f289158a).add("readerapp");
            ((LinkedList) kg1.a.f289158a).add("newsapp");
            ((LinkedList) kg1.a.f289158a).add("blogapp");
            ((LinkedList) kg1.a.f289158a).add("facebookapp");
            ((LinkedList) kg1.a.f289158a).add("masssendapp");
            ((LinkedList) kg1.a.f289158a).add("meishiapp");
            ((LinkedList) kg1.a.f289158a).add("feedsapp");
            ((LinkedList) kg1.a.f289158a).add("voipapp");
            ((LinkedList) kg1.a.f289158a).add("officialaccounts");
            ((LinkedList) kg1.a.f289158a).add("service_officialaccounts");
            ((LinkedList) kg1.a.f289158a).add("BrandEcsTemplateMsg@fakeuser");
            ((LinkedList) kg1.a.f289158a).add("helper_entry");
            ((LinkedList) kg1.a.f289158a).add("pc_share");
            ((LinkedList) kg1.a.f289158a).add("cardpackage");
            ((LinkedList) kg1.a.f289158a).add("voicevoipapp");
            ((LinkedList) kg1.a.f289158a).add("voiceinputapp");
            ((LinkedList) kg1.a.f289158a).add("linkedinplugin");
            ((LinkedList) kg1.a.f289158a).add("appbrandcustomerservicemsg");
            list = kg1.a.f289158a;
        }
        if (list.contains(str2) || list.contains(str3)) {
            m2.s("MicroMsg.BackupPackMsgLogic", "recoverMsg hit the blockList: " + str2 + " " + str3, null);
            return null;
        }
        if (gcVar.f399782v == 0 && (i17 = gcVar.f399775o) != 0) {
            gcVar.f399782v = i17;
        }
        if (gcVar.f399782v == 0) {
            m2.s("MicroMsg.BackupPackMsgLogic", "recoverMsg drop the item server id < 0", null);
            return null;
        }
        if (str.equals(str2)) {
            str2 = str3;
        }
        i8 i8VarH2 = ((k8) e0VarG).H2(str2, gcVar.f399782v);
        if (i8VarH2.getMsgId() != 0) {
            m2.j("MicroMsg.BackupPackMsgLogic", "recoverMsg msg exist", null);
            return null;
        }
        long j17 = gcVar.f399782v;
        if (j17 != 0) {
            i8VarH2.v1(j17);
        }
        i8VarH2.u1(gcVar.f399783w);
        i8VarH2.h1(j16);
        i8VarH2.i1(gcVar.f399785y);
        i8VarH2.setType(gcVar.f399767d);
        d3 d3VarN = ((o3) h7Var).n(str4, true);
        if (d3VarN != null && !x8.K0(d3VarN.h1()) && d3VarN.o2()) {
            m2.s("MicroMsg.BackupPackMsgLogic", "recoverMsg hit the blockList: " + str4, null);
            return null;
        }
        i8VarH2.p1(i18);
        i8VarH2.G1(str4);
        i8VarH2.C1(i18 != 0 ? gcVar.f399772i : 4);
        if (map.get(str4) == null) {
            i16 = 0;
            map.put(str4, 0);
        } else {
            i16 = 0;
        }
        if (i18 == 0 && gcVar.f399772i == 3) {
            map.put(str4, Integer.valueOf(x8.j1((Integer) map.get(str4), i16) + 1));
        }
        if (g.f304865c == null) {
            g gVar = new g();
            g.f304865c = gVar;
            zf1.a.a(gVar);
        }
        p pVarC = g.f304865c.c(gcVar.f399767d);
        if (pVarC == null) {
            m2.j("MicroMsg.BackupPackMsgLogic", "recoverMsg unknown type", null);
            return null;
        }
        pVarC.a(str, gcVar, i8VarH2);
        return i8VarH2;
    }
}
