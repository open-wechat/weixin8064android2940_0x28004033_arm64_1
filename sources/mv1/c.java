package mv1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes10.dex */
public class c extends e {
    public c(long j16, int i16, int i17, byte[] bArr) {
        super(j16, i16, i17, bArr);
        m2.j("MicroMsg.exdevice.ExDeviceCmdAuth", "ExDeviceCmdAuth deviceId = " + j16 + " seq = " + i16 + " cmdId = " + i17, null);
    }

    @Override // mv1.e
    public com.tencent.mm.protobuf.f d(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            m2.e("MicroMsg.exdevice.ExDeviceCmdAuth", "paras body is null", null);
            return null;
        }
        sv1.a aVar = new sv1.a();
        try {
            aVar.parseFrom(bArr);
            this.f307300e = aVar;
            m2.j("MicroMsg.exdevice.ExDeviceCmdAuth", "------AuthRequest------ ClientVersion = " + aVar.f359311f + " DeviceName = " + aVar.f359318p + " Language = " + aVar.f359317o + " TimeZone = " + aVar.f359316n, null);
            return aVar;
        } catch (IOException e16) {
            m2.e("MicroMsg.exdevice.ExDeviceCmdAuth", "AuthRequest.parseFrom Failed!!! %s", e16.getMessage());
            m2.n("MicroMsg.exdevice.ExDeviceCmdAuth", e16, "", new Object[0]);
            return null;
        }
    }

    public void e(int i16, String str, byte[] bArr) {
        m2.j("MicroMsg.exdevice.ExDeviceCmdAuth", "------setAuthResponse------ret = " + i16 + "errMsg = " + str, null);
        sv1.b bVar = new sv1.b();
        sv1.e eVar = new sv1.e();
        this.f307298c = eVar;
        eVar.f359322d = i16;
        eVar.f359323e = str;
        bVar.f359342d = eVar;
        bVar.f359319e = com.tencent.mm.protobuf.g.b(bArr);
        this.f307299d = bVar;
        this.f307297b = (short) 20001;
    }
}
