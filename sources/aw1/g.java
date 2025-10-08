package aw1;

import com.tencent.mm.plugin.exdevice.model.o3;
import com.tencent.mm.sdk.platformtools.m2;
import yv1.h1;
import yv1.n0;
import yv1.w;

/* loaded from: classes10.dex */
public class g extends o3 {

    /* renamed from: d */
    public final mv1.d f10058d;

    public g(byte[] bArr, int i16, long j16) {
        this.f10058d = new mv1.j(bArr, i16, j16);
    }

    @Override // com.tencent.mm.plugin.exdevice.model.o3
    public boolean a(n0 n0Var, d dVar) {
        w wVarA = h1.a();
        mv1.d dVar2 = this.f10058d;
        if (wVarA.g(dVar2.f307296a)) {
            return new a(dVar2, dVar).b(n0Var);
        }
        m2.s("MicroMsg.exdevice.MMPushManufacturerSvrSendDataLogic", "Service push data to device before it do auth, device id = %d", Long.valueOf(dVar2.f307296a));
        return true;
    }
}
