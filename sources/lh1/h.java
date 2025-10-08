package lh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f298106a = new h();

    public final kh1.f a(r6 srcFile, r6 destFile, kh1.d dVar) throws Exception {
        o.g(srcFile, "srcFile");
        o.g(destFile, "destFile");
        Exception e16 = null;
        for (int i16 = 1; i16 < 4; i16++) {
            try {
                InputStream inputStreamD = w6.D(srcFile);
                o.f(inputStreamD, "openRead(...)");
                Exception e17 = null;
                for (int i17 = 1; i17 < 4; i17++) {
                    try {
                        OutputStream outputStreamI = w6.I(destFile);
                        o.f(outputStreamI, "openWrite(...)");
                        try {
                            kh1.a.f289460a.a(inputStreamD, outputStreamI, dVar, 131072);
                            ai5.b.a(outputStreamI, null);
                            ai5.b.a(inputStreamD, null);
                            return kh1.f.f289465e;
                        } finally {
                        }
                    } catch (Exception e18) {
                        e17 = e18;
                        try {
                            m2.e("DirectUtils", "openWrite(" + destFile + ") failed, tryCount=" + i17 + '.', null);
                        } finally {
                        }
                    }
                }
                o.d(e17);
                throw e17;
            } catch (Exception e19) {
                e16 = e19;
                try {
                    m2.e("DirectUtils", "openRead(" + srcFile + ") failed, tryCount=" + i16 + '.', null);
                } catch (FileNotFoundException e26) {
                    m2.n("DirectUtils", e26, "Fail to copy. srcFile=" + srcFile + ", destFile=" + destFile, new Object[0]);
                    return kh1.f.f289467g;
                } catch (Exception e27) {
                    m2.n("DirectUtils", e27, "Fail to copy. srcFile=" + srcFile + ", destFile=" + destFile, new Object[0]);
                    return kh1.f.f289466f;
                }
            }
        }
        o.d(e16);
        throw e16;
    }
}
