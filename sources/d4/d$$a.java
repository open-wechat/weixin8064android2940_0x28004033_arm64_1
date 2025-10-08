package d4;

import java.util.Comparator;

/* loaded from: classes3.dex */
public final /* synthetic */ class d$$a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = (byte[]) obj2;
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i16 = 0; i16 < bArr.length; i16++) {
            byte b16 = bArr[i16];
            byte b17 = bArr2[i16];
            if (b16 != b17) {
                return b16 - b17;
            }
        }
        return 0;
    }
}
