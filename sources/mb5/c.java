package mb5;

import android.os.SystemClock;
import java.nio.channels.SelectionKey;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import l.n;
import l.p;
import l.t;
import l.w;

/* loaded from: classes11.dex */
public abstract class c implements n {

    /* renamed from: a, reason: collision with root package name */
    public int f303810a;

    /* renamed from: b, reason: collision with root package name */
    public final t f303811b;

    /* renamed from: c, reason: collision with root package name */
    public final p f303812c;

    /* renamed from: d, reason: collision with root package name */
    public SelectionKey f303813d = null;

    /* renamed from: e, reason: collision with root package name */
    public final a f303814e;

    /* renamed from: f, reason: collision with root package name */
    public final c f303815f;

    /* renamed from: g, reason: collision with root package name */
    public List f303816g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f303817h;

    public c(d dVar, t tVar, p pVar, c cVar) {
        this.f303817h = dVar;
        this.f303810a = 0;
        a aVar = new a();
        this.f303814e = aVar;
        this.f303816g = Collections.emptyList();
        if (tVar == null) {
            throw new IllegalArgumentException("lookupContext".concat(" can not be null"));
        }
        if (pVar == null) {
            throw new IllegalArgumentException("dns".concat(" can not be null"));
        }
        aVar.f309755g = SystemClock.elapsedRealtime();
        w wVar = tVar.f294795a;
        aVar.f303804q = wVar.f294832m;
        boolean z16 = wVar.f294831l;
        aVar.f303806s = z16;
        aVar.f303807t = wVar.f294833n;
        this.f303811b = tVar;
        this.f303812c = pVar;
        this.f303815f = cVar;
        if (z16 || dVar.f303818a.c(wVar.f294821b) == null) {
            return;
        }
        this.f303810a = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:16:0x0040, B:18:0x0044, B:25:0x0052, B:27:0x0058, B:28:0x005f, B:30:0x0063, B:31:0x0068, B:23:0x004c), top: B:43:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0052 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:16:0x0040, B:18:0x0044, B:25:0x0052, B:27:0x0058, B:28:0x005f, B:30:0x0063, B:31:0x0068, B:23:0x004c), top: B:43:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:16:0x0040, B:18:0x0044, B:25:0x0052, B:27:0x0058, B:28:0x005f, B:30:0x0063, B:31:0x0068, B:23:0x004c), top: B:43:0x0040 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String[] a() {
        /*
            r6 = this;
            mb5.d r0 = r6.f303817h
            int r1 = r6.f303810a
            r2 = 3
            mb5.a r3 = r6.f303814e
            if (r2 == r1) goto L21
            l.p r0 = r6.f303812c
            l.e r0 = r0.a()
            int r0 = r0.f294781b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "HttpDns(%d) mState is not readable"
            g.b.b(r1, r0)
            java.lang.String[] r0 = r3.f309752d
            return r0
        L21:
            t.a r1 = t.a.f360024d
            l.t r2 = r6.f303811b
            l.w r2 = r2.f294795a
            boolean r4 = r0.d(r2, r3)     // Catch: java.lang.Throwable -> L8d
            if (r4 == 0) goto L3a
            java.lang.String[] r0 = r3.f309752d     // Catch: java.lang.Throwable -> L8d
            t.a r2 = t.a.f360025e
            if (r1 == r2) goto L39
            r6.b()
            r6.f()
        L39:
            return r0
        L3a:
            t.a r4 = r6.e()     // Catch: java.lang.Throwable -> L8d
            if (r4 == r1) goto L4c
            t.a r1 = t.a.f360025e     // Catch: java.lang.Throwable -> L4a
            if (r4 == r1) goto L4c
            java.lang.String[] r1 = r4.f360027b     // Catch: java.lang.Throwable -> L4a
            int r1 = r1.length     // Catch: java.lang.Throwable -> L4a
            if (r1 != 0) goto L52
            goto L4c
        L4a:
            r0 = move-exception
            goto L8b
        L4c:
            int r1 = r3.f303808u     // Catch: java.lang.Throwable -> L4a
            r5 = 200(0xc8, float:2.8E-43)
            if (r1 == r5) goto L58
        L52:
            int r1 = r3.f303808u     // Catch: java.lang.Throwable -> L4a
            r5 = 401(0x191, float:5.62E-43)
            if (r1 != r5) goto L5f
        L58:
            s.j r1 = r0.f303818a     // Catch: java.lang.Throwable -> L4a
            java.lang.String r5 = r2.f294834o     // Catch: java.lang.Throwable -> L4a
            r1.a(r5)     // Catch: java.lang.Throwable -> L4a
        L5f:
            int r1 = r3.f303799i     // Catch: java.lang.Throwable -> L4a
            if (r1 != 0) goto L68
            s.j r0 = r0.f303818a     // Catch: java.lang.Throwable -> L4a
            r0.b(r2, r4)     // Catch: java.lang.Throwable -> L4a
        L68:
            java.lang.String r0 = r4.f360026a     // Catch: java.lang.Throwable -> L4a
            r3.f303801n = r0     // Catch: java.lang.Throwable -> L4a
            java.util.Map r0 = r4.f360028c     // Catch: java.lang.Throwable -> L4a
            r3.f303802o = r0     // Catch: java.lang.Throwable -> L4a
            long r0 = r3.i(r0)     // Catch: java.lang.Throwable -> L4a
            r3.f303803p = r0     // Catch: java.lang.Throwable -> L4a
            java.lang.String[] r0 = r4.f360027b     // Catch: java.lang.Throwable -> L4a
            r3.f309752d = r0     // Catch: java.lang.Throwable -> L4a
            t.a r0 = t.a.f360025e
            if (r4 == r0) goto L84
            r6.b()
            r6.f()
        L84:
            java.lang.String[] r0 = r3.f309752d
            java.lang.String[] r0 = c.a.o(r0, r2)
            return r0
        L8b:
            r1 = r4
            goto L8e
        L8d:
            r0 = move-exception
        L8e:
            t.a r2 = t.a.f360025e
            if (r1 == r2) goto L98
            r6.b()
            r6.f()
        L98:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: mb5.c.a():java.lang.String[]");
    }

    public final void b() {
        if (4 == this.f303810a) {
            return;
        }
        this.f303810a = 4;
        this.f303814e.h();
        s.b bVar = (s.b) this;
        c.a.g(bVar.f351231i);
        bVar.f351235m = null;
        bVar.f351233k = null;
        bVar.f351234l = null;
    }

    public abstract int c();

    public abstract int d();

    public abstract t.a e();

    public final void f() {
        if (4 != this.f303810a) {
            return;
        }
        c cVar = this.f303815f;
        if (cVar != null) {
            cVar.b();
        }
        Iterator it = this.f303816g.iterator();
        while (it.hasNext()) {
            ((c) it.next()).b();
        }
    }
}
