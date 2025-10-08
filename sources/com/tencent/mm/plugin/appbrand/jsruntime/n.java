package com.tencent.mm.plugin.appbrand.jsruntime;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import com.eclipsesource.mmv8.MultiContextV8;
import com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding;
import com.tencent.mm.sdk.platformtools.m2;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes8.dex */
public abstract class n implements r, v, k0, f0, b0, l0, w, h0, i0 {

    /* renamed from: d */
    public d1 f79104d;

    /* renamed from: e */
    public AppBrandJsBridgeBinding f79105e;

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public long B() {
        return ((fk.a) h0()).f229916a.getUVLoopPtr();
    }

    public void C0(r rVar, String str) {
        if (!(rVar instanceof n)) {
            Object[] objArr = new Object[1];
            objArr[0] = rVar == null ? null : rVar.getClass().getName();
            m2.e("MicroMsg.AppBrandJ2V8Context", "shareObject with unsupported implementation %s", objArr);
        } else {
            fk.q0 q0VarX0 = x0();
            fk.q0 q0VarX02 = ((n) rVar).x0();
            q0VarX0.getClass();
            ((fk.a) q0VarX0.f230072b).h(new fk.v0(q0VarX0, str, q0VarX02), false);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public void D(d1 d1Var) {
        this.f79104d = d1Var;
    }

    public void D0(int i16) {
        ((fk.j0) x0().f230075e).b(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public void E(int i16) throws SecurityException, IllegalArgumentException {
        ((fk.a) h0()).i(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public long L() {
        return x0().e().getPtr();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public d1 M() {
        return this.f79104d;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public int P() {
        return x0().f230073c.generateId();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public long Q() {
        return ((fk.a) h0()).f229916a.getIsolatePtr();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void T(URL url, String str, String str2, int i16, String str3, ValueCallback valueCallback) {
        j jVar = valueCallback == null ? null : new j(this, valueCallback);
        fk.q0 q0VarX0 = x0();
        String string = url != null ? url.toString() : null;
        q0VarX0.getClass();
        ((fk.a) q0VarX0.f230072b).h(new fk.g1(q0VarX0, jVar, i16, str3, string, str, str2), false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void W(URL url, String str, ValueCallback valueCallback) {
        if (url == null) {
            evaluateJavascript(str, valueCallback);
            return;
        }
        i iVar = valueCallback == null ? null : new i(this, valueCallback);
        fk.q0 q0VarX0 = x0();
        String string = url.toString();
        q0VarX0.getClass();
        ((fk.a) q0VarX0.f230072b).h(new fk.f1(q0VarX0, iVar, str, string), false);
    }

    public int X(int i16) {
        fk.n0 n0Var = (fk.n0) x0().f230074d;
        int iAddAndGet = n0Var.f230050a.addAndGet(1);
        fk.m0 m0Var = new fk.m0(i16, n0Var.f230052c);
        ((HashMap) n0Var.f230051b).put(Integer.valueOf(iAddAndGet), m0Var);
        m2.j("MicroMsg.SharedV8ArrayBufferMgr", "create capacity:%d, id:%d", Integer.valueOf(i16), Integer.valueOf(iAddAndGet));
        return iAddAndGet;
    }

    public void Z(int i16) {
        HashMap map = (HashMap) ((fk.n0) x0().f230074d).f230051b;
        if (!map.containsKey(Integer.valueOf(i16))) {
            m2.s("MicroMsg.SharedV8ArrayBufferMgr", "destroy: id %d not exist", Integer.valueOf(i16));
            return;
        }
        m2.j("MicroMsg.SharedV8ArrayBufferMgr", "destroy id:%d", Integer.valueOf(i16));
        fk.m0 m0Var = (fk.m0) map.get(Integer.valueOf(i16));
        ((fk.a) m0Var.f230040a.f230072b).h(new fk.l0(m0Var), false);
        map.remove(Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public void a() {
        ((fk.a) h0()).f229917b.a();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public void a0(int i16, ByteBuffer byteBuffer) {
        x0().f230073c.setBuffer(i16, byteBuffer);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void addJavascriptInterface(Object obj, String str) {
        fk.q0 q0VarX0 = x0();
        q0VarX0.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((fk.a) q0VarX0.f230072b).h(new fk.t0(q0VarX0, obj, str, JavascriptInterface.class), false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public void bufferStoreBindTo(long j16, long j17) {
        x0().f230073c.bufferStoreBindTo(j16, j17);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public void c0(final ArrayList arrayList, final String str, final Runnable runnable) {
        final fk.q0 q0VarX0 = x0();
        q0VarX0.getClass();
        ((fk.a) q0VarX0.f230072b).h(new Runnable() { // from class: fk.q0$$b
            @Override // java.lang.Runnable
            public final void run() {
                q0VarX0.e().batchCompileAndGenCodeCacheForScripts(arrayList, str);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        }, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public boolean d() {
        return ((fk.a) h0()).f229917b.d();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void destroy() {
        ((fk.a) h0()).h(new k(this), false);
        x0().c();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public String e() {
        return ((fk.a) h0()).f229917b.e();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.c0
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        x0().d(str, valueCallback == null ? null : new h(this, valueCallback));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public boolean h() {
        return ((fk.a) h0()).f229917b.f();
    }

    public abstract fk.p h0();

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public void i(boolean z16) {
        ((fk.a) h0()).f229917b.i(z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public void j(Runnable runnable, boolean z16) {
        fk.a aVar = (fk.a) h0();
        aVar.c();
        aVar.f229917b.g(runnable, 0L, z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public void p0(URL url, String str, String str2, int i16, String str3, fk.j1 j1Var) {
        fk.q0 q0VarX0 = x0();
        String string = url == null ? null : url.toString();
        q0VarX0.getClass();
        ((fk.a) q0VarX0.f230072b).h(new fk.g1(q0VarX0, j1Var, i16, str3, string, str, str2), false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.k0
    public void pause() {
        fk.a aVar = (fk.a) h0();
        aVar.f229917b.pause();
        fk.a.f229915z.b(aVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.f0
    public void post(Runnable runnable) {
        j(runnable, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public void precompile(final String str, final String str2) {
        final fk.q0 q0VarX0 = x0();
        q0VarX0.getClass();
        ((fk.a) q0VarX0.f230072b).h(new Runnable() { // from class: fk.q0$$c
            @Override // java.lang.Runnable
            public final void run() {
                q0VarX0.e().precompile(str, str2);
            }
        }, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public void q0(ArrayList arrayList, String str, fk.j1 j1Var) {
        x0().b(arrayList, str, j1Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public u r0(Class cls) {
        if (cls.isInstance(this)) {
            return this;
        }
        return null;
    }

    public void releaseDirectByteBuffer(ByteBuffer byteBuffer) {
        x0().f230073c.releaseDirectByteBuffer(byteBuffer);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.k0
    public void resume() {
        fk.a aVar = (fk.a) h0();
        aVar.f229917b.resume();
        fk.a.f229915z.c(aVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public void saveEntryPagePathToCachePath() {
        final fk.q0 q0VarX0 = x0();
        q0VarX0.getClass();
        ((fk.a) q0VarX0.f230072b).h(new Runnable() { // from class: fk.q0$$d
            @Override // java.lang.Runnable
            public final void run() {
                q0VarX0.e().saveEntryPagePathToCachePath();
            }
        }, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public boolean supportBufferStoreBindTo() {
        return x0().f230073c.supportBufferStoreBindTo();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.v
    public ByteBuffer t0(int i16, boolean z16) {
        return x0().f230073c.getBuffer(i16, z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.l0
    public void w() {
        MultiContextV8 multiContextV8 = ((fk.a) h0()).f229916a;
        if (multiContextV8 != null) {
            multiContextV8.markSnapshotNotNeed();
        }
    }

    public ByteBuffer w0(int i16) {
        HashMap map = (HashMap) ((fk.n0) x0().f230074d).f230051b;
        if (map.containsKey(Integer.valueOf(i16))) {
            return ((fk.m0) map.get(Integer.valueOf(i16))).f230042c;
        }
        m2.s("MicroMsg.SharedV8ArrayBufferMgr", "getBackingStore: id %d not exist", Integer.valueOf(i16));
        return null;
    }

    public abstract fk.q0 x0();
}
