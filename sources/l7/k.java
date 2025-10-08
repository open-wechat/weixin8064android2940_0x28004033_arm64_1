package l7;

import java.io.File;
import java.net.Socket;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class k {

    /* renamed from: a */
    public final AtomicInteger f296299a = new AtomicInteger(0);

    /* renamed from: b */
    public final String f296300b;

    /* renamed from: c */
    public volatile e f296301c;

    /* renamed from: d */
    public final b f296302d;

    /* renamed from: e */
    public final c f296303e;

    public k(String str, c cVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        str.getClass();
        this.f296300b = str;
        cVar.getClass();
        this.f296303e = cVar;
        this.f296302d = new j(str, copyOnWriteArrayList);
    }

    public final e a() {
        c cVar = this.f296303e;
        o7.b bVar = cVar.f296278d;
        n7.b bVar2 = cVar.f296279e;
        String str = this.f296300b;
        e eVar = new e(new l(str, bVar, bVar2), new m7.b(new File(cVar.f296275a, ((m7.i) cVar.f296276b).a(str)), cVar.f296277c));
        eVar.f296287k = this.f296302d;
        return eVar;
    }

    public void b(d dVar, Socket socket) {
        synchronized (this) {
            this.f296301c = this.f296301c == null ? a() : this.f296301c;
        }
        try {
            this.f296299a.incrementAndGet();
            this.f296301c.f(dVar, socket);
            synchronized (this) {
                if (this.f296299a.decrementAndGet() <= 0) {
                    this.f296301c.d();
                    this.f296301c = null;
                }
            }
        } catch (Throwable th6) {
            synchronized (this) {
                if (this.f296299a.decrementAndGet() <= 0) {
                    this.f296301c.d();
                    this.f296301c = null;
                }
                throw th6;
            }
        }
    }
}
