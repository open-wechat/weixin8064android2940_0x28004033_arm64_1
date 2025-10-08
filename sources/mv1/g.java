package mv1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes10.dex */
public class g extends e {
    public g(long j16, int i16, int i17, byte[] bArr) {
        super(j16, i16, i17, bArr);
        m2.j("MicroMsg.exdevice.ExDeviceCmdSendDataToManufacturer", "ExDeviceCmdSendDataToManufacturer deviceId = " + j16 + " seq = " + i16 + " cmdId = " + i17, null);
    }

    @Override // mv1.e
    public com.tencent.mm.protobuf.f d(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            m2.e("MicroMsg.exdevice.ExDeviceCmdSendDataToManufacturer", "data is null", null);
            return null;
        }
        sv1.k kVar = new sv1.k();
        try {
            kVar.parseFrom(bArr);
            this.f307300e = kVar;
            m2.j("MicroMsg.exdevice.ExDeviceCmdSendDataToManufacturer", "SendDataToManufacturerSvrRequest cmd has been received", null);
            return kVar;
        } catch (IOException e16) {
            m2.e("MicroMsg.exdevice.ExDeviceCmdSendDataToManufacturer", "SendDataToManufacturerSvrRequest.parseFrom Failed!!! %s", e16.getMessage());
            m2.n("MicroMsg.exdevice.ExDeviceCmdSendDataToManufacturer", e16, "", new Object[0]);
            return null;
        }
    }

    public void e(int i16, String str, byte[] bArr) {
        m2.j("MicroMsg.exdevice.ExDeviceCmdSendDataToManufacturer", "setSendDataToManufacturerResponse ret = " + i16 + str, null);
        sv1.l lVar = new sv1.l();
        sv1.e eVar = new sv1.e();
        this.f307298c = eVar;
        eVar.f359322d = i16;
        eVar.f359323e = str;
        lVar.f359342d = eVar;
        if (bArr == null) {
            bArr = new byte[0];
        }
        lVar.f359345e = new com.tencent.mm.protobuf.g(bArr, 0, bArr.length);
        this.f307299d = lVar;
        this.f307297b = (short) 20002;
    }
}
