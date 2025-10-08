package vb1;

import android.content.Context;
import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.f0;
import com.tencent.mm.plugin.appbrand.jsapi.g0;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.networking.c0;
import com.tencent.mm.plugin.appbrand.networking.m0;
import com.tencent.mm.plugin.appbrand.utils.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x3;
import h21.o0;
import java.util.Iterator;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicInteger;
import wd1.g2;

/* loaded from: classes8.dex */
public final class h implements com.tencent.mm.plugin.appbrand.jsapi.l, com.tencent.mm.plugin.appbrand.jsapi.auth.g, ia1.u {

    /* renamed from: d, reason: collision with root package name */
    public final y f380752d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsruntime.t f380753e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f380754f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f380755g;

    /* renamed from: h, reason: collision with root package name */
    public final ConcurrentSkipListSet f380756h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f380757i;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicInteger f380758m;

    /* renamed from: n, reason: collision with root package name */
    public final SparseArray f380759n;

    public h(y runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f380752d = runtime;
        this.f380753e = (com.tencent.mm.plugin.appbrand.jsruntime.t) o1.a("MicroMsg.WAMagicBrushFrameJsApiInvokeComponentAdapter.dummyJsRuntime", com.tencent.mm.plugin.appbrand.jsruntime.t.class);
        this.f380754f = oh5.h.a(e.f380749d);
        this.f380755g = oh5.h.a(new f(this));
        this.f380756h = new ConcurrentSkipListSet(d.f380748d);
        this.f380757i = oh5.h.a(new g(this));
        this.f380758m = new AtomicInteger(0);
        this.f380759n = new SparseArray();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public uc.b B(Class cls) {
        if (kotlin.jvm.internal.o.b(cls, c0.class)) {
            return m0.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002d A[Catch: Exception -> 0x0046, TryCatch #1 {Exception -> 0x0046, blocks: (B:12:0x0021, B:18:0x002d, B:20:0x003a, B:21:0x0040), top: B:32:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040 A[Catch: Exception -> 0x0046, TRY_LEAVE, TryCatch #1 {Exception -> 0x0046, blocks: (B:12:0x0021, B:18:0x002d, B:20:0x003a, B:21:0x0040), top: B:32:0x0021 }] */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r4, java.lang.String r5) throws org.json.JSONException {
        /*
            r3 = this;
            android.util.SparseArray r0 = r3.f380759n
            monitor-enter(r0)
            android.util.SparseArray r1 = r3.f380759n     // Catch: java.lang.Throwable -> L51
            int r4 = r1.indexOfKey(r4)     // Catch: java.lang.Throwable -> L51
            if (r4 < 0) goto L1c
            android.util.SparseArray r1 = r3.f380759n     // Catch: java.lang.Throwable -> L51
            java.lang.Object r1 = r1.valueAt(r4)     // Catch: java.lang.Throwable -> L51
            r2 = r1
            di5.l r2 = (di5.l) r2     // Catch: java.lang.Throwable -> L51
            android.util.SparseArray r2 = r3.f380759n     // Catch: java.lang.Throwable -> L51
            r2.removeAt(r4)     // Catch: java.lang.Throwable -> L51
            di5.l r1 = (di5.l) r1     // Catch: java.lang.Throwable -> L51
            goto L1d
        L1c:
            r1 = 0
        L1d:
            monitor-exit(r0)
            r4 = 0
            if (r5 == 0) goto L2a
            int r0 = r5.length()     // Catch: java.lang.Exception -> L46
            if (r0 != 0) goto L28
            goto L2a
        L28:
            r0 = r4
            goto L2b
        L2a:
            r0 = 1
        L2b:
            if (r0 != 0) goto L40
            l23.a0 r0 = new l23.a0     // Catch: java.lang.Exception -> L46
            r0.<init>(r5)     // Catch: java.lang.Exception -> L46
            java.lang.String r5 = "errCode"
            boolean r5 = r0.has(r5)     // Catch: java.lang.Exception -> L46
            if (r5 != 0) goto L4b
            java.lang.String r5 = "errCode"
            r0.put(r5, r4)     // Catch: java.lang.Exception -> L46
            goto L4b
        L40:
            l23.a0 r0 = new l23.a0     // Catch: java.lang.Exception -> L46
            r0.<init>()     // Catch: java.lang.Exception -> L46
            goto L4b
        L46:
            l23.a0 r0 = new l23.a0
            r0.<init>()
        L4b:
            if (r1 == 0) goto L50
            r1.invoke(r0)
        L50:
            return
        L51:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vb1.h.a(int, java.lang.String):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public f0 b(Class cls) {
        if (cls == null) {
            return null;
        }
        if (cls.isAssignableFrom(o0.class)) {
            return this.f380752d.e();
        }
        if (!cls.isAssignableFrom(ia1.a.class)) {
            return null;
        }
        Object value = ((oh5.n) this.f380757i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ia1.a) value;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean c(String str, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        return isRunning();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void d(String str, String str2, int[] iArr) {
        g(str, str2);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void e(String str, String str2, int i16) {
        g(str, str2);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.g
    public com.tencent.mm.plugin.appbrand.jsapi.auth.h f() {
        return (com.tencent.mm.plugin.appbrand.jsapi.auth.l) ((oh5.n) this.f380755g).getValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void g(String event, String str) {
        if (event == null || event.length() == 0) {
            return;
        }
        Iterator it = this.f380756h.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            t91.z zVar = (t91.z) ((k) it.next());
            zVar.getClass();
            kotlin.jvm.internal.o.g(event, "event");
            zVar.e(new t91.j(zVar, event, str));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public String getAppId() {
        return this.f380752d.c();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public r11.b getAppState() {
        int iOrdinal = this.f380752d.f371807a.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return r11.b.FOREGROUND;
        }
        if (iOrdinal == 3) {
            return r11.b.BACKGROUND;
        }
        if (iOrdinal == 4) {
            return r11.b.DESTROYED;
        }
        throw new oh5.j();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public int getComponentId() {
        return hashCode();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public Context getContext() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g2 getDialogContainer() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public t1 getFileSystem() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsapi.k getInterceptor() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsruntime.t getJsRuntime() {
        com.tencent.mm.plugin.appbrand.jsruntime.t dummyJsRuntime = this.f380753e;
        kotlin.jvm.internal.o.f(dummyJsRuntime, "dummyJsRuntime");
        return dummyJsRuntime;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.g
    public com.tencent.mm.plugin.appbrand.jsapi.auth.h h() {
        return (com.tencent.mm.plugin.appbrand.jsapi.auth.f) ((oh5.n) this.f380754f).getValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean isRunning() {
        return (ub1.g.CREATED == this.f380752d.f371807a || ub1.g.DESTROYED == this.f380752d.f371807a) ? false : true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void j(m5 event, int[] iArr) {
        kotlin.jvm.internal.o.g(event, "event");
        g(event.k(), event.o());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void k(Runnable runnable, long j16) {
        x3.i(runnable, j16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g0 m(Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean o(g0 g0Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void p(Runnable runnable) {
        x3.h(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void w(m5 event) {
        kotlin.jvm.internal.o.g(event, "event");
        g(event.k(), event.o());
    }
}
