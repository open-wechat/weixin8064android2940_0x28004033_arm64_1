package x91;

import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.io.InputStream;
import yt0.f;

/* loaded from: classes8.dex */
public class c implements f {

    /* renamed from: d */
    public final String f421575d;

    /* renamed from: e */
    public final String f421576e;

    /* renamed from: f */
    public ue.a f421577f;

    /* renamed from: g */
    public long f421578g;

    public c(String str, String str2) {
        this.f421577f = null;
        this.f421575d = str;
        this.f421576e = str2;
        this.f421577f = b(str, str2);
    }

    public int a() {
        ue.a aVar = this.f421577f;
        String str = this.f421575d;
        if (aVar == null) {
            this.f421577f = b(str, this.f421576e);
        }
        String str2 = null;
        if (this.f421577f == null) {
            m2.e("MicroMsg.WxaAudioDataSource", "[getAudioType] inputStream is null", null);
            return 0;
        }
        if (str.toLowerCase().endsWith(".mp3")) {
            return 2;
        }
        if (str.toLowerCase().contains(".wav")) {
            return 3;
        }
        if (str.toLowerCase().contains(".ogg")) {
            return 4;
        }
        try {
            try {
                byte[] bArr = new byte[64];
                this.f421577f.b(0);
                this.f421577f.read(bArr);
                String str3 = new String(bArr);
                this.f421577f.b(0);
                str2 = str3;
            } catch (Exception e16) {
                m2.e("MicroMsg.WxaAudioDataSource", "getAudioType", e16);
                this.f421577f.b(0);
            }
            return (str2 == null || !str2.contains("ftyp")) ? 0 : 1;
        } catch (Throwable th6) {
            this.f421577f.b(0);
            throw th6;
        }
    }

    public final ue.a b(String str, String str2) throws Throwable {
        System.nanoTime();
        if (x8.K0(str2)) {
            m2.e("MicroMsg.WxaAudioDataSource", "pkgpath is null, return", null);
            return null;
        }
        h8 h8Var = new h8(new r6(z7.a(str2)));
        if (!h8Var.f71182g) {
            h8Var.close();
            m2.e("MicroMsg.WxaAudioDataSource", "pkg invalid", null);
            return null;
        }
        if (!h8Var.a()) {
            h8Var.close();
            m2.e("MicroMsg.WxaAudioDataSource", "pkg readInfo failed", null);
            return null;
        }
        InputStream inputStreamC = h8Var.c(str);
        if (inputStreamC == null) {
            h8Var.close();
            m2.e("MicroMsg.WxaAudioDataSource", "inputstream for %s is null", str);
            return null;
        }
        h8Var.close();
        System.nanoTime();
        return (ue.a) inputStreamC;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ue.a aVar = this.f421577f;
        if (aVar != null) {
            m2.j("MicroMsg.WxaAudioDataSource", "close", null);
            aVar.close();
            this.f421577f = null;
        }
    }

    @Override // yt0.f
    public long getSize() {
        if (this.f421577f != null) {
            return r0.f372511d.limit();
        }
        m2.e("MicroMsg.WxaAudioDataSource", "[getSize] inputStream is null", null);
        return 0L;
    }

    @Override // yt0.f
    public int readAt(long j16, byte[] bArr, int i16, int i17) {
        if (this.f421577f == null) {
            m2.e("MicroMsg.WxaAudioDataSource", "[readAt]inputstream is null", null);
            return -1;
        }
        if (bArr == null || bArr.length <= 0) {
            m2.e("MicroMsg.WxaAudioDataSource", "[readAt]bytes is null", null);
            return -1;
        }
        if (j16 < 0 || i16 < 0 || i17 <= 0) {
            m2.e("MicroMsg.WxaAudioDataSource", "position:%d, offset:%d, size:%d", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17));
            return -1;
        }
        if (i16 + i17 > bArr.length) {
            m2.e("MicroMsg.WxaAudioDataSource", "offset:%d, size:%d, bytes.length:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(bArr.length));
            return -1;
        }
        if (i17 + j16 > getSize()) {
            m2.e("MicroMsg.WxaAudioDataSource", "position:%d, size:%d, getSize():%d", Long.valueOf(j16), Integer.valueOf(i17), Long.valueOf(getSize()));
        }
        if (this.f421578g != j16) {
            this.f421577f.b((int) j16);
            this.f421578g = j16;
        }
        int i18 = this.f421577f.read(bArr, i16, i17);
        if (i18 >= 0) {
            this.f421578g += i18;
        }
        return i18;
    }
}
