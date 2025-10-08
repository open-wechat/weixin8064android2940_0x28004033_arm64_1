package tq4;

import com.tencent.mm.pointers.PByteArray;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* loaded from: classes11.dex */
public class xg extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public int f366698a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f366699b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f366700c = 0;

    /* renamed from: d, reason: collision with root package name */
    public String f366701d = "";

    /* renamed from: e, reason: collision with root package name */
    public byte[] f366702e = new byte[0];

    @Override // tq4.og
    public int getCmdId() {
        return 8;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 10;
    }

    @Override // tq4.og
    public boolean getShortSupport() {
        return false;
    }

    @Override // tq4.og, tq4.mg
    public boolean isRawData() {
        return true;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(this.f366700c);
            dataOutputStream.writeShort(this.f366701d.getBytes().length);
            dataOutputStream.write(this.f366701d.getBytes());
            dataOutputStream.writeShort(this.f366702e.length);
            dataOutputStream.write(this.f366702e);
            dataOutputStream.close();
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMDirectSend", "direct merge tail failed, err=" + e16.getMessage(), null);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        PByteArray pByteArray = new PByteArray();
        byte[] bArr = new byte[16];
        System.arraycopy(super.getDeviceID().getBytes(), 0, bArr, 0, 15);
        bArr[15] = 0;
        byte[] bArrH = rj.k.h(bArr);
        com.tencent.mm.sdk.platformtools.x8.j(bArrH);
        rj.d.b(pByteArray, byteArray, bArrH);
        byte[] bArr2 = pByteArray.value;
        if (bArr2 == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
            dataOutputStream2.writeByte(this.f366698a);
            dataOutputStream2.writeByte(this.f366699b);
            dataOutputStream2.write(bArr2);
            dataOutputStream2.close();
        } catch (IOException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMDirectSend", "direct merge all failed, err=" + e17.getMessage(), null);
        }
        return byteArrayOutputStream2.toByteArray();
    }
}
