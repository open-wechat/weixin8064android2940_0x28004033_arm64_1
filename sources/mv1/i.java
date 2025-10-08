package mv1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class i extends k {
    public i(int i16, int i17, long j16) {
        sv1.n nVar = new sv1.n();
        nVar.f359348d = new sv1.c();
        nVar.f359349e = i16;
        nVar.f359350f = i17;
        this.f307299d = nVar;
        this.f307296a = j16;
        this.f307297b = (short) 30002;
    }

    @Override // mv1.d
    public byte[] c() {
        try {
            return this.f307299d.toByteArray();
        } catch (Exception e16) {
            m2.e("MicroMsg.exdevice.ExDeviceCmdSwitchViewPush", "mResp.toByteArray() Failed!!! %s", e16.getMessage());
            return null;
        }
    }
}
