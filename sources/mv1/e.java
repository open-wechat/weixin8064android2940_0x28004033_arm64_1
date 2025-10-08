package mv1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes10.dex */
public abstract class e extends d {

    /* renamed from: e */
    public com.tencent.mm.protobuf.f f307300e = null;

    /* renamed from: f */
    public final short f307301f;

    /* renamed from: g */
    public final short f307302g;

    public e(long j16, int i16, int i17, byte[] bArr) {
        this.f307301f = (short) -1;
        this.f307302g = (short) -1;
        m2.j("MicroMsg.exdevice.ExDeviceCmdBaseReqResp", "onDeviceRequest deviceId = " + j16 + " seq = " + i16 + " cmdId = " + i17, null);
        this.f307296a = j16;
        this.f307301f = (short) i17;
        this.f307302g = (short) i16;
        d(bArr);
    }

    @Override // mv1.d
    public final short a() {
        return this.f307302g;
    }

    @Override // mv1.d
    public final short b() {
        return this.f307301f;
    }

    @Override // mv1.d
    public byte[] c() {
        try {
            return this.f307299d.toByteArray();
        } catch (IOException e16) {
            m2.e("MicroMsg.exdevice.ExDeviceCmdBaseReqResp", "mResp.toByteArray() Failed!!! %s", e16.getMessage());
            m2.n("MicroMsg.exdevice.ExDeviceCmdBaseReqResp", e16, "", new Object[0]);
            return null;
        }
    }

    public abstract com.tencent.mm.protobuf.f d(byte[] bArr);
}
