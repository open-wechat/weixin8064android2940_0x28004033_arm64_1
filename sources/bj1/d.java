package bj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class d {
    public boolean a(byte[] bArr, int i16, int i17) {
        String str = e.f16432i;
        if (bArr == null || i16 < 0 || 7 > i17 || bArr.length < i17 + i16) {
            m2.e("bj1.e", "data input error", null);
            return false;
        }
        byte b16 = bArr[i16];
        byte b17 = bArr[i16 + 1];
        byte b18 = bArr[i16 + 2];
        byte b19 = bArr[i16 + 3];
        byte b26 = bArr[i16 + 4];
        byte b27 = bArr[i16 + 5];
        byte b28 = bArr[i16 + 6];
        return true;
    }
}
