package js4;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f284056a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f284057b;

    public q(SparseArray sparseArray, byte[] bArr) {
        this.f284056a = sparseArray;
        this.f284057b = bArr;
    }

    public static q a(SparseArray sparseArray, InputStream inputStream, int i16) {
        try {
            byte[] bArr = new byte[i16];
            if (inputStream.read(bArr, 0, i16) != i16) {
                m2.e("MicroMsg.language.StringArraysCollection", "[cpan] newPluralsConllection failed. data length no equal.", null);
            }
            return new q(sparseArray, bArr);
        } catch (IOException e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.language.StringArraysCollection", "[cpan] newPluralsConllection failed:%s", c4.c(e16));
            return null;
        }
    }
}
