package wb4;

import com.tencent.wxmm.v2encoder;

/* loaded from: classes12.dex */
public abstract class l {
    public static byte[] a(byte[] bArr, int i16, int i17, int i18) {
        byte[] bArr2 = new byte[bArr.length + 44];
        int length = bArr.length;
        long j16 = length + 36;
        long j17 = ((i17 * i16) * i18) / 8;
        System.arraycopy(new byte[]{82, 73, 70, 70, (byte) (j16 & 255), (byte) ((j16 >> 8) & 255), (byte) ((j16 >> 16) & 255), (byte) ((j16 >> 24) & 255), 87, 65, 86, 69, 102, 109, 116, 32, v2encoder.enumCODEC_vcodec2, 0, 0, 0, 1, 0, (byte) i16, 0, (byte) (i17 & 255), (byte) ((i17 >> 8) & 255), (byte) ((i17 >> 16) & 255), (byte) ((i17 >> 24) & 255), (byte) (j17 & 255), (byte) ((j17 >> 8) & 255), (byte) ((j17 >> 16) & 255), (byte) ((j17 >> 24) & 255), (byte) ((i16 * i18) / 8), 0, (byte) i18, 0, 100, 97, 116, 97, (byte) (length & 255), (byte) ((length >> 8) & 255), (byte) ((length >> 16) & 255), (byte) ((length >> 24) & 255)}, 0, bArr2, 0, 44);
        System.arraycopy(bArr, 0, bArr2, 44, bArr.length);
        return bArr2;
    }
}
