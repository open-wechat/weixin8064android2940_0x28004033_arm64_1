package m71;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.InputStream;
import wk5.i0;
import wk5.n0;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f302969a = new b();

    public final boolean a(InputStream inputStream) throws IOException {
        kotlin.jvm.internal.o.g(inputStream, "inputStream");
        byte[] bArr = new byte[32768];
        int i16 = inputStream.read(bArr, 0, 1024);
        int i17 = 0;
        boolean z16 = false;
        while (-1 != i16) {
            i17 += i16;
            String str = new String(bArr, 0, i17, wk5.c.f393260a);
            if (!z16) {
                if (!i0.w(str, "#EXTM3U", false)) {
                    m2.j("MicroMsg.AppBrand.ContainerFormatInferCommons", "isHls, magicChecked fail", null);
                    return false;
                }
                z16 = true;
            }
            if (n0.y(str, "#EXT-X-STREAM-INF:", false) || n0.y(str, "#EXT-X-TARGETDURATION:", false) || n0.y(str, "#EXT-X-MEDIA-SEQUENCE:", false)) {
                m2.j("MicroMsg.AppBrand.ContainerFormatInferCommons", "isHls, infer done, hadReadLen: " + i17, null);
                return true;
            }
            int i18 = 32768 - i17;
            if (i18 > 1024) {
                i18 = 1024;
            }
            if (i18 <= 0) {
                break;
            }
            i16 = inputStream.read(bArr, i17, i18);
        }
        m2.j("MicroMsg.AppBrand.ContainerFormatInferCommons", "isHls, infer done, hadReadLen: " + i17 + ", curReadLen: " + i16, null);
        return false;
    }
}
