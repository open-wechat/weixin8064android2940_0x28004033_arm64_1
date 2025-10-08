package js4;

import android.util.SparseIntArray;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    public final SparseIntArray f284068a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f284069b;

    public s(SparseIntArray sparseIntArray, byte[] bArr) {
        this.f284068a = sparseIntArray;
        this.f284069b = bArr;
    }

    public static s a(SparseIntArray sparseIntArray, InputStream inputStream, int i16) {
        byte[] bArr = new byte[i16];
        try {
            if (inputStream.read(bArr, 0, i16) != i16) {
                m2.e("MicroMsg.language.StringsCollection", "[cpan] newStringsCollection failed. data length no equal.", null);
            }
            return new s(sparseIntArray, bArr);
        } catch (IOException e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.language.StringsCollection", "[cpan] newStringsCollection failed. %s", c4.c(e16));
            return null;
        }
    }
}
