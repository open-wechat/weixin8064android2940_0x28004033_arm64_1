package m42;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final g1 f302373a;

    /* renamed from: b, reason: collision with root package name */
    public final q3 f302374b;

    /* renamed from: c, reason: collision with root package name */
    public final String f302375c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f302376d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f302377e;

    /* renamed from: f, reason: collision with root package name */
    public final List f302378f;

    /* renamed from: g, reason: collision with root package name */
    public int f302379g;

    /* renamed from: h, reason: collision with root package name */
    public final List f302380h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f302381i;

    public q(g1 karaInfoManager, q3 handler) {
        kotlin.jvm.internal.o.g(karaInfoManager, "karaInfoManager");
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f302373a = karaInfoManager;
        this.f302374b = handler;
        this.f302375c = "FinderKaraInfoManager.Business";
        this.f302376d = new AtomicBoolean(false);
        this.f302377e = new ConcurrentHashMap();
        this.f302378f = Collections.synchronizedList(new LinkedList());
        this.f302380h = Collections.synchronizedList(new LinkedList());
        this.f302381i = new AtomicBoolean(false);
        handler.post(new n(this));
    }

    public final int a(String tabKey) {
        int i16;
        kotlin.jvm.internal.o.g(tabKey, "tabKey");
        List businessSeq = this.f302378f;
        kotlin.jvm.internal.o.f(businessSeq, "businessSeq");
        synchronized (businessSeq) {
            List businessSeq2 = this.f302378f;
            kotlin.jvm.internal.o.f(businessSeq2, "businessSeq");
            Iterator it = businessSeq2.iterator();
            i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (kotlin.jvm.internal.o.b((String) it.next(), tabKey)) {
                    break;
                }
                i16++;
            }
        }
        return i16;
    }

    public final int b(List tabKeyList) {
        int i16;
        kotlin.jvm.internal.o.g(tabKeyList, "tabKeyList");
        Iterator it = tabKeyList.iterator();
        do {
            i16 = -1;
            if (!it.hasNext()) {
                return -1;
            }
            String str = (String) it.next();
            List businessSeq = this.f302378f;
            kotlin.jvm.internal.o.f(businessSeq, "businessSeq");
            synchronized (businessSeq) {
                List businessSeq2 = this.f302378f;
                kotlin.jvm.internal.o.f(businessSeq2, "businessSeq");
                Iterator it5 = businessSeq2.iterator();
                int i17 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    if (kotlin.jvm.internal.o.b((String) it5.next(), str)) {
                        i16 = i17;
                        break;
                    }
                    i17++;
                }
            }
        } while (i16 < 0);
        return i16;
    }

    public final void c() {
        int i16 = 0;
        if (this.f302376d.compareAndSet(false, true)) {
            ConcurrentHashMap concurrentHashMap = this.f302377e;
            List businessSeq = this.f302378f;
            kotlin.jvm.internal.o.f(businessSeq, "businessSeq");
            List labelBusiness = this.f302380h;
            kotlin.jvm.internal.o.f(labelBusiness, "labelBusiness");
            e(concurrentHashMap, businessSeq, labelBusiness);
            if (!concurrentHashMap.isEmpty()) {
                Iterator it = concurrentHashMap.entrySet().iterator();
                int i17 = 0;
                while (it.hasNext()) {
                    int iIntValue = ((Number) ((Map.Entry) it.next()).getValue()).intValue();
                    l[] lVarArr = l.f302355d;
                    if (iIntValue == 1) {
                        i17++;
                    }
                }
                i16 = i17;
            }
            this.f302379g = i16;
            m2.j(this.f302375c, "init businessCnt=" + this.f302379g + ",businessSeq=" + businessSeq, null);
        }
    }

    public final int d(boolean z16) {
        if (z16) {
            l[] lVarArr = l.f302355d;
            return 1;
        }
        l[] lVarArr2 = l.f302355d;
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(java.util.concurrent.ConcurrentHashMap r12, java.util.List r13, java.util.List r14) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m42.q.e(java.util.concurrent.ConcurrentHashMap, java.util.List, java.util.List):void");
    }
}
