package id1;

import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityWasmCachePrecompileStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f269319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f269320e;

    public j(m mVar, String str) {
        this.f269319d = mVar;
        this.f269320e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar = m.f269329e;
        this.f269319d.getClass();
        ConcurrentHashMap concurrentHashMap = m.f269332h;
        String str = this.f269320e;
        d dVar = (d) concurrentHashMap.get(str);
        if (dVar != null) {
            m2.j("MicroMsg.Appbrand.WasmCacheService", "timeout stop task for appId: %s", str);
            c.a(m.f269329e).stop(dVar.f269300b);
            WeAppQualityWasmCachePrecompileStruct weAppQualityWasmCachePrecompileStruct = dVar.f269302d;
            if (weAppQualityWasmCachePrecompileStruct == null) {
                return;
            }
            f[] fVarArr = f.f269310d;
            weAppQualityWasmCachePrecompileStruct.f59918j = 3;
        }
    }
}
