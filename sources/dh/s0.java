package dh;

import android.os.Handler;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes11.dex */
public abstract class s0 {

    /* renamed from: i, reason: collision with root package name */
    public static final oh5.g f211435i;

    /* renamed from: a, reason: collision with root package name */
    public long f211436a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f211437b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f211438c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f211439d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f211440e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f211441f;

    /* renamed from: g, reason: collision with root package name */
    public final s f211442g;

    /* renamed from: h, reason: collision with root package name */
    public final Handler f211443h;

    static {
        new u(null);
        f211435i = oh5.h.b(oh5.i.f319903d, t.f211445d);
    }

    public s0(s collector, Handler handler) {
        kotlin.jvm.internal.o.g(collector, "collector");
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f211442g = collector;
        this.f211443h = handler;
        oh5.i iVar = oh5.i.f319903d;
        this.f211437b = oh5.h.b(iVar, q0.f211430d);
        this.f211438c = oh5.h.b(iVar, r0.f211434d);
        this.f211439d = oh5.h.b(iVar, new p0(this));
        this.f211440e = oh5.h.b(iVar, k0.f211396d);
        this.f211441f = oh5.h.a(new m0(this));
    }

    public static String e(s0 s0Var, List list, float f16, boolean z16, int i16, Object obj) {
        String string;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dumpPretty");
        }
        List tidFilter = (i16 & 1) != 0 ? ph5.p0.f327427d : list;
        float f17 = (i16 & 2) != 0 ? 0.1f : f16;
        boolean z17 = (i16 & 4) != 0 ? false : z16;
        s0Var.getClass();
        kotlin.jvm.internal.o.g(tidFilter, "tidFilter");
        l0 l0Var = l0.f211398a;
        oh5.o oVar = (oh5.o) s0Var.f211438c.getValue();
        AtomicLong atomicLong = (AtomicLong) oVar.f319915d;
        AtomicInteger atomicInteger = (AtomicInteger) oVar.f319916e;
        AtomicLong atomicLong2 = (AtomicLong) oVar.f319917f;
        long j16 = 0;
        Object objApply = atomicLong.get() > 0 ? l0Var.apply(Long.valueOf(atomicLong.get())) : 0;
        Object objApply2 = atomicLong2.get() > 0 ? l0Var.apply(Long.valueOf(atomicLong2.get())) : 0;
        if (atomicLong.get() > 0 && atomicLong2.get() > 0) {
            j16 = (atomicLong2.get() - atomicLong.get()) / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        }
        int i17 = atomicInteger.get();
        j0 j0VarC = s0Var.c(tidFilter);
        try {
            j0VarC.g();
            e = null;
        } catch (Exception e16) {
            e = e16;
        }
        a0 a0Var = new a0();
        a0Var.a(wk5.i0.q("*", 40) + " CallStack " + wk5.i0.q("*", 40));
        a0Var.a("time: from=" + objApply + ", from=" + objApply2 + ", duration=" + j16 + "min, count=" + i17);
        synchronized (j0VarC) {
            StringBuilder sb6 = new StringBuilder();
            oh5.o oVar2 = j0VarC.f211382a;
            String line = "counter: java=" + ((AtomicInteger) oVar2.f319915d).get() + ", native=" + ((AtomicInteger) oVar2.f319916e).get() + ", miss=" + ((AtomicInteger) oVar2.f319917f).get();
            kotlin.jvm.internal.o.g(line, "line");
            sb6.append(sb6.length() == 0 ? "" : "\n");
            sb6.append(line);
            String line2 = "threads: ".concat(ph5.n0.e0(((HashMap) j0VarC.f211383b).entrySet(), ", ", null, null, 0, null, i0.f211372d, 30, null));
            kotlin.jvm.internal.o.g(line2, "line");
            sb6.append(sb6.length() == 0 ? "" : "\n");
            sb6.append(line2);
            string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "printer.toString()");
        }
        a0Var.a(string);
        a0Var.a(wk5.i0.q("=", 20));
        a0Var.a(s0Var.h(j0VarC, f17, z17));
        a0Var.a("");
        String strI = s0Var.i(s0Var.c(tidFilter));
        if (strI == null) {
            strI = "null";
        }
        a0Var.a(strI);
        a0Var.a(wk5.i0.q("*", 91));
        if (e != null) {
            a0Var.a("inspect failed: " + e.getMessage());
            a0Var.a(s0Var.d());
        }
        return a0Var.toString();
    }

    public void a() {
        synchronized (g()) {
            g().clear();
        }
        oh5.o oVar = (oh5.o) this.f211438c.getValue();
        AtomicLong atomicLong = (AtomicLong) oVar.f319915d;
        AtomicInteger atomicInteger = (AtomicInteger) oVar.f319916e;
        AtomicLong atomicLong2 = (AtomicLong) oVar.f319917f;
        atomicLong.set(0L);
        atomicInteger.set(0);
        atomicLong2.set(0L);
    }

    public void b(String threadName, int i16, String status, String callStack) {
        kotlin.jvm.internal.o.g(threadName, "threadName");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(callStack, "callStack");
        synchronized (g()) {
            Map mapG = g();
            Integer numValueOf = Integer.valueOf(i16);
            Object arrayList = mapG.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                mapG.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(new oh5.o(threadName, status, callStack));
        }
    }

    public j0 c(List tidFilter) {
        kotlin.jvm.internal.o.g(tidFilter, "tidFilter");
        j0 j0Var = new j0();
        synchronized (g()) {
            if (!g().isEmpty()) {
                Map mapG = g();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : mapG.entrySet()) {
                    if (tidFilter.isEmpty() || tidFilter.contains(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    int iIntValue = ((Number) entry2.getKey()).intValue();
                    for (oh5.o oVar : (List) entry2.getValue()) {
                        j0Var.a((String) oVar.f319915d, iIntValue, (String) oVar.f319917f);
                    }
                }
            }
        }
        return j0Var;
    }

    public String d() {
        Collection collectionI0;
        a0 a0Var = new a0();
        a0Var.a(wk5.i0.q("*", 37) + " CallStack(dump) " + wk5.i0.q("*", 37));
        int i16 = 0;
        for (Object obj : g().entrySet()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iIntValue = ((Number) entry.getKey()).intValue();
            List<oh5.o> list = (List) entry.getValue();
            a0Var.a("dump " + iIntValue + ':');
            for (oh5.o oVar : list) {
                String str = (String) oVar.f319915d;
                String str2 = (String) oVar.f319916e;
                String str3 = (String) oVar.f319917f;
                a0Var.a("\t" + str + '(' + str2 + "):");
                List listE = new wk5.t("\n").e(str3, 0);
                if (listE.isEmpty()) {
                    collectionI0 = ph5.p0.f327427d;
                } else {
                    ListIterator listIterator = listE.listIterator(listE.size());
                    while (listIterator.hasPrevious()) {
                        if (!(((String) listIterator.previous()).length() == 0)) {
                            collectionI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    collectionI0 = ph5.p0.f327427d;
                }
                Object[] array = collectionI0.toArray(new String[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                for (String str4 : (String[]) array) {
                    a0Var.a("\t\t-" + str4);
                }
            }
            if (i16 < g().size() - 1) {
                a0Var.a(wk5.i0.q("=", 20));
            }
            i16 = i17;
        }
        a0Var.a(wk5.i0.q("*", 91));
        return a0Var.toString();
    }

    public Map f(boolean z16) {
        LinkedHashMap linkedHashMap;
        boolean z17;
        String str;
        Object next;
        String str2;
        synchronized (g()) {
            Set<Map.Entry> setEntrySet = g().entrySet();
            int iC = ph5.b1.c(ph5.d0.q(setEntrySet, 10));
            if (iC < 16) {
                iC = 16;
            }
            linkedHashMap = new LinkedHashMap(iC);
            for (Map.Entry entry : setEntrySet) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                List listV0 = (List) entry.getValue();
                if (!z16) {
                    listV0 = ph5.n0.v0(listV0);
                }
                Integer numValueOf = Integer.valueOf(iIntValue);
                Iterator it = listV0.iterator();
                while (true) {
                    z17 = true;
                    str = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (wk5.i0.n("R", (String) ((oh5.o) next).f319916e, true)) {
                        break;
                    }
                }
                oh5.o oVar = (oh5.o) next;
                if (oVar != null && (str2 = (String) oVar.f319917f) != null) {
                    if (str2.length() <= 0) {
                        z17 = false;
                    }
                    if (z17) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("RUNNING(");
                        sb6.append(z16 ? "first" : "last");
                        sb6.append(')');
                        str2 = sb6.toString() + (this.f211442g.c(str2) ? " " : "\n") + str2;
                    }
                    str = str2;
                }
                linkedHashMap.put(numValueOf, str);
            }
        }
        return linkedHashMap;
    }

    public final Map g() {
        return (Map) this.f211440e.getValue();
    }

    public String h(j0 analyzer, float f16, boolean z16) {
        String string;
        kotlin.jvm.internal.o.g(analyzer, "analyzer");
        if (f16 <= 0 || f16 >= 1) {
            throw new IllegalArgumentException("err args: " + f16 + ", " + z16);
        }
        synchronized (analyzer) {
            AtomicInteger atomicInteger = new AtomicInteger(0);
            AtomicInteger atomicInteger2 = new AtomicInteger(0);
            a0 a0Var = new a0();
            f0 f0Var = new f0(a0Var, atomicInteger2, analyzer, f16, z16);
            Iterator it = ph5.n0.D0(analyzer.f211384c, new v()).iterator();
            while (it.hasNext()) {
                f0Var.a((z) it.next(), 0, analyzer.f211385d, 40);
            }
            String string2 = a0Var.toString();
            a0 a0Var2 = new a0();
            atomicInteger.set(((ArrayList) analyzer.f(analyzer.f211384c)).size());
            StringBuilder sb6 = new StringBuilder();
            sb6.append("samples=");
            sb6.append(analyzer.f211385d);
            sb6.append(", nodes=");
            sb6.append(atomicInteger.get());
            sb6.append(", skip=");
            sb6.append(atomicInteger2.get());
            sb6.append('(');
            sb6.append(atomicInteger.get() > 0 ? String.valueOf(fi5.d.b((atomicInteger2.get() * 100.0f) / atomicInteger.get())) : "_");
            sb6.append("%)");
            a0Var2.a(sb6.toString());
            a0Var2.a("");
            a0Var2.a(string2);
            string = a0Var2.toString();
        }
        return string;
    }

    public String i(j0 analyzer) {
        String str;
        Object next;
        kotlin.jvm.internal.o.g(analyzer, "analyzer");
        synchronized (analyzer) {
            Iterator it = ((ArrayList) analyzer.e(analyzer.f211384c)).iterator();
            str = null;
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iD = analyzer.d((z) next);
                    do {
                        Object next2 = it.next();
                        int iD2 = analyzer.d((z) next2);
                        if (iD < iD2) {
                            next = next2;
                            iD = iD2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            z zVar = (z) next;
            if (zVar != null) {
                Iterator it5 = ((ArrayList) analyzer.f(analyzer.f211384c)).iterator();
                int i16 = 0;
                while (it5.hasNext()) {
                    i16 += ((z) it5.next()).f211475a;
                }
                int iD3 = analyzer.d(zVar);
                StringBuilder sb6 = new StringBuilder();
                sb6.append("HOTTEST_PATH(");
                sb6.append(analyzer.f211385d);
                sb6.append('|');
                Object[] objArr = new Object[1];
                float f16 = iD3 * 100.0f;
                if (i16 < 1) {
                    i16 = 1;
                }
                objArr[0] = Float.valueOf(f16 / i16);
                String str2 = String.format("%.2f%%", Arrays.copyOf(objArr, 1));
                kotlin.jvm.internal.o.f(str2, "java.lang.String.format(this, *args)");
                sb6.append(str2);
                sb6.append(')');
                str = sb6.toString() + '\n' + analyzer.h(zVar);
            }
        }
        return str;
    }

    public String j(int i16, boolean z16) {
        synchronized (g()) {
            List<oh5.o> listV0 = (List) g().get(Integer.valueOf(i16));
            if (listV0 != null) {
                if (!z16) {
                    listV0 = ph5.n0.v0(listV0);
                }
                for (oh5.o oVar : listV0) {
                    String str = (String) oVar.f319916e;
                    String str2 = (String) oVar.f319917f;
                    boolean z17 = true;
                    if (wk5.i0.n("R", str, true)) {
                        if (str2.length() <= 0) {
                            z17 = false;
                        }
                        if (z17) {
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append("RUNNING(");
                            sb6.append(z16 ? "first" : "last");
                            sb6.append(')');
                            str2 = sb6.toString() + (this.f211442g.c(str2) ? " " : "\n") + str2;
                        }
                        return str2;
                    }
                }
            }
            return null;
        }
    }

    public boolean k() {
        boolean z16;
        synchronized (g()) {
            z16 = this.f211436a > 0;
        }
        return z16;
    }

    public void l(long j16, List tidList) {
        kotlin.jvm.internal.o.g(tidList, "tidList");
        if (!tidList.isEmpty()) {
            if (k()) {
                throw new IllegalStateException("Already sampling!");
            }
            oh5.g gVar = f211435i;
            ((AtomicInteger) gVar.getValue()).getAndIncrement();
            ((AtomicLong) ((oh5.o) this.f211438c.getValue()).f319915d).set(System.currentTimeMillis());
            vi.j.c("Matrix.CallStackSampler", "#sampling " + ((AtomicInteger) gVar.getValue()).get() + ": intervalMs=" + j16 + ", threads=" + tidList, new Object[0]);
            synchronized (g()) {
                ((List) this.f211437b.getValue()).clear();
                ((List) this.f211437b.getValue()).addAll(tidList);
                this.f211443h.postDelayed((Runnable) this.f211439d.getValue(), j16);
                this.f211436a = j16;
            }
        }
    }

    public void m() {
        synchronized (g()) {
            if (!k()) {
                throw new IllegalStateException("Already stopped!");
            }
            oh5.o oVar = (oh5.o) this.f211438c.getValue();
            AtomicLong atomicLong = (AtomicLong) oVar.f319915d;
            AtomicInteger atomicInteger = (AtomicInteger) oVar.f319916e;
            AtomicLong atomicLong2 = (AtomicLong) oVar.f319917f;
            atomicLong2.set(System.currentTimeMillis());
            vi.j.c("Matrix.CallStackSampler", "#stop " + ((AtomicInteger) f211435i.getValue()).get() + ": duration=" + ((atomicLong2.get() - atomicLong.get()) / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL) + "min, count=" + atomicInteger.get() + ", stacks=" + g().size(), new Object[0]);
            ((List) this.f211437b.getValue()).clear();
            this.f211443h.removeCallbacks((Runnable) this.f211439d.getValue());
            this.f211436a = 0L;
        }
    }
}
