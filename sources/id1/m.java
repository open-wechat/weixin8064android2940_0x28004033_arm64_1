package id1;

import bv4.w;
import com.tencent.mm.appbrand.v8.IJSRuntime$Config;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityWasmCachePrecompileStruct;
import com.tencent.mm.plugin.appbrand.jsruntime.d2;
import com.tencent.mm.plugin.appbrand.jsruntime.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import yr.q3;

@cv4.b
/* loaded from: classes8.dex */
public final class m extends w implements q3 {

    /* renamed from: e, reason: collision with root package name */
    public static final c f269329e = new c(null);

    /* renamed from: f, reason: collision with root package name */
    public static final String f269330f = w6.i(d2.a(), true);

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f269331g = oh5.h.a(b.f269298d);

    /* renamed from: h, reason: collision with root package name */
    public static final ConcurrentHashMap f269332h = new ConcurrentHashMap();

    /* renamed from: i, reason: collision with root package name */
    public static final ConcurrentHashMap f269333i = new ConcurrentHashMap();

    /* renamed from: m, reason: collision with root package name */
    public static final oh5.g f269334m = oh5.h.a(a.f269297d);

    /* renamed from: n, reason: collision with root package name */
    public static final String f269335n = u1.a();

    /* renamed from: d, reason: collision with root package name */
    public final di5.r f269336d = new l(this);

    public final void aa(e eVar) {
        String str = f269330f;
        if (str == null) {
            m2.e("MicroMsg.Appbrand.WasmCacheService", "cache path is nil, abort", null);
            return;
        }
        List list = eVar.f269309g;
        ByteBuffer byteBufferAllocateDirect = list != null ? ByteBuffer.allocateDirect(list.size() * 4) : null;
        if (byteBufferAllocateDirect != null) {
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        }
        List list2 = eVar.f269309g;
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (byteBufferAllocateDirect != null) {
                    byteBufferAllocateDirect.putInt(iIntValue);
                }
            }
        }
        WeAppQualityWasmCachePrecompileStruct weAppQualityWasmCachePrecompileStruct = new WeAppQualityWasmCachePrecompileStruct();
        weAppQualityWasmCachePrecompileStruct.f59912d = weAppQualityWasmCachePrecompileStruct.b("AppId", eVar.f269303a, true);
        weAppQualityWasmCachePrecompileStruct.f59913e = eVar.f269304b;
        weAppQualityWasmCachePrecompileStruct.f59914f = eVar.f269306d.capacity();
        weAppQualityWasmCachePrecompileStruct.f59917i = list2 != null ? list2.size() : 0L;
        f[] fVarArr = f.f269310d;
        weAppQualityWasmCachePrecompileStruct.f59918j = 1;
        IJSRuntime$Config iJSRuntime$Config = new IJSRuntime$Config();
        iJSRuntime$Config.f51290a = f269335n;
        iJSRuntime$Config.f51293d = null;
        iJSRuntime$Config.f51295f = "0";
        iJSRuntime$Config.f51296g = true;
        iJSRuntime$Config.f51298i = true;
        iJSRuntime$Config.f51299j = false;
        iJSRuntime$Config.f51300k = "RuntimeTWasmCacheService";
        com.tencent.mm.plugin.appbrand.jsruntime.g gVar = new com.tencent.mm.plugin.appbrand.jsruntime.g(iJSRuntime$Config);
        gVar.E0(new h(gVar, eVar, str, byteBufferAllocateDirect, weAppQualityWasmCachePrecompileStruct));
    }
}
