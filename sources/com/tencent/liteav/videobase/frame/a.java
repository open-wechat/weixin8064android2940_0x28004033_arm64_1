package com.tencent.liteav.videobase.frame;

import android.os.SystemClock;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.frame.i;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes13.dex */
public abstract class a<T extends i> {

    /* renamed from: a, reason: collision with root package name */
    private static final long f28286a = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: c, reason: collision with root package name */
    private final Map<InterfaceC0013a, Deque<T>> f28288c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f28289d = false;

    /* renamed from: e, reason: collision with root package name */
    private final com.tencent.liteav.base.b.a f28290e = new com.tencent.liteav.base.b.a(f28286a);

    /* renamed from: f, reason: collision with root package name */
    private final g<T> f28291f = new g(this) { // from class: com.tencent.liteav.videobase.frame.b

        /* renamed from: a, reason: collision with root package name */
        private final a f28292a;

        {
            this.f28292a = this;
        }

        @Override // com.tencent.liteav.videobase.frame.g
        public final void a(i iVar) {
            a.a(this.f28292a, iVar);
        }
    };

    /* renamed from: b, reason: collision with root package name */
    private final String f28287b = null;

    /* renamed from: com.tencent.liteav.videobase.frame.a$a, reason: collision with other inner class name */
    public interface InterfaceC0013a {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(a aVar, i iVar) {
        if (iVar == 0) {
            return;
        }
        synchronized (aVar.f28288c) {
            if (aVar.f28289d) {
                aVar.a((a) iVar);
                return;
            }
            Deque<T> dequeB = aVar.b(aVar.b((a) iVar));
            iVar.updateLastUsedTimestamp(SystemClock.elapsedRealtime());
            dequeB.addFirst(iVar);
            aVar.c();
        }
    }

    private void c() {
        T tPeekLast;
        if (this.f28290e.a()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ArrayList arrayList = new ArrayList();
            synchronized (this.f28288c) {
                for (Deque<T> deque : this.f28288c.values()) {
                    while (!deque.isEmpty() && ((tPeekLast = deque.peekLast()) == null || jElapsedRealtime - tPeekLast.getLastUsedTimestamp() >= f28286a)) {
                        deque.pollLast();
                        arrayList.add(tPeekLast);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a((a<T>) it.next());
            }
        }
    }

    public abstract T a(g<T> gVar, InterfaceC0013a interfaceC0013a);

    public abstract void a(T t16);

    public abstract InterfaceC0013a b(T t16);

    public void b() {
        this.f28289d = true;
        a();
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.f28289d) {
            return;
        }
        LiteavLog.e("FramePool", "%s must call destroy() before finalize()!\n%s", getClass().getName(), this.f28287b);
    }

    private Deque<T> b(InterfaceC0013a interfaceC0013a) {
        Deque<T> deque = this.f28288c.get(interfaceC0013a);
        if (deque != null) {
            return deque;
        }
        LinkedList linkedList = new LinkedList();
        this.f28288c.put(interfaceC0013a, linkedList);
        return linkedList;
    }

    public final T a(InterfaceC0013a interfaceC0013a) {
        T tRemoveFirst;
        synchronized (this.f28288c) {
            Deque<T> dequeB = b(interfaceC0013a);
            tRemoveFirst = !dequeB.isEmpty() ? dequeB.removeFirst() : null;
        }
        c();
        if (tRemoveFirst == null) {
            tRemoveFirst = (T) a(this.f28291f, interfaceC0013a);
        }
        if (tRemoveFirst.retain() != 1) {
            LiteavLog.e("FramePool", "invalid reference count for %s", tRemoveFirst);
        }
        return tRemoveFirst;
    }

    public void a() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f28288c) {
            Iterator<Deque<T>> it = this.f28288c.values().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next());
            }
            this.f28288c.clear();
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            a((a<T>) it5.next());
        }
    }
}
