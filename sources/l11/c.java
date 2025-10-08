package l11;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkg$Info;
import com.tencent.mm.plugin.appbrand.appcache.pkg.WxaPkgMixedImpl$Info;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Map;
import zc1.h;

/* loaded from: classes8.dex */
public final class c extends b {

    /* renamed from: g, reason: collision with root package name */
    public static final ByteOrder f295082g = ByteOrder.BIG_ENDIAN;

    /* renamed from: d, reason: collision with root package name */
    public volatile int f295083d = 0;

    /* renamed from: e, reason: collision with root package name */
    public volatile int f295084e = 0;

    /* renamed from: f, reason: collision with root package name */
    public volatile int f295085f = -1;

    @Override // l11.a
    public boolean H(WxaPkg$Info wxaPkg$Info) {
        return (wxaPkg$Info instanceof WxaPkgMixedImpl$Info) && wxaPkg$Info.f71029e != null && ((WxaPkgMixedImpl$Info) wxaPkg$Info).f71329h == 1;
    }

    @Override // l11.a
    public int R0() {
        return this.f295083d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // l11.a
    public boolean g(FileChannel fileChannel) throws IOException {
        if (fileChannel == null) {
            return false;
        }
        fileChannel.position(0L);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(18);
        byteBufferAllocateDirect.order(f295082g);
        fileChannel.read(byteBufferAllocateDirect);
        if (-66 != byteBufferAllocateDirect.get(0) || -19 != byteBufferAllocateDirect.get(17)) {
            return false;
        }
        byte[] bArrA = h.a(byteBufferAllocateDirect);
        b.a(bArrA, 1, 4);
        this.f295083d = b.a(bArrA, 5, 4);
        this.f295084e = b.a(bArrA, 9, 4);
        b.a(bArrA, 13, 4);
        return true;
    }

    @Override // l11.a
    public int o() {
        return this.f295085f;
    }

    @Override // l11.a
    public InputStream p1(WxaPkg$Info wxaPkg$Info) {
        return null;
    }

    @Override // l11.a
    public Map w(FileChannel fileChannel, r6 r6Var) throws IOException {
        int i16;
        int i17;
        WxaPkgMixedImpl$Info wxaPkgMixedImpl$Info = null;
        if (fileChannel == null) {
            m2.e("MicroMsg.WxaPkgMixedImpl", "fileChannel is null", null);
            return null;
        }
        if (r6Var == null) {
            m2.e("MicroMsg.WxaPkgMixedImpl", "file is null", null);
            return null;
        }
        fileChannel.position(18L);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f295083d);
        byteBufferAllocateDirect.order(f295082g);
        fileChannel.read(byteBufferAllocateDirect);
        byte[] bArrA = h.a(byteBufferAllocateDirect);
        this.f295085f = b.a(bArrA, 0, 4);
        t0.b bVar = new t0.b();
        int i18 = 4;
        for (int i19 = 0; i19 < this.f295085f; i19++) {
            int iA = b.a(bArrA, i18, 4);
            int i26 = i18 + 4;
            String str = new String(bArrA, i26, iA);
            int i27 = i26 + iA;
            int iA2 = b.a(bArrA, i27, 1);
            int i28 = i27 + 1;
            int iA3 = b.a(bArrA, i28, 4);
            int i29 = i28 + 4;
            int iA4 = b.a(bArrA, i29, 4);
            i18 = i29 + 4;
            if (iA2 == 0) {
                i17 = this.f295083d + 18 + this.f295084e;
            } else if (iA2 == 1) {
                i17 = this.f295083d + 18;
            } else {
                m2.e("MicroMsg.WxaPkgMixedImpl", "encType error: %d", Integer.valueOf(iA2));
                i16 = 0;
                wxaPkgMixedImpl$Info = new WxaPkgMixedImpl$Info(r6Var.o(), str, i16, iA4, iA2);
                bVar.put(str, wxaPkgMixedImpl$Info);
            }
            i16 = i17 + iA3;
            wxaPkgMixedImpl$Info = new WxaPkgMixedImpl$Info(r6Var.o(), str, i16, iA4, iA2);
            bVar.put(str, wxaPkgMixedImpl$Info);
        }
        if (wxaPkgMixedImpl$Info != null && wxaPkgMixedImpl$Info.f71030f + wxaPkgMixedImpl$Info.f71031g > r6Var.z()) {
            m2.e("MicroMsg.WxaPkgMixedImpl", "getInfo, lastFileOffset(%d) + lastFileLength(%d) > totalFileLength(%d), infoMap.size(%d), filesCount(%d)", Integer.valueOf(wxaPkgMixedImpl$Info.f71030f), Integer.valueOf(wxaPkgMixedImpl$Info.f71031g), Long.valueOf(r6Var.z()), Integer.valueOf(bVar.f360074f), Integer.valueOf(this.f295085f));
        }
        return bVar;
    }
}
