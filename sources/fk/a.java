package fk;

import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import com.eclipsesource.mmv8.MultiContextV8;
import com.eclipsesource.mmv8.V8ScriptException;
import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;
import com.eclipsesource.mmv8.utils.MemoryManager;
import com.tencent.mm.appbrand.v8.IJSRuntime$Config;
import com.tencent.mm.appbrand.v8.NativeBufferJNI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public abstract class a implements p {

    /* renamed from: x */
    public static final AtomicInteger f229913x = new AtomicInteger(0);

    /* renamed from: y */
    public static Runnable f229914y = new b();

    /* renamed from: z */
    public static n f229915z = new c();

    /* renamed from: a */
    public MultiContextV8 f229916a;

    /* renamed from: b */
    public r f229917b;

    /* renamed from: c */
    public CountDownLatch f229918c;

    /* renamed from: d */
    public MemoryManager f229919d;

    /* renamed from: e */
    public w3 f229920e;

    /* renamed from: f */
    public u f229921f;

    /* renamed from: g */
    public final String f229922g;

    /* renamed from: h */
    public final String f229923h;

    /* renamed from: i */
    public byte[] f229924i;

    /* renamed from: j */
    public final String f229925j;

    /* renamed from: k */
    public final boolean f229926k;

    /* renamed from: l */
    public final int f229927l;

    /* renamed from: m */
    public final boolean f229928m;

    /* renamed from: n */
    public final boolean f229929n;

    /* renamed from: p */
    public final boolean f229931p;

    /* renamed from: q */
    public final boolean f229932q;

    /* renamed from: s */
    public final SparseArray f229934s;

    /* renamed from: t */
    public final ConcurrentLinkedQueue f229935t;

    /* renamed from: u */
    public final ConcurrentLinkedQueue f229936u;

    /* renamed from: v */
    public final IJSRuntime$Config f229937v;

    /* renamed from: o */
    public volatile int f229930o = -1;

    /* renamed from: r */
    public int f229933r = 0;

    /* renamed from: w */
    public final boolean[] f229938w = new boolean[1];

    public a(IJSRuntime$Config iJSRuntime$Config) throws InterruptedException {
        this.f229922g = "RuntimeLooper";
        this.f229927l = CreateSnapshotResult.Success.INVALID_CONTEXT_INDEX;
        if (iJSRuntime$Config != null) {
            if (!TextUtils.isEmpty(iJSRuntime$Config.f51290a)) {
                iJSRuntime$Config.f51290a = w6.i(iJSRuntime$Config.f51290a, true);
            }
            this.f229923h = iJSRuntime$Config.f51290a;
            this.f229924i = iJSRuntime$Config.f51293d;
            this.f229925j = iJSRuntime$Config.f51291b;
            this.f229926k = iJSRuntime$Config.f51292c;
            this.f229927l = iJSRuntime$Config.f51294e;
            this.f229931p = iJSRuntime$Config.useNativeBufferJNI();
            this.f229929n = iJSRuntime$Config.f51297h;
            this.f229932q = iJSRuntime$Config.f51298i;
            this.f229921f = iJSRuntime$Config.f51304o;
            if (!x8.K0(iJSRuntime$Config.f51300k)) {
                this.f229922g = iJSRuntime$Config.f51300k;
            }
            this.f229928m = iJSRuntime$Config.f51302m;
        } else {
            this.f229931p = false;
            this.f229932q = false;
        }
        this.f229937v = iJSRuntime$Config == null ? new IJSRuntime$Config() : iJSRuntime$Config;
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(this.f229931p);
        objArr[1] = Boolean.valueOf(this.f229932q);
        objArr[2] = iJSRuntime$Config != null ? iJSRuntime$Config.toString() : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "<init> hy: use native buffer: %b, hasGlobalTimer: %b, config: %s", objArr);
        this.f229934s = new SparseArray();
        this.f229935t = new ConcurrentLinkedQueue();
        this.f229936u = new ConcurrentLinkedQueue();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f229918c = new CountDownLatch(1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "startLooper: " + hashCode(), null);
        new e(this, String.format(Locale.US, "JS%s#%d", this.f229922g, Integer.valueOf(f229913x.getAndIncrement())), countDownLatch).start();
        try {
            countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "init latch.await InterruptedException:%s", e16);
        }
    }

    public abstract void a();

    public u b() {
        if (this.f229921f == null) {
            if (this.f229931p) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "hy: start load native buffer jni", null);
                this.f229921f = new NativeBufferJNI();
            } else {
                this.f229921f = new x2();
            }
        }
        return this.f229921f;
    }

    public final void c() throws InterruptedException {
        if (this.f229917b == null && this.f229918c != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "scheduleToJSThread but looper null", null);
            try {
                this.f229918c.await(30000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "scheduleToJSThread latch.await InterruptedException:%s", e16);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "scheduleToJSThread but looper assigned", null);
        }
        if (this.f229917b == null) {
            f229914y.run();
            if (this.f229917b == null) {
                throw new IllegalStateException("JSRuntime not ready!");
            }
        }
    }

    public abstract r d();

    public abstract MultiContextV8 e();

    public final void f(V8ScriptException v8ScriptException) {
        com.tencent.mm.plugin.appbrand.jsruntime.s sVar;
        synchronized (this.f229934s) {
            sVar = (com.tencent.mm.plugin.appbrand.jsruntime.s) this.f229934s.get(v8ScriptException.getContextTag());
        }
        if (sVar != null) {
            sVar.a(v8ScriptException.getJSMessage(), v8ScriptException.getJSStackTrace());
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AbstractJSRuntime", "publishJSException jsHandler null %s", v8ScriptException);
        }
    }

    public void g() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "quit() JsRuntime[%d]", Integer.valueOf(hashCode()));
        this.f229917b.quit();
        f229915z.a(this);
        this.f229930o = -1;
    }

    public void h(Runnable runnable, boolean z16) {
        c();
        this.f229917b.j(runnable, z16);
    }

    public void i(int i16) throws SecurityException, IllegalArgumentException {
        int i17 = this.f229930o;
        if (i17 > 0) {
            try {
                Process.setThreadPriority(i17, i16);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AbstractJSRuntime", e16, "setThreadPriority priority=%d tid=%d", Integer.valueOf(i16), Integer.valueOf(i17));
            }
        }
    }
}
