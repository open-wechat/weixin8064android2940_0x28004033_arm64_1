package nk;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public InputStream f312420a;

    /* renamed from: b, reason: collision with root package name */
    public final String f312421b;

    public b(String str, boolean z16, String str2) {
        if (z16) {
            this.f312421b = uk.a.f(str2, str);
        } else {
            this.f312421b = uk.a.a(str);
        }
        Object[] objArr = {this.f312421b};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioConvertCacheReader", "cacheFile:%s", objArr);
        try {
            this.f312420a = w6.D(uk.a.b(this.f312421b));
        } catch (FileNotFoundException e16) {
            m2.n("MicroMsg.Mix.AudioConvertCacheReader", e16, "VFSFileOp.openRead", new Object[0]);
        } catch (Exception e17) {
            m2.n("MicroMsg.Mix.AudioConvertCacheReader", e17, "VFSFileOp.openRead", new Object[0]);
        }
    }

    public byte[] a(int i16) {
        InputStream inputStream = this.f312420a;
        if (inputStream == null) {
            int i17 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.AudioConvertCacheReader", "readPcmDataTrack, inputStream is null", null);
            return null;
        }
        if (i16 > 0) {
            byte[] bArr = new byte[i16];
            try {
                if (inputStream.read(bArr, 0, i16) > 0) {
                    return bArr;
                }
            } catch (Exception e16) {
                int i18 = uk.b.f373543a;
                m2.n("MicroMsg.Mix.AudioConvertCacheReader", e16, "readPcmDataTrack", new Object[0]);
            }
        }
        return null;
    }

    public void b() throws IOException {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioConvertCacheReader", "release", null);
        try {
            InputStream inputStream = this.f312420a;
            if (inputStream != null) {
                inputStream.close();
                this.f312420a = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Mix.AudioConvertCacheReader", e16, "inputStream close", new Object[0]);
        }
    }
}
