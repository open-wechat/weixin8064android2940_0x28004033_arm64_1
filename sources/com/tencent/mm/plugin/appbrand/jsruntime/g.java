package com.tencent.mm.plugin.appbrand.jsruntime;

import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;
import com.tencent.mm.appbrand.v8.IJSRuntime$Config;
import com.tencent.mm.sdk.platformtools.m2;
import fk.t3;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class g extends b {
    public g() {
        super(null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.b
    public fk.p G0(IJSRuntime$Config iJSRuntime$Config) {
        boolean z16 = fk.x.f230164a;
        return new t3(iJSRuntime$Config);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.b
    public fk.q0 H0(fk.p pVar, int i16) {
        fk.a aVar = (fk.a) pVar;
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = aVar.f229927l;
        m2.j("MicroMsg.AbstractJSRuntime", "createMainContext, contextTag: %d, mainContextSnapshotIndex: %d", numValueOf, Integer.valueOf(i17));
        return CreateSnapshotResult.Success.INVALID_CONTEXT_INDEX != i17 ? new fk.q0(aVar, aVar.b(), new fk.g(aVar, i16, i17)) : new fk.q0(aVar, aVar.b(), new fk.d(aVar, i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.n, com.tencent.mm.plugin.appbrand.jsruntime.v
    public void releaseDirectByteBuffer(ByteBuffer byteBuffer) {
    }

    public g(String str, byte[] bArr) {
        super(new IJSRuntime$Config(str, bArr));
    }
}
