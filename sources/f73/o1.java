package f73;

import android.content.Context;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import sf2.d3;
import sf2.j5;
import xm2.j7;
import xm2.o9;

/* loaded from: classes14.dex */
public final class o1 {

    /* renamed from: a */
    public final kotlinx.coroutines.x0 f226475a;

    /* renamed from: b */
    public q2 f226476b;

    /* renamed from: c */
    public boolean f226477c;

    /* renamed from: d */
    public Context f226478d;

    /* renamed from: e */
    public zi2.l f226479e;

    /* renamed from: f */
    public DataBuffer f226480f;

    /* renamed from: g */
    public j7 f226481g;

    /* renamed from: h */
    public ConcurrentHashMap f226482h;

    /* renamed from: i */
    public long f226483i;

    /* renamed from: j */
    public final CopyOnWriteArrayList f226484j;

    /* renamed from: k */
    public final CopyOnWriteArrayList f226485k;

    /* renamed from: l */
    public final b1 f226486l;

    public o1() {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        this.f226475a = kotlinx.coroutines.y0.a(kotlinx.coroutines.internal.b0.f293133a);
        this.f226484j = new CopyOnWriteArrayList();
        this.f226485k = new CopyOnWriteArrayList();
        this.f226486l = new b1();
    }

    public static final void a(o1 o1Var) {
        String videoMediaId;
        Object next;
        ConcurrentHashMap concurrentHashMap = o1Var.f226482h;
        if (concurrentHashMap == null) {
            kotlin.jvm.internal.o.o("sourceLife");
            throw null;
        }
        p0 p0Var = (p0) concurrentHashMap.get(Long.valueOf(o1Var.f226483i));
        if (p0Var == null) {
            return;
        }
        o0 o0Var = p0Var.f226492b;
        int i16 = o0Var.f226471d;
        zi2.l lVar = o1Var.f226479e;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("model");
            throw null;
        }
        int i17 = lVar.f445029b;
        int i18 = lVar.f445030c;
        StringBuilder sb6 = new StringBuilder("checkPlayFeed pos:");
        sb6.append(i16);
        sb6.append(' ');
        sb6.append(o0Var);
        sb6.append(" checkRange[");
        sb6.append(Math.max(0, i16 - i17));
        sb6.append(", ");
        int i19 = i16 + i18;
        DataBuffer dataBuffer = o1Var.f226480f;
        if (dataBuffer == null) {
            kotlin.jvm.internal.o.o(oa.b.SOURCE);
            throw null;
        }
        sb6.append(Math.min(i19, dataBuffer.size()));
        sb6.append(", ] ");
        m2.j("StrategyAsyncMonitor", sb6.toString(), null);
        j7 j7Var = o1Var.f226481g;
        if (j7Var == null) {
            kotlin.jvm.internal.o.o("videoCore");
            throw null;
        }
        Context context = o1Var.f226478d;
        if (context == null) {
            kotlin.jvm.internal.o.o("context");
            throw null;
        }
        o9 o9VarF3 = ((FinderVideoRecycler) j7Var.f424994h).F3(context);
        FinderThumbPlayerProxy finderThumbPlayerProxy = o9VarF3 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) o9VarF3 : null;
        if (finderThumbPlayerProxy == null || (videoMediaId = finderThumbPlayerProxy.getVideoMediaId()) == null) {
            return;
        }
        boolean zJ0 = dl2.w.c(dl2.w.f214876a, videoMediaId, false, false, false, 10, null).J0();
        boolean zK = w6.k(p0Var.f226493c.f226541b);
        if (zJ0 && zK) {
            return;
        }
        s64.r rVarGa = ((na0.z) ((oa0.s) bv4.n0.c(oa0.s.class))).ga();
        rVarGa.getClass();
        if (rVarGa.f352323a.containsKey(videoMediaId)) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = o1Var.f226484j;
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((j1) next).f226438a.f226491a.getItemId() == p0Var.f226491a.getItemId()) {
                    break;
                }
            }
        }
        j1 j1Var = (j1) next;
        if (j1Var != null) {
            j1Var.f226439b++;
        } else {
            j1Var = new j1(p0Var, 0);
            copyOnWriteArrayList.add(j1Var);
        }
        m2.e("StrategyAsyncMonitor", "Async.handleCheckFail " + j1Var, null);
    }

    public static final void b(o1 o1Var) {
        ConcurrentHashMap concurrentHashMap = o1Var.f226482h;
        if (concurrentHashMap == null) {
            kotlin.jvm.internal.o.o("sourceLife");
            throw null;
        }
        p0 p0Var = (p0) concurrentHashMap.get(Long.valueOf(o1Var.f226483i));
        if (p0Var == null) {
            return;
        }
        o0 o0Var = p0Var.f226492b;
        int i16 = o0Var.f226471d;
        zi2.l lVar = o1Var.f226479e;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("model");
            throw null;
        }
        int i17 = lVar.f445029b;
        int i18 = lVar.f445030c;
        StringBuilder sb6 = new StringBuilder("checkPreloadFeed pos:");
        sb6.append(i16);
        sb6.append(' ');
        sb6.append(o0Var);
        sb6.append(" checkRange[");
        sb6.append(Math.max(0, i16 - i17));
        sb6.append(", ");
        int i19 = i16 + i18;
        DataBuffer dataBuffer = o1Var.f226480f;
        if (dataBuffer == null) {
            kotlin.jvm.internal.o.o(oa.b.SOURCE);
            throw null;
        }
        sb6.append(Math.min(i19, dataBuffer.size()));
        sb6.append("] ");
        m2.j("StrategyAsyncMonitor", sb6.toString(), null);
        j7 j7Var = o1Var.f226481g;
        if (j7Var == null) {
            kotlin.jvm.internal.o.o("videoCore");
            throw null;
        }
        Context context = o1Var.f226478d;
        if (context == null) {
            kotlin.jvm.internal.o.o("context");
            throw null;
        }
        o9 o9VarF3 = ((FinderVideoRecycler) j7Var.f424994h).F3(context);
        FinderThumbPlayerProxy finderThumbPlayerProxy = o9VarF3 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) o9VarF3 : null;
        if (finderThumbPlayerProxy == null) {
            return;
        }
        DataBuffer dataBuffer2 = o1Var.f226480f;
        if (dataBuffer2 == null) {
            kotlin.jvm.internal.o.o(oa.b.SOURCE);
            throw null;
        }
        List listT0 = ph5.n0.T0(dataBuffer2);
        ConcurrentHashMap concurrentHashMap2 = o1Var.f226482h;
        if (concurrentHashMap2 == null) {
            kotlin.jvm.internal.o.o("sourceLife");
            throw null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i26 = 0;
        for (int i27 = i16 - 1; i26 < i17 && i27 >= 0; i27--) {
            j5 j5Var = (j5) ((ArrayList) listT0).get(i27);
            if (d(j5Var) != null) {
                p0 p0Var2 = (p0) concurrentHashMap2.get(Long.valueOf(j5Var.getItemId()));
                if (p0Var2 != null) {
                    linkedHashMap.put(Long.valueOf(j5Var.getItemId()), p0Var2);
                }
                i26++;
            }
        }
        int i28 = 0;
        while (true) {
            i16++;
            if (i28 >= i18) {
                break;
            }
            ArrayList arrayList = (ArrayList) listT0;
            if (i16 >= arrayList.size()) {
                break;
            }
            j5 j5Var2 = (j5) arrayList.get(i16);
            if (d(j5Var2) != null) {
                p0 p0Var3 = (p0) concurrentHashMap2.get(Long.valueOf(j5Var2.getItemId()));
                if (p0Var3 != null) {
                    linkedHashMap.put(Long.valueOf(j5Var2.getItemId()), p0Var3);
                }
                i28++;
            }
        }
        StringBuilder sb7 = new StringBuilder("checkPreloadFeed player:");
        sb7.append(finderThumbPlayerProxy.getFTPPTag());
        sb7.append(" list: ");
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList2.add(((p0) ((Map.Entry) it.next()).getValue()).toString());
        }
        sb7.append(ph5.n0.e0(arrayList2, " ", null, null, 0, null, null, 62, null));
        sb7.append(" context:");
        Context context2 = o1Var.f226478d;
        if (context2 == null) {
            kotlin.jvm.internal.o.o("context");
            throw null;
        }
        sb7.append(context2);
        m2.j("StrategyAsyncMonitor", sb7.toString(), null);
        if (finderThumbPlayerProxy.isPlaying()) {
            xm2.u bufferProgressConsumer = finderThumbPlayerProxy.getBufferProgressConsumer();
            if (bufferProgressConsumer != null && bufferProgressConsumer.f425209f) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((Number) entry.getKey()).longValue() == o1Var.f226483i) {
                        return;
                    }
                    if (((p0) entry.getValue()).f226497g.f226552a && !((p0) entry.getValue()).f226497g.f226553b) {
                        return;
                    }
                    d3 d3VarC = dl2.w.c(dl2.w.f214876a, ((p0) entry.getValue()).f226493c.f226540a, false, false, false, 10, null);
                    boolean zJ0 = d3VarC.J0();
                    boolean zK = w6.k(((p0) entry.getValue()).f226493c.f226541b);
                    if (!zJ0 || !zK) {
                        if (d3VarC.field_cacheSize < ((p0) entry.getValue()).f226497g.f226555d.f226557a || !zK) {
                            c(o1Var, l1.f226448d, (p0) entry.getValue(), "target:[" + ((p0) entry.getValue()).f226498h.f226555d.f226557a + ", " + ((p0) entry.getValue()).f226498h.f226555d.f226558b + "]result:[" + d3VarC.field_cacheSize + "]isExist:" + zK);
                            return;
                        }
                    }
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (((Number) entry2.getKey()).longValue() == o1Var.f226483i) {
                        return;
                    }
                    if (((p0) entry2.getValue()).f226498h.f226552a && !((p0) entry2.getValue()).f226498h.f226553b) {
                        return;
                    }
                    d3 d3VarC2 = dl2.w.c(dl2.w.f214876a, ((p0) entry2.getValue()).f226493c.f226540a, false, false, false, 10, null);
                    boolean zJ02 = d3VarC2.J0();
                    boolean zK2 = w6.k(((p0) entry2.getValue()).f226493c.f226541b);
                    if (!zJ02 || !zK2) {
                        float fCeil = (float) Math.ceil((d3VarC2.field_cacheSize * 100.0f) / d3VarC2.field_totalSize);
                        if (fCeil < ((p0) entry2.getValue()).f226498h.f226555d.f226558b || !zK2) {
                            c(o1Var, l1.f226449e, (p0) entry2.getValue(), "target:[" + ((p0) entry2.getValue()).f226498h.f226555d.f226557a + ", " + ((p0) entry2.getValue()).f226498h.f226555d.f226558b + "]result:[" + d3VarC2.field_cacheSize + ", " + fCeil + "]isExist:" + zK2 + " cacheState:" + d3VarC2.field_state);
                            return;
                        }
                    }
                }
            }
        }
    }

    public static final void c(o1 o1Var, l1 l1Var, p0 p0Var, String str) {
        Object next;
        Iterator it = o1Var.f226485k.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            k1 k1Var = (k1) next;
            if (k1Var.f226443b.f226491a.getItemId() == p0Var.f226491a.getItemId() && k1Var.f226442a == l1Var) {
                break;
            }
        }
        k1 k1Var2 = (k1) next;
        if (k1Var2 != null) {
            k1Var2.f226444c++;
        } else {
            k1Var2 = new k1(l1Var, p0Var, 0, str);
            o1Var.f226485k.add(k1Var2);
        }
        m2.e("StrategyAsyncMonitor", "async.handleCheckFail " + k1Var2, null);
    }

    public static final j5 d(j5 j5Var) {
        FinderItem feedObject;
        if (j5Var.h() == 4) {
            boolean z16 = j5Var instanceof BaseFinderFeed;
            BaseFinderFeed baseFinderFeed = z16 ? (BaseFinderFeed) j5Var : null;
            if ((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || !feedObject.isUrlValid()) ? false : true) {
                BaseFinderFeed baseFinderFeed2 = z16 ? (BaseFinderFeed) j5Var : null;
                if (baseFinderFeed2 != null && baseFinderFeed2.getNeedToPreload()) {
                    return j5Var;
                }
            }
        }
        return null;
    }

    public final void e() {
        q2 q2Var;
        if (this.f226477c) {
            return;
        }
        m2.j("StrategyAsyncMonitor", "startMonitorAsync", null);
        q2 q2Var2 = this.f226476b;
        boolean z16 = false;
        if (q2Var2 != null && q2Var2.a()) {
            z16 = true;
        }
        if (z16 && (q2Var = this.f226476b) != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f226476b = kotlinx.coroutines.l.d(this.f226475a, null, null, new n1(this, null), 3, null);
        this.f226477c = true;
    }

    public final void f() {
        m2.j("StrategyAsyncMonitor", "stopMonitor isLooping:" + this.f226477c, null);
        q2 q2Var = this.f226476b;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f226477c = false;
    }
}
