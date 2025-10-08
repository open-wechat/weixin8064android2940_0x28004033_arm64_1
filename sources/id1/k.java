package id1;

import ai5.v;
import android.os.Process;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkg$Info;
import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appcache.v3;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;
import zc1.e0;

/* loaded from: classes8.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h8 f269321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaPkg$Info f269322e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxaPkg$Info f269323f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f269324g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f269325h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f269326i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f269327m;

    public k(h8 h8Var, WxaPkg$Info wxaPkg$Info, WxaPkg$Info wxaPkg$Info2, m mVar, String str, int i16, String str2) {
        this.f269321d = h8Var;
        this.f269322e = wxaPkg$Info;
        this.f269323f = wxaPkg$Info2;
        this.f269324g = mVar;
        this.f269325h = str;
        this.f269326i = i16;
        this.f269327m = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Process.setThreadPriority(-4);
        ArrayList arrayList = new ArrayList();
        InputStream inputStreamC = this.f269321d.c(this.f269322e.f71029e);
        if (inputStreamC != null) {
            Reader inputStreamReader = new InputStreamReader(inputStreamC, wk5.c.f393260a);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                Iterator it = v.b(bufferedReader).iterator();
                while (it.hasNext()) {
                    try {
                        arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                    } catch (Exception e16) {
                        m2.n("MicroMsg.Appbrand.WasmCacheService", e16, "readline precompile.txt", new Object[0]);
                    }
                }
                ai5.b.a(bufferedReader, null);
            } finally {
            }
        }
        if (arrayList.size() == 0) {
            m2.j("MicroMsg.Appbrand.WasmCacheService", "func list empty, abort", null);
            return;
        }
        m2.j("MicroMsg.Appbrand.WasmCacheService", "wasm fileName: %s!!", this.f269323f.f71029e);
        e0 e0Var = new e0();
        h8 h8Var = this.f269321d;
        String fileName = this.f269323f.f71029e;
        kotlin.jvm.internal.o.f(fileName, "fileName");
        v3.c(h8Var, fileName, e0Var);
        String fileName2 = this.f269323f.f71029e;
        kotlin.jvm.internal.o.f(fileName2, "fileName");
        String strSubstring = fileName2.substring(1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        m mVar = this.f269324g;
        String appId = this.f269325h;
        int i16 = this.f269326i;
        String packageMD5 = this.f269327m;
        Object value = e0Var.f443487a;
        kotlin.jvm.internal.o.f(value, "value");
        ByteBuffer byteBuffer = (ByteBuffer) value;
        i iVar = new i(this.f269324g, this.f269325h);
        mVar.getClass();
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(packageMD5, "packageMD5");
        ConcurrentHashMap concurrentHashMap = m.f269333i;
        if (concurrentHashMap.contains(appId)) {
            m2.e("MicroMsg.Appbrand.WasmCacheService", "already added task for appId: %s", appId);
        } else {
            e eVar = new e(appId, i16, packageMD5, byteBuffer, strSubstring, iVar, arrayList);
            concurrentHashMap.put(appId, eVar);
            if (concurrentHashMap.size() > 1) {
                m2.j("MicroMsg.Appbrand.WasmCacheService", "more than 1 task, pending for appId: %s", appId);
            } else {
                m2.j("MicroMsg.Appbrand.WasmCacheService", "create task for appId: %s", appId);
                mVar.aa(eVar);
            }
        }
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(d0.clicfg_android_appbrand_wasm_precompile_cache_timeout, 10000);
        m2.j("MicroMsg.Appbrand.WasmCacheService", "set compile timeout: %d", Integer.valueOf(iSa));
        ((t0) t0.f344539d).j(new j(this.f269324g, this.f269325h), iSa);
    }
}
