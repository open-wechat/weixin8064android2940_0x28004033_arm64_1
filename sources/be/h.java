package be;

import android.webkit.ValueCallback;
import com.eclipsesource.mmv8.V8ScriptEvaluateRequest;
import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;
import com.tencent.mm.plugin.appbrand.jsruntime.d1;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.jsruntime.l0;
import com.tencent.mm.plugin.appbrand.jsruntime.s;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.plugin.appbrand.jsruntime.u;
import com.tencent.mm.plugin.appbrand.jsruntime.v;
import com.tencent.mm.plugin.appbrand.jsruntime.x;
import com.tencent.mm.plugin.appbrand.jsruntime.y;
import fk.j1;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class h implements t, v, f0, y, l0 {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandCommonBindingJni f14683d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14684e;

    /* renamed from: f, reason: collision with root package name */
    public final long f14685f;

    /* renamed from: g, reason: collision with root package name */
    public final long f14686g;

    /* renamed from: h, reason: collision with root package name */
    public final long f14687h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f14688i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f14689m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f14690n;

    public h(AppBrandCommonBindingJni commonBinding, int i16, long j16, long j17, long j18) {
        o.g(commonBinding, "commonBinding");
        this.f14683d = commonBinding;
        this.f14684e = i16;
        this.f14685f = j16;
        this.f14686g = j17;
        this.f14687h = j18;
        this.f14688i = new ArrayList();
        this.f14689m = new ArrayList();
        this.f14690n = new ArrayList();
        final a aVar = new a(this);
        commonBinding.postCleanupJobInWorker(i16, new Runnable(aVar) { // from class: be.g

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f14682d;

            {
                o.g(aVar, "function");
                this.f14682d = aVar;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f14682d.invoke();
            }
        });
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public long B() {
        return this.f14687h;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public void D(d1 d1Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public void E(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public long L() {
        return this.f14686g;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public d1 M() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public int P() {
        return this.f14683d.generateBufferId(this.f14684e);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public long Q() {
        return this.f14685f;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void T(URL url, String str, String str2, int i16, String script, ValueCallback valueCallback) {
        o.g(script, "script");
        this.f14683d.evaluateScriptInWorker(script, this.f14684e, new d(valueCallback));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void W(URL url, String script, ValueCallback valueCallback) {
        o.g(script, "script");
        this.f14683d.evaluateScriptInWorker(script, this.f14684e, new c(valueCallback));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public void a0(int i16, ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            this.f14683d.putJavaByteBuffer(this.f14684e, i16, byteBuffer);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void addJavascriptInterface(Object obj, String str) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public void bufferStoreBindTo(long j16, long j17) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void destroy() {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public String e() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.c0
    public void evaluateJavascript(String script, ValueCallback valueCallback) {
        o.g(script, "script");
        this.f14683d.evaluateScriptInWorker(script, this.f14684e, new e(valueCallback));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public boolean h() {
        return this.f14683d.isJsThreadCurrent(this.f14684e);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public void i(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public void j(Runnable r16, boolean z16) {
        o.g(r16, "r");
        this.f14683d.postToJsThreadInWorker(this.f14684e, r16, z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.y
    public void j0(x l16) {
        o.g(l16, "l");
        this.f14690n.add(l16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.y
    public void l0(x xVar, boolean z16) {
        if (xVar == null) {
            return;
        }
        if (z16) {
            this.f14689m.add(xVar);
        } else {
            this.f14688i.add(xVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.c0
    public boolean p() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public void p0(URL url, String str, String str2, int i16, String script, j1 j1Var) {
        o.g(script, "script");
        this.f14683d.evaluateScriptInWorker(script, this.f14684e, new f(j1Var));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public void post(Runnable r16) {
        o.g(r16, "r");
        this.f14683d.postToJsThreadInWorker(this.f14684e, r16, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public void q0(ArrayList scripts, String str, j1 j1Var) {
        o.g(scripts, "scripts");
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        Iterator it = scripts.iterator();
        while (it.hasNext()) {
            V8ScriptEvaluateRequest v8ScriptEvaluateRequest = (V8ScriptEvaluateRequest) it.next();
            if (v8ScriptEvaluateRequest.scriptType == 3) {
                this.f14683d.evaluateScriptInWorker(v8ScriptEvaluateRequest.scriptText, this.f14684e, new b(f0Var, scripts, j1Var));
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.y
    public void r(x xVar) {
        l0(xVar, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public u r0(Class addon) {
        o.g(addon, "addon");
        if (addon.isInstance(this)) {
            return this;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public void releaseDirectByteBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            this.f14683d.releaseDirectBuffer(byteBuffer);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void setJsExceptionHandler(s sVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public boolean supportBufferStoreBindTo() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public ByteBuffer t0(int i16, boolean z16) {
        return this.f14683d.getJSByteBufferAndRemove(this.f14684e, i16, z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public void w() {
    }
}
