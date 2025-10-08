package v;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import k.c;
import kb5.e;
import l.p;
import l.s;

/* loaded from: classes11.dex */
public final class b implements s {

    /* renamed from: a, reason: collision with root package name */
    public final int f377345a;

    /* renamed from: b, reason: collision with root package name */
    public List f377346b = Collections.emptyList();

    /* renamed from: c, reason: collision with root package name */
    public List f377347c = Collections.emptyList();

    /* renamed from: d, reason: collision with root package name */
    public List f377348d = Collections.emptyList();

    /* renamed from: e, reason: collision with root package name */
    public List f377349e = Collections.emptyList();

    /* renamed from: f, reason: collision with root package name */
    public List f377350f = Collections.emptyList();

    /* renamed from: g, reason: collision with root package name */
    public List f377351g = Collections.emptyList();

    public b(int i16) {
        this.f377345a = i16;
    }

    public final List a(List list, String str) {
        if (Collections.emptyList() == list) {
            list = new ArrayList();
        }
        list.add(str);
        return list;
    }

    public e b() {
        String[] strArrD = l.a.f294774a;
        int i16 = this.f377345a;
        String[] strArrD2 = (i16 & 1) != 0 ? d("ipv4") : strArrD;
        if ((i16 & 2) != 0) {
            strArrD = d("ipv6");
        }
        return new e(strArrD2, strArrD);
    }

    public synchronized void c(p pVar, String[] strArr) {
        if (pVar == null) {
            throw new IllegalArgumentException("dns".concat(" can not be null"));
        }
        if (strArr == null) {
            throw new IllegalArgumentException("ips".concat(" can not be null"));
        }
        if (c.a.m(strArr)) {
            return;
        }
        int i16 = 0;
        if ("Local".equals(pVar.a().f294780a)) {
            g.b.b("sorter put lookup from local: %s", Arrays.toString(strArr));
            int length = strArr.length;
            while (i16 < length) {
                String str = strArr[i16];
                if (c.a(str)) {
                    this.f377346b = a(this.f377346b, str);
                } else if (c.b(str)) {
                    this.f377347c = a(this.f377347c, str);
                }
                i16++;
            }
        } else {
            g.b.b("sorter put lookup from rest(%d): %s", Integer.valueOf(pVar.a().f294781b), Arrays.toString(strArr));
            int length2 = strArr.length;
            while (i16 < length2) {
                String str2 = strArr[i16];
                if (c.a(str2)) {
                    this.f377348d = a(this.f377348d, str2);
                } else if (c.b(str2)) {
                    this.f377349e = a(this.f377349e, str2);
                }
                i16++;
            }
        }
    }

    public final String[] d(String str) {
        List list = Objects.equals(str, "ipv6") ? this.f377351g : this.f377350f;
        List<String> list2 = Objects.equals(str, "ipv6") ? this.f377347c : this.f377346b;
        List<String> list3 = Objects.equals(str, "ipv6") ? this.f377349e : this.f377348d;
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            arrayList.addAll(list);
        }
        if (!list3.isEmpty()) {
            arrayList.addAll(list3);
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (String str2 : list3) {
                    if (str2.contains(":")) {
                        String str3 = str2.split(":")[0];
                        if (!arrayList2.contains(str3)) {
                            arrayList2.add(str3);
                        }
                    }
                }
                for (String str4 : list2) {
                    if (str4.contains(":")) {
                        String str5 = str4.split(":")[0];
                        if (!arrayList2.contains(str5)) {
                            g.b.b("%s's %s result is from localDns", str5, str);
                            arrayList.add(str4);
                        }
                    }
                }
            }
        } else if (!list2.isEmpty()) {
            g.b.b("%s result all from localDns", str);
            arrayList.addAll(list2);
        }
        return (String[]) arrayList.toArray(l.a.f294774a);
    }
}
