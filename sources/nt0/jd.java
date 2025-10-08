package nt0;

import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mm.pointers.PInt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import wq4.b47;
import wq4.c47;
import wq4.dv3;
import wq4.iz6;
import wq4.nb0;
import wq4.z37;

/* loaded from: classes9.dex */
public abstract class jd {

    /* renamed from: a */
    public static Set f314292a = Collections.emptySet();

    /* renamed from: b */
    public static volatile boolean f314293b = false;

    public static boolean a() {
        String strD = d();
        if (TextUtils.isEmpty(strD)) {
            String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
            return ga5.a.f236988a.a();
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarS = s("xagreement_wallet_region");
        int i16 = r4VarS != null ? r4VarS.getInt(strD, -1) : -1;
        return i16 == 0 || i16 == 1;
    }

    public static int b(long j16, long j17, long j18) {
        return (j17 & j16) == j16 ? 0 : 1;
    }

    public static int c() {
        com.tencent.mm.sdk.platformtools.r4 r4VarS;
        String strD = d();
        if (strD != null && (r4VarS = s("xagreement_id_store")) != null) {
            int iM = r4VarS.m(strD);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Decode xagreementId return %s for %s", Integer.valueOf(iM), strD);
            return iM;
        }
        String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
        com.tencent.mm.sdk.platformtools.c9 c9Var = ga5.a.f236988a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Decode xagreementId return %s by default", 0);
        return 0;
    }

    public static String d() {
        int i16 = rg0.m.i();
        if (i16 == 0) {
            return null;
        }
        return new rj.v(i16).toString();
    }

    public static com.tencent.mm.sdk.platformtools.r4 e(int i16) {
        return s("xagreement_biz_entry_by_id_" + i16);
    }

    public static com.tencent.mm.sdk.platformtools.r4 f(int i16) {
        return s("xagreement_domains_by_id_" + i16);
    }

    public static com.tencent.mm.sdk.platformtools.r4 g(int i16) {
        return s("xagreement_wordings_by_id_" + i16);
    }

    public static void h() {
        if (f314293b) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "[!] Already initialized.", null);
            return;
        }
        f314292a = new HashSet();
        t(c());
        com.tencent.mm.sdk.platformtools.j9.f182303a = new uc();
        com.tencent.mm.sdk.platformtools.j9.f182304b = new vc();
        id.a();
        f314293b = true;
    }

    public static void i() {
        Iterator it = f314292a.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public static void j(z37 z37Var) {
        try {
            k(z37Var);
            ((ConcurrentHashMap) ed.f314204b.f314205a).clear();
            i();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", th6, "", new Object[0]);
        }
    }

    public static void k(z37 z37Var) {
        com.tencent.mm.sdk.platformtools.r4 r4VarF;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Save saveDomainSettingsImpl", null);
        if (z37Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "xAgreementDmSetting is null.", null);
            return;
        }
        LinkedList linkedList = z37Var.f415724e;
        if (linkedList == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "xAgreementDmSetting.Items is null.", null);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            nb0 nb0Var = (nb0) it.next();
            if (nb0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "dmItem is null..", null);
            } else if (nb0Var.f405552f < 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "[!] illegal id, XAgreementId = " + nb0Var.f405552f, null);
            } else if (TextUtils.isEmpty(nb0Var.f405550d)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "[!] key is empty, XAgreementId = " + nb0Var.f405552f, null);
            } else {
                List arrayList = (List) sparseArray.get(nb0Var.f405552f);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    sparseArray.put(nb0Var.f405552f, arrayList);
                }
                arrayList.add(new f4.d(nb0Var.f405550d, nb0Var.f405551e));
            }
        }
        for (int i16 = 0; i16 < sparseArray.size(); i16++) {
            int iKeyAt = sparseArray.keyAt(i16);
            List<f4.d> list = (List) sparseArray.get(iKeyAt);
            if (list != null && (r4VarF = f(iKeyAt)) != null) {
                for (f4.d dVar : list) {
                    r4VarF.putString((String) dVar.f225778a, (String) dVar.f225779b);
                }
            }
        }
    }

    public static void l(long j16, long j17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "#saveFuncsSwith, FuncsSwitch = " + Long.toBinaryString(j16) + ", FuncsUserChoiceSwitch = " + Long.toBinaryString(j17), null);
        try {
            com.tencent.mm.sdk.platformtools.r4 r4VarE = e(com.tencent.mm.sdk.platformtools.q9.f182457a);
            if (r4VarE == null) {
                return;
            }
            r4VarE.putInt("pay", b(1L, j16, j17));
            r4VarE.putInt("mp", b(2L, j16, j17));
            r4VarE.putInt("oa", b(4L, j16, j17));
            r4VarE.putInt("third_party", b(8L, j16, j17));
            r4VarE.putInt("cross_data", b(16L, j16, j17));
            r4VarE.putInt("wecom", b(32L, j16, j17));
            r4VarE.putInt("channels", b(64L, j16, j17));
            r4VarE.putInt("secondary", b(128L, j16, j17));
            r4VarE.putInt(oa.a.SEARCH, b(256L, j16, j17));
            r4VarE.putInt("wechat_out", b(512L, j16, j17));
            r4VarE.putInt("open", b(1024L, j16, j17));
            r4VarE.putInt("live", b(2048L, j16, j17));
            r4VarE.putInt("ads", b(4096L, j16, j17));
            i();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", th6, "saveFuncsSwith fail", new Object[0]);
        }
    }

    public static void m(int i16) {
        com.tencent.mm.sdk.platformtools.r4 r4VarS;
        String strD = d();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "#saveWalletRegion, walletRegion = " + i16 + ", uin = " + strD, null);
        if (i16 == -1 || TextUtils.isEmpty(strD) || (r4VarS = s("xagreement_wallet_region")) == null) {
            return;
        }
        r4VarS.x(strD, i16);
    }

    public static void n(c47 c47Var) {
        try {
            o(c47Var);
            ((ConcurrentHashMap) ed.f314204b.f314205a).clear();
            i();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", th6, "", new Object[0]);
        }
    }

    public static void o(c47 c47Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Save XAgreementWordSettings", null);
        if (c47Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "xAgreementWordingSetting is null.", null);
            return;
        }
        LinkedList linkedList = c47Var.f396159e;
        if (linkedList == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "XAgreementWording is null.", null);
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            b47 b47Var = (b47) it.next();
            if (b47Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "xAgreementWording is null..", null);
            } else {
                int i16 = b47Var.f395303d;
                if (i16 < 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "[!] illegal id, XAgreementId = " + b47Var.f395303d, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "XAgreementId = %s", Integer.valueOf(i16));
                    LinkedList linkedList2 = b47Var.f395305f;
                    if (linkedList2 == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "[!] LangWordings is null.", Integer.valueOf(b47Var.f395303d));
                    } else {
                        com.tencent.mm.sdk.platformtools.r4 r4VarG = g(b47Var.f395303d);
                        if (r4VarG == null) {
                            return;
                        }
                        Iterator it5 = linkedList2.iterator();
                        while (it5.hasNext()) {
                            dv3 dv3Var = (dv3) it5.next();
                            if (dv3Var == null) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "[!] LangWordings is null..", Integer.valueOf(b47Var.f395303d));
                            } else if (TextUtils.isEmpty(dv3Var.f397676d)) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "[!] lang is empty, XAgreementId = " + b47Var.f395303d, null);
                            } else {
                                LinkedList linkedList3 = dv3Var.f397678f;
                                if (linkedList3 == null) {
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "[!] LangWordings(lang = %s).Items is null.", Integer.valueOf(b47Var.f395303d), dv3Var.f397676d);
                                } else {
                                    Iterator it6 = linkedList3.iterator();
                                    while (it6.hasNext()) {
                                        iz6 iz6Var = (iz6) it6.next();
                                        if (iz6Var == null) {
                                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "[!] LangWordings(lang = %s).Items is null..", Integer.valueOf(b47Var.f395303d), dv3Var.f397676d);
                                        } else if (TextUtils.isEmpty(iz6Var.f401992d)) {
                                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "[!] wodring key is empty, XAgreementId = " + b47Var.f395303d + ", lang = " + dv3Var.f397676d, null);
                                        } else {
                                            String str = dv3Var.f397676d;
                                            r4VarG.putString(iz6Var.f401992d + "@" + str, iz6Var.f401993e);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void p(int i16) {
        try {
            q(i16);
            ((ConcurrentHashMap) ed.f314204b.f314205a).clear();
            i();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", th6, "", new Object[0]);
        }
    }

    public static void q(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Save XAgreementId %s", Integer.valueOf(i16));
        if (com.tencent.mm.sdk.platformtools.q9.f182457a == i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "no need to update current XAgreementId", null);
            return;
        }
        String strD = d();
        if (strD != null) {
            com.tencent.mm.sdk.platformtools.r4 r4VarS = s("xagreement_id_store");
            if (r4VarS != null) {
                r4VarS.x(strD, i16);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.XAgreementSettings", "[!] saving xagreementId, but uin is invalid", null);
        }
        if (!(id.f314271a != -1)) {
            t(i16);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XAgreementSettings", "skip and ust test XAgreementId, update = " + i16 + ", test = " + id.f314271a, null);
    }

    public static String r(String str) {
        return ed.f314204b.a(str, new PInt());
    }

    public static com.tencent.mm.sdk.platformtools.r4 s(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return com.tencent.mm.sdk.platformtools.r4.H(str);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", th6, "try get mmkv fail!", new Object[0]);
            return null;
        }
    }

    public static void t(int i16) {
        if (i16 == 0) {
            String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
            com.tencent.mm.sdk.platformtools.c9 c9Var = ga5.a.f236988a;
            i16 = 0;
        }
        com.tencent.mm.sdk.platformtools.q9.f182457a = i16;
        com.tencent.mm.sdk.platformtools.t9.a();
        ed edVar = ed.f314204b;
        ((xc) edVar).reload();
        com.tencent.mm.sdk.platformtools.p9 p9Var = com.tencent.mm.sdk.platformtools.s9.f182492a;
        p9Var.f182434a = edVar;
        p9Var.f182434a = new wc();
    }
}
