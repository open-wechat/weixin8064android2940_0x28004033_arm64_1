package dh;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class j0 {

    /* renamed from: e */
    public static final oh5.g f211379e;

    /* renamed from: f */
    public static final oh5.g f211380f;

    /* renamed from: g */
    public static final y f211381g = new y(null);

    /* renamed from: a */
    public final oh5.o f211382a = new oh5.o(new AtomicInteger(0), new AtomicInteger(0), new AtomicInteger(0));

    /* renamed from: b */
    public final Map f211383b = new HashMap();

    /* renamed from: c */
    public final List f211384c = new ArrayList();

    /* renamed from: d */
    public int f211385d;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f211379e = oh5.h.b(iVar, w.f211461d);
        f211380f = oh5.h.b(iVar, x.f211472d);
    }

    public final void a(String threadName, int i16, String stackTrace) {
        c0 c0Var;
        b0 b0Var;
        kotlin.jvm.internal.o.g(threadName, "threadName");
        kotlin.jvm.internal.o.g(stackTrace, "stackTrace");
        oh5.o oVar = this.f211382a;
        AtomicInteger atomicInteger = (AtomicInteger) oVar.f319915d;
        AtomicInteger atomicInteger2 = (AtomicInteger) oVar.f319916e;
        AtomicInteger atomicInteger3 = (AtomicInteger) oVar.f319917f;
        y yVar = f211381g;
        boolean zA = yVar.a(stackTrace, 3);
        Collection collectionI0 = ph5.p0.f327427d;
        int i17 = 32;
        int i18 = 1;
        if (!zA) {
            if (!yVar.b(stackTrace, 3)) {
                atomicInteger3.getAndIncrement();
                return;
            }
            ArrayList arrayList = new ArrayList();
            List listE = new wk5.t("\n").e(stackTrace, 0);
            if (!listE.isEmpty()) {
                ListIterator listIterator = listE.listIterator(listE.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    if (!(((String) listIterator.previous()).length() == 0)) {
                        collectionI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            Object[] array = collectionI0.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            for (String str : (String[]) array) {
                int length = str.length() - 1;
                boolean z16 = false;
                int i19 = 0;
                while (i19 <= length) {
                    boolean z17 = kotlin.jvm.internal.o.i(str.charAt(!z16 ? i19 : length), 32) <= 0;
                    if (z16) {
                        if (!z17) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z17) {
                        i19++;
                    } else {
                        z16 = true;
                    }
                }
                String line = str.subSequence(i19, length + 1).toString();
                kotlin.jvm.internal.o.g(line, "line");
                wk5.m mVarC = ((wk5.t) f211380f.getValue()).c(line);
                if (mVarC != null) {
                    wk5.q qVar = (wk5.q) mVarC;
                    String str2 = (String) qVar.a().get(1);
                    String str3 = (String) qVar.a().get(2);
                    String str4 = (String) qVar.a().get(3);
                    if (!(str4.length() > 0)) {
                        str4 = null;
                    }
                    c0Var = new c0(str2, str3, str4);
                } else {
                    c0Var = null;
                }
                if (c0Var != null) {
                    arrayList.add(c0Var);
                }
            }
            b(threadName, i16, arrayList);
            atomicInteger2.getAndIncrement();
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List listE2 = new wk5.t("\n").e(stackTrace, 0);
        if (!listE2.isEmpty()) {
            ListIterator listIterator2 = listE2.listIterator(listE2.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                if (!(((String) listIterator2.previous()).length() == 0)) {
                    collectionI0 = ph5.n0.I0(listE2, listIterator2.nextIndex() + 1);
                    break;
                }
            }
        }
        Object[] array2 = collectionI0.toArray(new String[0]);
        if (array2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array2;
        int length2 = strArr.length;
        int i26 = 0;
        while (i26 < length2) {
            String str5 = strArr[i26];
            int length3 = str5.length() - i18;
            int i27 = 0;
            boolean z18 = false;
            while (i27 <= length3) {
                boolean z19 = kotlin.jvm.internal.o.i(str5.charAt(!z18 ? i27 : length3), i17) <= 0;
                if (z18) {
                    if (!z19) {
                        break;
                    } else {
                        length3--;
                    }
                } else if (z19) {
                    i27++;
                } else {
                    z18 = true;
                }
            }
            String line2 = str5.subSequence(i27, length3 + 1).toString();
            kotlin.jvm.internal.o.g(line2, "line");
            wk5.m mVarA = ((wk5.t) f211379e.getValue()).a(line2, 0);
            if (mVarA != null) {
                wk5.q qVar2 = (wk5.q) mVarA;
                b0Var = new b0(((String) qVar2.a().get(1)) + '.' + ((String) qVar2.a().get(2)), (String) qVar2.a().get(3), Integer.valueOf(Integer.parseInt((String) qVar2.a().get(4))));
            } else {
                b0Var = null;
            }
            if (b0Var != null) {
                arrayList2.add(b0Var);
            }
            i26++;
            i18 = 1;
            i17 = 32;
        }
        b(threadName, i16, arrayList2);
        atomicInteger.getAndIncrement();
    }

    public final void b(String str, int i16, List list) {
        Object next;
        if (list.isEmpty()) {
            return;
        }
        synchronized (this) {
            ((HashMap) this.f211383b).put(Integer.valueOf(i16), str);
            List listV0 = ph5.n0.v0(list);
            d0 d0Var = (d0) listV0.get(0);
            Iterator it = this.f211384c.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((z) next).f211477c, d0Var)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            z zVar = (z) next;
            if (zVar == null) {
                zVar = new z(d0Var, null);
                ((ArrayList) this.f211384c).add(zVar);
            }
            zVar.f211475a++;
            this.f211385d++;
            for (d0 d0Var2 : ph5.n0.P(listV0, 1)) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) zVar.f211476b;
                Object zVar2 = linkedHashMap.get(d0Var2);
                if (zVar2 == null) {
                    zVar2 = new z(d0Var2, zVar);
                    linkedHashMap.put(d0Var2, zVar2);
                }
                zVar = (z) zVar2;
                zVar.f211475a++;
            }
        }
    }

    public final int c(z zVar) {
        z zVar2 = zVar.f211478d;
        return (zVar2 == null ? 0 : c(zVar2)) + 1;
    }

    public final int d(z zVar) {
        z zVar2 = zVar.f211478d;
        return zVar.f211475a + (zVar2 == null ? 0 : d(zVar2));
    }

    public final List e(List list) {
        List listF = f(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (((z) obj).f211476b.isEmpty()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List f(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ph5.h0.u(arrayList, f(ph5.n0.Q0(((LinkedHashMap) ((z) it.next()).f211476b).values())));
        }
        return ph5.n0.r0(list, arrayList);
    }

    public final void g() {
        Object obj;
        synchronized (this) {
            List<z> listE = e(this.f211384c);
            ArrayList arrayList = new ArrayList(ph5.d0.q(listE, 10));
            for (z zVar : listE) {
                d0 d0Var = zVar.f211477c;
                if (d0Var instanceof b0) {
                    if (kotlin.jvm.internal.o.b(d0Var.b(), Thread.class.getName() + ".start")) {
                        throw new IllegalStateException("Reserved java stacktrace:\n" + h(zVar));
                    }
                }
                arrayList.add(new oh5.l(zVar, Integer.valueOf(c(zVar))));
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    int iIntValue = ((Number) ((oh5.l) next).f319908e).intValue();
                    do {
                        Object next2 = it.next();
                        int iIntValue2 = ((Number) ((oh5.l) next2).f319908e).intValue();
                        if (iIntValue < iIntValue2) {
                            next = next2;
                            iIntValue = iIntValue2;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            oh5.l lVar = (oh5.l) obj;
            if (lVar != null && ((Number) lVar.f319908e).intValue() >= 80) {
                throw new IllegalStateException("Stacktrace too long:\n" + h((z) lVar.f319907d));
            }
        }
    }

    public final String h(z zVar) {
        a0 a0Var = new a0();
        new h0(a0Var).a(zVar);
        return a0Var.toString();
    }
}
