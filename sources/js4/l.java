package js4;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f284050a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f284051b;

    public l(SparseArray sparseArray, byte[] bArr) {
        this.f284050a = sparseArray;
        this.f284051b = bArr;
    }

    public static l b(SparseArray sparseArray, InputStream inputStream, int i16) {
        try {
            byte[] bArr = new byte[i16];
            if (inputStream.read(bArr, 0, i16) != i16) {
                m2.e("MicroMsg.language.PluralsCollection", "[cpan] newPluralsConllection failed. data length no equal.", null);
            }
            return new l(sparseArray, bArr);
        } catch (IOException e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.language.PluralsCollection", "[cpan] newPluralsConllection failed:%s", c4.c(e16));
            return null;
        }
    }

    public String a(int i16, int i17, Object... objArr) {
        String str;
        String str2;
        SparseArray sparseArray = this.f284050a;
        try {
            int iIndexOfKey = sparseArray.indexOfKey(i16);
            if (iIndexOfKey < 0) {
                return null;
            }
            k kVar = (k) sparseArray.valueAt(iIndexOfKey);
            int length = kVar.f284048a.length;
            int i18 = 0;
            for (int i19 = 0; i19 < length; i19++) {
                if (kVar.f284048a[i19] == i17) {
                    i18 = i19;
                }
            }
            int size = sparseArray.size() - 1;
            int[] iArr = kVar.f284049b;
            if (iIndexOfKey <= size) {
                if (i18 >= length - 1) {
                    k kVar2 = (k) sparseArray.valueAt(iIndexOfKey + 1);
                    byte[] bArr = this.f284051b;
                    int i26 = iArr[i18];
                    str2 = new String(bArr, i26, kVar2.f284049b[0] - i26);
                    return (x8.K0(str2) && objArr == null) ? str2 : String.format(str2, objArr);
                }
                byte[] bArr2 = this.f284051b;
                int i27 = iArr[i18];
                str = new String(bArr2, i27, iArr[i18 + 1] - i27);
            } else if (i18 >= length - 1) {
                byte[] bArr3 = this.f284051b;
                int i28 = iArr[i18];
                str = new String(bArr3, i28, bArr3.length - i28);
            } else {
                byte[] bArr4 = this.f284051b;
                int i29 = iArr[i18];
                str = new String(bArr4, i29, iArr[i18 + 1] - i29);
            }
            str2 = str;
            if (x8.K0(str2)) {
            }
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.language.PluralsCollection", "[cpan] getString failed. %s", c4.c(e16));
            return null;
        }
    }
}
