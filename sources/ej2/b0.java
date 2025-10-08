package ej2;

import android.os.SystemClock;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import ph5.n0;

/* loaded from: classes12.dex */
public class b0 {

    /* renamed from: a */
    public final zi2.l f221743a;

    /* renamed from: b */
    public final ReentrantLock f221744b;

    /* renamed from: c */
    public final HashMap f221745c;

    /* renamed from: d */
    public final LinkedList f221746d;

    /* renamed from: e */
    public String f221747e;

    /* renamed from: f */
    public final ConcurrentLinkedQueue f221748f;

    /* renamed from: g */
    public final String f221749g;

    /* renamed from: h */
    public final AtomicBoolean f221750h;

    public b0(zi2.l model, String sceneTag) {
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(sceneTag, "sceneTag");
        this.f221743a = model;
        this.f221744b = new ReentrantLock();
        this.f221745c = new HashMap();
        this.f221746d = new LinkedList();
        this.f221747e = "";
        a20.f118939a.p1();
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.f221748f = concurrentLinkedQueue;
        this.f221749g = "FVPW1_" + sceneTag + '_' + hashCode();
        concurrentLinkedQueue.add(new i(this));
        this.f221750h = new AtomicBoolean(false);
    }

    public final dj2.m a(String str, boolean z16, String str2) {
        return (dj2.m) g("cancel", new s(this, str, z16, str2));
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x02b3 A[Catch: all -> 0x02fc, TRY_LEAVE, TryCatch #4 {all -> 0x02fc, blocks: (B:208:0x0279, B:210:0x028f, B:209:0x0280, B:217:0x02b3), top: B:237:0x01cb }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(dj2.m r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 781
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ej2.b0.b(dj2.m):int");
    }

    public LinkedList c(LinkedList preloadList) {
        kotlin.jvm.internal.o.g(preloadList, "preloadList");
        List listT0 = n0.T0(preloadList);
        LinkedList linkedList = new LinkedList();
        LinkedList<dj2.m> linkedList2 = (LinkedList) g("cancelWaitingTask", new u(this, null));
        g("mergePreload", new y(preloadList, this, listT0, linkedList, linkedList2));
        boolean zIsEmpty = preloadList.isEmpty();
        String str = this.f221749g;
        if (zIsEmpty) {
            m2.j(str, "[mergePreload] preloadList is empty!", null);
        } else {
            StringBuilder sb6 = new StringBuilder("[mergePreload] -> \n");
            for (dj2.m mVar : linkedList2) {
                sb6.append("(-) ");
                sb6.append(mVar);
                sb6.append("\n");
            }
            Iterator it = ((ArrayList) listT0).iterator();
            while (it.hasNext()) {
                dj2.m mVar2 = (dj2.m) it.next();
                if (preloadList.contains(mVar2)) {
                    sb6.append("(+) ");
                    sb6.append(mVar2);
                    sb6.append("\n");
                } else {
                    sb6.append("(~) ");
                    sb6.append(mVar2);
                    sb6.append("\n");
                }
            }
            m2.j(str, sb6.toString(), null);
        }
        return preloadList;
    }

    public void d() {
        LinkedList linkedList = new LinkedList();
        g("onClearAll", new z(linkedList, this));
        m2.j(this.f221749g, "[onClearAll] " + linkedList, null);
    }

    public final void e() {
        g("pollWaiting", new a0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.LinkedList f(s64.b r44, com.tencent.mm.plugin.finder.storage.FeedData r45, java.util.List r46, int r47) {
        /*
            Method dump skipped, instructions count: 1087
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ej2.b0.f(s64.b, com.tencent.mm.plugin.finder.storage.FeedData, java.util.List, int):java.util.LinkedList");
    }

    public final Object g(String str, di5.a aVar) {
        String str2 = this.f221749g;
        long jUptimeMillis = SystemClock.uptimeMillis();
        ReentrantLock reentrantLock = this.f221744b;
        reentrantLock.lock();
        try {
            return aVar.invoke();
        } finally {
            reentrantLock.unlock();
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            if (jUptimeMillis2 > 100) {
                m2.s(str2, "[syncLock] tag=" + str + " so slow! cost=" + jUptimeMillis2 + "ms", null);
            }
        }
    }
}
