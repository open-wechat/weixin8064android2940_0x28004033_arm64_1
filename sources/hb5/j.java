package hb5;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import l.v;

/* loaded from: classes11.dex */
public abstract class j {

    /* renamed from: a */
    public static Context f260489a;

    /* renamed from: b */
    public static b f260490b;

    /* renamed from: c */
    public static volatile boolean f260491c;

    public static void a(List list) {
        g.b.d("DnsService.addLogNodes(%s) called", c.a.d(list));
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jb5.a aVar = (jb5.a) it.next();
            synchronized (g.c.class) {
                List list2 = g.c.f234454a;
                if (aVar != null) {
                    ((ArrayList) g.c.f234454a).add(aVar);
                }
            }
        }
    }

    public static kb5.e b(String str, String str2, boolean z16, boolean z17) {
        boolean z18;
        if (!f260491c) {
            throw new IllegalStateException("DnsService".concat(" is not initialized yet"));
        }
        if (!TextUtils.isEmpty(str)) {
            String strTrim = str.trim();
            if (!TextUtils.isEmpty(strTrim)) {
                boolean zA = k.c.a(strTrim);
                String[] strArr = l.a.f294774a;
                if (zA) {
                    g.b.b("Hostname %s is an v4 ip, just return it", strTrim);
                    return new kb5.e(new String[]{strTrim}, strArr);
                }
                if (k.c.b(strTrim)) {
                    g.b.b("Hostname %s is an v6 ip, just return it", strTrim);
                    return new kb5.e(strArr, new String[]{strTrim});
                }
                if (TextUtils.isEmpty(str2)) {
                    str2 = f260490b.f260475i;
                }
                String strB = b.b.c().b();
                g.b.d("DnsService.getAddrsByName(%s, %s, %b, %b) called", strTrim, str2, Boolean.valueOf(z16), Boolean.valueOf(z17));
                b bVar = f260490b;
                bVar.getClass();
                if (TextUtils.isEmpty(strTrim) || TextUtils.isEmpty(strTrim.trim())) {
                    z18 = false;
                } else {
                    Set set = bVar.f260471e;
                    if (set == null) {
                        z18 = true;
                    } else {
                        Iterator it = set.iterator();
                        if (it.hasNext()) {
                            s.e.a(it.next());
                            throw null;
                        }
                        z18 = false;
                    }
                }
                if (!z18) {
                    if (!z16) {
                        return kb5.e.f288282g;
                    }
                    g.b.b("Hostname %s is not in protected domain list, just lookup by LocalDns", strTrim);
                    v vVar = new v();
                    vVar.b(f260489a);
                    vVar.g(strTrim);
                    vVar.a(f260490b.f260470d);
                    vVar.f(strB);
                    vVar.d(l.l.f294794a);
                    vVar.c("Local");
                    vVar.f294812g = false;
                    vVar.f294813h = f260490b.f260477k;
                    return l.j.i(vVar.e()).f288286d;
                }
                v vVar2 = new v();
                vVar2.b(f260489a);
                vVar2.g(strTrim);
                vVar2.a(f260490b.f260470d);
                vVar2.f(strB);
                vVar2.d(f260490b.f260469c);
                vVar2.c(str2);
                vVar2.f294812g = z16;
                b bVar2 = f260490b;
                vVar2.f294813h = bVar2.f260477k;
                vVar2.f294817l = z17;
                int i16 = bVar2.f260478l;
                if (c.a.s(i16)) {
                    throw new IllegalArgumentException("customNetStack".concat(" is invalid"));
                }
                vVar2.f294816k = i16;
                return l.j.i(vVar2.e()).f288286d;
            }
        }
        g.b.b("Hostname is empty", new Object[0]);
        return kb5.e.f288282g;
    }

    public static String c(String str) {
        String strB = b.b.c().b();
        v vVar = new v();
        vVar.b(f260489a);
        vVar.g(str);
        vVar.a(f260490b.f260470d);
        vVar.f(strB);
        vVar.d(f260490b.f260469c);
        vVar.c(f260490b.f260475i);
        vVar.f294812g = true;
        b bVar = f260490b;
        vVar.f294813h = bVar.f260477k;
        vVar.f294817l = false;
        int i16 = bVar.f260478l;
        if (c.a.s(i16)) {
            throw new IllegalArgumentException("customNetStack".concat(" is invalid"));
        }
        vVar.f294816k = i16;
        kb5.f fVarB = l.j.b(vVar.e());
        ((ib5.c) ib5.d.f269223c).execute(new e(fVarB));
        return ((nb5.c) fVarB.f288287e).e();
    }

    public static void d() {
        Set set = f260490b.f260472f;
        if (set == null || set.isEmpty()) {
            return;
        }
        ((ib5.c) ib5.d.f269223c).execute(new i(c.a.e((String[]) f260490b.f260472f.toArray(new String[f260490b.f260472f.size()]), ",")));
    }
}
