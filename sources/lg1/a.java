package lg1;

import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.m2;
import hg1.i;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.CRC32;
import rj.p;
import rj.u;
import zf1.f;

/* loaded from: classes8.dex */
public abstract class a {
    public static int a(byte[] bArr, int i16, short s16, short s17, int i17, int i18, byte[] bArr2, PByteArray pByteArray) throws IOException {
        int value;
        String str = "";
        if (s16 != 1) {
            String str2 = String.format("unpack failed, getVersion:%d", Short.valueOf(s16));
            m2.e("MicroMsg.BakOldPacker", str2, null);
            pByteArray.value = str2.getBytes();
            return -1;
        }
        if (i.f261355n == 1) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(bArr);
                byteArrayOutputStream.write(u.d(i16));
                byteArrayOutputStream.write(new byte[]{(byte) ((s16 >> 8) & 255), (byte) (s16 & 255)});
                byteArrayOutputStream.write(new byte[]{(byte) ((s17 >> 8) & 255), (byte) (s17 & 255)});
                byteArrayOutputStream.write(u.d(i17));
                byteArrayOutputStream.write(u.d(0));
                byteArrayOutputStream.write(bArr2);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArrayOutputStream.toByteArray());
                value = (int) crc32.getValue();
            } catch (IOException e16) {
                m2.n("MicroMsg.BakOldPacker", e16, "", new Object[0]);
                value = 0;
            }
            if (i18 != value) {
                CRC32 crc322 = new CRC32();
                crc322.update(bArr2);
                for (int length = bArr2.length > 100 ? bArr2.length - 100 : 0; length < bArr2.length; length++) {
                    str = str + Integer.toHexString(bArr2[length] & 255) + " ";
                }
                m2.e("MicroMsg.BakOldPacker", "dump errBuf: %s", str);
                String str3 = String.format("unpack failed--calcSum:%d, getfromPcMgr:%d, seq:%d, type:%d, size:%d, just buf.crc:%d, last 100 bytes:%s", Integer.valueOf(value), Integer.valueOf(i18), Integer.valueOf(i16), Short.valueOf(s17), Integer.valueOf(i17), Integer.valueOf((int) crc322.getValue()), str);
                m2.e("MicroMsg.BakOldPacker", str3, null);
                pByteArray.value = str3.getBytes();
                return -2;
            }
        }
        pByteArray.value = (s17 == 1 || s17 == 2) ? bArr2 : p.b(bArr2, f.f444531h);
        return 0;
    }
}
