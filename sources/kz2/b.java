package kz2;

import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h3;
import com.tencent.mm.storage.l3;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.n8;
import wq4.fj6;

/* loaded from: classes.dex */
public class b implements lz2.b {

    /* renamed from: a */
    public String f294652a;

    /* renamed from: b */
    public ArrayList f294653b;

    /* renamed from: c */
    public ArrayList f294654c;

    /* renamed from: d */
    public final u0 f294655d = new a(this);

    public void a(List list) {
        n8.e().g(new nz2.a(list));
    }

    public void b(List list, List list2) {
        HashMap map = new HashMap();
        LinkedList linkedList = new LinkedList();
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            Iterator it5 = list2.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ArrayList arrayListP1 = x8.P1(((String) it5.next()).split(","));
                if (arrayListP1 != null && arrayListP1.size() > 0) {
                    Iterator it6 = arrayListP1.iterator();
                    while (it6.hasNext()) {
                        String str2 = (String) it6.next();
                        if (map.containsKey(str2)) {
                            String str3 = (String) map.get(str2);
                            String strB = n.b(str3, str);
                            if (!strB.equalsIgnoreCase(str3)) {
                                map.put(str2, strB);
                            }
                        } else {
                            d3 d3VarN = ((o3) n8.b().r()).n(str2, true);
                            if (d3VarN != null) {
                                String strK0 = d3VarN.K0();
                                String strB2 = n.b(strK0, str);
                                if (!strB2.equalsIgnoreCase(strK0)) {
                                    map.put(str2, strB2);
                                }
                            }
                        }
                    }
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            String str5 = (String) entry.getValue();
            fj6 fj6Var = new fj6();
            fj6Var.f399124d = str4;
            fj6Var.f399125e = str5;
            linkedList.add(fj6Var);
        }
        if (linkedList.size() > 0) {
            n8.e().g(new nz2.e(linkedList));
        }
    }

    public List c() {
        return r.aa().v1();
    }

    public List d() {
        l3 l3VarAa = r.aa();
        l3VarAa.getClass();
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayListR1 = l3VarAa.r1();
        ArrayList arrayList = new ArrayList();
        if (arrayListR1 != null) {
            l3VarAa.x0();
            HashMap map = l3VarAa.f183598f;
            if (map != null) {
                for (int i16 = 0; i16 < arrayListR1.size(); i16++) {
                    ArrayList arrayList2 = (ArrayList) map.get(Integer.valueOf(((h3) arrayListR1.get(i16)).field_labelID));
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        arrayList.add(((h3) arrayListR1.get(i16)).field_labelName);
                    }
                }
                m2.j("MicroMsg.Label.ContactLabelStorage", "getAllLabelHasContact time:%s all:%s hascontact:%s stack:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(arrayListR1.size()), Integer.valueOf(arrayList.size()), new c4());
            }
        }
        return arrayList;
    }

    public String e(String str) {
        return r.aa().K1(str);
    }

    public List f(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.Label.ContactLabelManagerImpl", "labels is null.", null);
            return null;
        }
        String[] strArrSplit = str.split(",");
        if (strArrSplit == null || strArrSplit.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(strArrSplit));
        return arrayList;
    }

    public String g(String str) {
        return r.aa().X1(str);
    }

    public String h(List list) {
        if (list == null || list.isEmpty()) {
            m2.s("MicroMsg.Label.ContactLabelManagerImpl", "labelList is empty", null);
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            sb6.append((String) list.get(i16));
            if (i16 < size - 1) {
                sb6.append(",");
            }
        }
        return sb6.toString();
    }

    public List i(String str) {
        if (x8.K0(str)) {
            return null;
        }
        if (str.endsWith("\u0000")) {
            str = str.replace("\u0000", "");
        }
        return r.aa().c2(str.split(","));
    }

    public List j(String str) {
        return r.aa().o2(str);
    }

    public final void k() {
        this.f294652a = null;
        this.f294653b = null;
        this.f294654c = null;
        s1 s1VarE = n8.e();
        u0 u0Var = this.f294655d;
        s1VarE.s(g61.c.CTRL_INDEX, u0Var);
        n8.e().s(638, u0Var);
    }

    public final void l(String str, ArrayList arrayList) {
        if (arrayList != null) {
            arrayList.toString();
        }
        if (x8.K0(str) || arrayList == null || arrayList.size() <= 0) {
            m2.e("MicroMsg.Label.ContactLabelManagerImpl", "add contact label faild.", null);
            return;
        }
        String strM1 = arrayList.size() > 0 ? r.aa().M1(arrayList) : "";
        LinkedList linkedList = new LinkedList();
        fj6 fj6Var = new fj6();
        fj6Var.f399125e = strM1;
        fj6Var.f399124d = str;
        linkedList.add(fj6Var);
        n8.e().g(new nz2.e(linkedList));
    }
}
