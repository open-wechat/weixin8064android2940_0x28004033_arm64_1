package cg3;

import bu0.b1;
import bu0.e2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wq4.d5;
import wq4.e5;
import wq4.h5;
import wq4.hk;
import wq4.sj;
import wq4.xk;
import wq4.yk;

/* loaded from: classes13.dex */
public final class z {

    /* renamed from: a */
    public static final z f23707a = new z();

    public static final hk a(String userName) throws Throwable {
        kotlin.jvm.internal.o.g(userName, "userName");
        hk hkVar = new hk();
        try {
            byte[] bArrO = w6.O(f23707a.d(userName), 0, -1);
            if (bArrO != null) {
                hkVar.parseFrom(bArrO);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.ProfileV2", "readFromFile ex=" + e16.getMessage(), null);
        }
        return hkVar;
    }

    public static final List b(xk menuInfo, boolean z16) {
        kotlin.jvm.internal.o.g(menuInfo, "menuInfo");
        ArrayList arrayList = new ArrayList();
        LinkedList<yk> button_list = menuInfo.f414403g;
        kotlin.jvm.internal.o.f(button_list, "button_list");
        for (yk ykVar : button_list) {
            int i16 = ykVar.f415285e;
            if (i16 == 0) {
                LinkedList sub_button_list = ykVar.f415289i;
                kotlin.jvm.internal.o.f(sub_button_list, "sub_button_list");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : sub_button_list) {
                    int i17 = ((yk) obj).f415285e;
                    if (i17 != 1 ? i17 == 2 || i17 == 5 || i17 == 6 || i17 == 7 || i17 == 9 : z16) {
                        arrayList2.add(obj);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    yk ykVar2 = new yk();
                    ykVar2.parseFrom(ykVar.toByteArray());
                    LinkedList linkedList = ykVar2.f415289i;
                    linkedList.clear();
                    linkedList.addAll(arrayList2);
                    arrayList.add(ykVar2);
                }
            } else if (i16 != 1) {
                if (i16 == 2 || i16 == 5 || i16 == 6 || i16 == 7 || i16 == 9) {
                    arrayList.add(ykVar);
                }
            } else if (z16) {
                arrayList.add(ykVar);
            }
        }
        return arrayList;
    }

    public static final void c(hk resp) {
        LinkedList<h5> linkedList;
        e5 e5Var;
        LinkedList<d5> linkedList2;
        kotlin.jvm.internal.o.g(resp, "resp");
        try {
            z zVar = f23707a;
            String UserName = resp.f400830d.f400787d;
            kotlin.jvm.internal.o.f(UserName, "UserName");
            r6 r6Var = new r6(zVar.d(UserName));
            if (r6Var.m()) {
                r6Var.l();
            }
            String strO = r6Var.o();
            sj sjVar = resp.f400832f;
            if (sjVar != null && (linkedList = sjVar.f409895d) != null) {
                for (h5 h5Var : linkedList) {
                    if (h5Var != null && (e5Var = h5Var.f400534i) != null && (linkedList2 = e5Var.f397930e) != null) {
                        for (d5 d5Var : linkedList2) {
                            if (d5Var.G != null) {
                                d5Var.G = null;
                            }
                        }
                    }
                }
            }
            w6.S(strO, resp.toByteArray());
        } catch (Exception unused) {
        }
    }

    public final String d(String str) {
        StringBuilder sb6 = new StringBuilder();
        ((b1) ((e2) n0.c(e2.class))).getClass();
        StringBuilder sb7 = new StringBuilder();
        j1.i();
        sb7.append(j1.u().e());
        sb7.append("bizcache/");
        String string = sb7.toString();
        if (!w6.k(string)) {
            w6.v(string);
        }
        sb6.append(string);
        sb6.append("profile_resp_");
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(str.getBytes()));
        return sb6.toString();
    }

    public final void e(sj sjVar) {
        LinkedList<h5> linkedList;
        e5 e5Var;
        LinkedList<d5> linkedList2;
        LinkedList<h5> linkedList3;
        e5 e5Var2;
        LinkedList<d5> linkedList4;
        bk1.a aVar = bk1.a.f16586a;
        if (sjVar != null && (linkedList3 = sjVar.f409895d) != null) {
            for (h5 h5Var : linkedList3) {
                if (h5Var != null && (e5Var2 = h5Var.f400534i) != null && (linkedList4 = e5Var2.f397930e) != null) {
                    for (d5 d5Var : linkedList4) {
                        if (d5Var != null && d5Var.I == 1) {
                            if (!x8.K0(d5Var != null ? d5Var.f397105h : null)) {
                                String ContentUrl = d5Var.f397105h;
                                kotlin.jvm.internal.o.f(ContentUrl, "ContentUrl");
                                aVar.e(ContentUrl, d5Var.f397100J == 1);
                            }
                        }
                    }
                }
            }
        }
        if (sjVar == null || (linkedList = sjVar.f409899h) == null) {
            return;
        }
        for (h5 h5Var2 : linkedList) {
            if (h5Var2 != null && (e5Var = h5Var2.f400534i) != null && (linkedList2 = e5Var.f397930e) != null) {
                for (d5 d5Var2 : linkedList2) {
                    if (d5Var2 != null && d5Var2.I == 1) {
                        if (!x8.K0(d5Var2 != null ? d5Var2.f397105h : null)) {
                            String ContentUrl2 = d5Var2.f397105h;
                            kotlin.jvm.internal.o.f(ContentUrl2, "ContentUrl");
                            aVar.e(ContentUrl2, d5Var2.f397100J == 1);
                        }
                    }
                }
            }
        }
    }
}
