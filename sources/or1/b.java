package or1;

import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import ym5.l;

/* loaded from: classes14.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final c f321488a = new c();

    /* renamed from: b, reason: collision with root package name */
    public final List f321489b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public int f321490c = 0;

    public void a(a aVar) {
        if (aVar == null) {
            return;
        }
        List list = this.f321489b;
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (it.hasNext()) {
            if (((a) it.next()).d(aVar)) {
                return;
            }
        }
        ((CopyOnWriteArrayList) list).add(aVar);
    }

    public List b(boolean z16) {
        c cVar = this.f321488a;
        if (cVar.c() <= 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) cVar.a(z16)).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!aVar.f321483m) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public a c(int i16) {
        Iterator it = ((ArrayList) this.f321488a.a(true)).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (i16 == aVar.f321471a) {
                return aVar;
            }
        }
        return null;
    }

    public a d(Object obj, boolean z16) {
        if (obj == null) {
            return null;
        }
        Iterator it = ((ArrayList) this.f321488a.a(true)).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (obj.hashCode() == aVar.f321471a) {
                return aVar;
            }
        }
        Iterator it5 = ((CopyOnWriteArrayList) this.f321489b).iterator();
        while (it5.hasNext()) {
            a aVar2 = (a) it5.next();
            if (obj.hashCode() == aVar2.f321471a) {
                return aVar2;
            }
        }
        if (z16) {
            return new a(obj);
        }
        return null;
    }

    public a e() {
        c cVar = this.f321488a;
        if (cVar.c() <= 0) {
            return null;
        }
        Iterator it = ((ArrayList) cVar.a(true)).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!aVar.f321483m) {
                return aVar;
            }
        }
        return null;
    }

    public void f(a aVar) {
        int i16;
        if (aVar == null) {
            return;
        }
        c cVar = this.f321488a;
        ArrayList arrayList = (ArrayList) cVar.a(true);
        if (arrayList.size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVar2 = (a) it.next();
                if (aVar.d(aVar2)) {
                    arrayList2.add(aVar2);
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                cVar.b((a) it5.next());
            }
        }
        c cVar2 = this.f321488a;
        ArrayList arrayList3 = (ArrayList) cVar2.a(true);
        int i17 = 0;
        if (arrayList3.size() > 0) {
            Iterator it6 = arrayList3.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    i16 = 0;
                    break;
                }
                a aVar3 = (a) it6.next();
                if (l.c(aVar3.f321474d, aVar.f321474d) && (i16 = aVar3.f321482l) != aVar.f321482l) {
                    break;
                }
            }
            Iterator it7 = arrayList3.iterator();
            while (it7.hasNext()) {
                a aVar4 = (a) it7.next();
                if (aVar4.f321482l == i16) {
                    cVar2.b(aVar4);
                }
            }
        }
        int i18 = aVar.f321482l;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        c cVar3 = this.f321488a;
        Iterator it8 = ((ArrayList) cVar3.a(true)).iterator();
        while (it8.hasNext()) {
            a aVar5 = (a) it8.next();
            int i19 = aVar5.f321482l;
            if (i19 > 0 && i19 != this.f321490c) {
                if (aVar5.f321483m) {
                    Integer num = (Integer) map2.get(Integer.valueOf(i19));
                    if (num == null) {
                        num = 0;
                    }
                    map2.put(Integer.valueOf(aVar5.f321482l), Integer.valueOf(num.intValue() + 1));
                } else {
                    Integer num2 = (Integer) map.get(Integer.valueOf(i19));
                    if (num2 == null) {
                        num2 = 0;
                    }
                    map.put(Integer.valueOf(aVar5.f321482l), Integer.valueOf(num2.intValue() + 1));
                }
            }
        }
        Iterator it9 = ((ArrayList) cVar3.a(true)).iterator();
        while (it9.hasNext()) {
            a aVar6 = (a) it9.next();
            int i26 = aVar6.f321482l;
            if (i26 > 0 && i26 != this.f321490c && i26 != i18) {
                Integer num3 = (Integer) map.get(Integer.valueOf(i26));
                Integer num4 = (Integer) map2.get(Integer.valueOf(aVar6.f321482l));
                if (num3 == null || num3.intValue() <= 0) {
                    if (num4 == null || num4.intValue() <= 1) {
                        cVar3.b(aVar6);
                    }
                }
            }
        }
        aVar.f321483m = false;
        Iterator it10 = ((ArrayList) this.f321488a.a(false)).iterator();
        while (it10.hasNext()) {
            if (!((a) it10.next()).f321483m) {
                i17++;
            }
        }
        aVar.f321480j = i17;
        c cVar4 = this.f321488a;
        synchronized (cVar4.f321491a) {
            Iterator it11 = ((ArrayList) cVar4.f321491a).iterator();
            while (true) {
                if (!it11.hasNext()) {
                    ((ArrayList) cVar4.f321491a).add(aVar);
                    break;
                } else if (((a) it11.next()).d(aVar)) {
                    break;
                }
            }
        }
        int iC = this.f321488a.c();
        if (wr1.a.a() && iC > wr1.a.f416784b) {
            wr1.a.f416784b = iC;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add("3");
            arrayList4.add(String.valueOf(iC));
            g0.INSTANCE.l(24504, arrayList4);
        }
    }
}
