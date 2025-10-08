package id1;

import com.tencent.mm.appbrand.commonjni.TWasmCacheManagerJni;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityWasmCachePrecompileStruct;
import com.tencent.mm.plugin.appbrand.jsruntime.d0;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class h implements d0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.g f269312a;

    /* renamed from: b */
    public final /* synthetic */ e f269313b;

    /* renamed from: c */
    public final /* synthetic */ String f269314c;

    /* renamed from: d */
    public final /* synthetic */ ByteBuffer f269315d;

    /* renamed from: e */
    public final /* synthetic */ WeAppQualityWasmCachePrecompileStruct f269316e;

    public h(com.tencent.mm.plugin.appbrand.jsruntime.g gVar, e eVar, String str, ByteBuffer byteBuffer, WeAppQualityWasmCachePrecompileStruct weAppQualityWasmCachePrecompileStruct) {
        this.f269312a = gVar;
        this.f269313b = eVar;
        this.f269314c = str;
        this.f269315d = byteBuffer;
        this.f269316e = weAppQualityWasmCachePrecompileStruct;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.d0
    public final void a() {
        com.tencent.mm.plugin.appbrand.jsruntime.g gVar = this.f269312a;
        long jQ = gVar.Q();
        long jL = gVar.L();
        TWasmCacheManagerJni tWasmCacheManagerJniA = c.a(m.f269329e);
        e eVar = this.f269313b;
        m.f269332h.put(eVar.f269303a, new d(this.f269312a, tWasmCacheManagerJniA.createTask(jQ, jL, eVar.f269303a, eVar.f269305c, eVar.f269306d, eVar.f269307e, this.f269314c, Runtime.getRuntime().availableProcessors(), this.f269315d), this.f269315d, this.f269316e));
        gVar.j(new g(eVar), false);
    }
}
