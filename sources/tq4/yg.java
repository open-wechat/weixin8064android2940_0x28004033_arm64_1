package tq4;

import com.tencent.mm.pointers.PByteArray;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;

/* loaded from: classes11.dex */
public class yg extends pg implements ng {

    /* renamed from: c, reason: collision with root package name */
    public String f366706c = "";

    /* renamed from: a, reason: collision with root package name */
    public String f366704a = "";

    /* renamed from: b, reason: collision with root package name */
    public byte[] f366705b = new byte[0];

    public final byte[] a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length < 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMDirectSend", "parse all failed, empty buf", null);
            return null;
        }
        byte[] bArr2 = new byte[bArr.length - 2];
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
            dataInputStream.readByte();
            dataInputStream.readByte();
            dataInputStream.readFully(bArr2);
            byteArrayInputStream.close();
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMDirectSend", "direct parse all failed, err=" + e16.getMessage(), null);
        }
        return bArr2;
    }

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) throws IOException {
        byte[] bArr2 = new byte[16];
        System.arraycopy(this.f366706c.getBytes(), 0, bArr2, 0, 15);
        bArr2[15] = 0;
        byte[] bArrH = rj.k.h(bArr2);
        com.tencent.mm.sdk.platformtools.x8.j(bArrH);
        PByteArray pByteArray = new PByteArray();
        if (rj.d.a(pByteArray, a(bArr), bArrH) != 0) {
            byte[] bArr3 = new byte[16];
            for (int i16 = 0; i16 < 16; i16++) {
                bArr3[i16] = 0;
            }
            if (rj.d.a(pByteArray, a(bArr), bArr3) != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMDirectSend", "decrypting from buffer using key=%s error", com.tencent.mm.sdk.platformtools.x8.j(bArrH));
                return -1;
            }
        }
        byte[] bArr4 = pByteArray.value;
        if (bArr4 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMDirectSend", "parse tail failed, empty buf", null);
        } else {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr4));
                dataInputStream.readInt();
                int i17 = dataInputStream.readShort();
                if (i17 < 0) {
                    throw new IOException("sender empty");
                }
                byte[] bArr5 = new byte[i17];
                dataInputStream.readFully(bArr5);
                this.f366704a = new String(bArr5);
                int i18 = dataInputStream.readShort();
                if (i18 < 0) {
                    throw new IOException("content empty");
                }
                byte[] bArr6 = new byte[i18];
                this.f366705b = bArr6;
                dataInputStream.readFully(bArr6);
                int length = this.f366705b.length;
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMDirectSend", "direct parse all failed, err=" + e16.getMessage(), null);
            }
        }
        return 0;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 8;
    }

    @Override // tq4.pg, tq4.ng
    public boolean isRawData() {
        return true;
    }
}
