package id1;

import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityWasmCachePrecompileStruct;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsruntime.g f269299a;

    /* renamed from: b, reason: collision with root package name */
    public final long f269300b;

    /* renamed from: c, reason: collision with root package name */
    public final ByteBuffer f269301c;

    /* renamed from: d, reason: collision with root package name */
    public final WeAppQualityWasmCachePrecompileStruct f269302d;

    public d(com.tencent.mm.plugin.appbrand.jsruntime.g jsEngine, long j16, ByteBuffer byteBuffer, WeAppQualityWasmCachePrecompileStruct weAppQualityWasmCachePrecompileStruct) {
        kotlin.jvm.internal.o.g(jsEngine, "jsEngine");
        this.f269299a = jsEngine;
        this.f269300b = j16;
        this.f269301c = byteBuffer;
        this.f269302d = weAppQualityWasmCachePrecompileStruct;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f269299a, dVar.f269299a) && this.f269300b == dVar.f269300b && kotlin.jvm.internal.o.b(this.f269301c, dVar.f269301c) && kotlin.jvm.internal.o.b(this.f269302d, dVar.f269302d);
    }

    public int hashCode() {
        int iHashCode = ((this.f269299a.hashCode() * 31) + Long.hashCode(this.f269300b)) * 31;
        ByteBuffer byteBuffer = this.f269301c;
        int iHashCode2 = (iHashCode + (byteBuffer == null ? 0 : byteBuffer.hashCode())) * 31;
        WeAppQualityWasmCachePrecompileStruct weAppQualityWasmCachePrecompileStruct = this.f269302d;
        return iHashCode2 + (weAppQualityWasmCachePrecompileStruct != null ? weAppQualityWasmCachePrecompileStruct.hashCode() : 0);
    }

    public String toString() {
        return "TaskData(jsEngine=" + this.f269299a + ", task=" + this.f269300b + ", funcList=" + this.f269301c + ", reportStruct=" + this.f269302d + ')';
    }
}
