package mv1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class j extends k {
    public j(byte[] bArr, int i16, long j16) {
        sv1.h hVar = new sv1.h();
        hVar.f359338d = new sv1.c();
        hVar.f359339e = new com.tencent.mm.protobuf.g(bArr, 0, bArr.length);
        hVar.f359340f = i16;
        this.f307299d = hVar;
        this.f307296a = j16;
        this.f307297b = (short) 30001;
    }

    @Override // mv1.d
    public byte[] c() {
        nh5.a.d(null, this.f307299d);
        try {
            return this.f307299d.toByteArray();
        } catch (IOException e16) {
            m2.e("MicroMsg.exdevice.ExDevicePushManufacturerSvrSendData", "mResp.toByteArray() Failed!!! %s", e16.getMessage());
            return null;
        }
    }
}
