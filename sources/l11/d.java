package l11;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkg$Info;
import com.tencent.mm.plugin.appbrand.appcache.pkg.WxaPkgBaseImpl$Info;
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
public final class d extends b {

    /* renamed from: f, reason: collision with root package name */
    public static final ByteOrder f295086f = ByteOrder.BIG_ENDIAN;

    /* renamed from: d, reason: collision with root package name */
    public volatile int f295087d = 0;

    /* renamed from: e, reason: collision with root package name */
    public volatile int f295088e = -1;

    @Override // l11.a
    public boolean H(WxaPkg$Info wxaPkg$Info) {
        return false;
    }

    @Override // l11.a
    public int R0() {
        return this.f295087d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f295087d = 0;
        this.f295088e = -1;
    }

    @Override // l11.a
    public boolean g(FileChannel fileChannel) throws IOException {
        if (fileChannel == null) {
            return false;
        }
        fileChannel.position(0L);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(14);
        byteBufferAllocateDirect.order(f295086f);
        fileChannel.read(byteBufferAllocateDirect);
        if (-66 != byteBufferAllocateDirect.get(0) || -19 != byteBufferAllocateDirect.get(13)) {
            return false;
        }
        byte[] bArrA = h.a(byteBufferAllocateDirect);
        b.a(bArrA, 1, 4);
        this.f295087d = b.a(bArrA, 5, 4);
        b.a(bArrA, 9, 4);
        return true;
    }

    @Override // l11.a
    public int o() {
        return this.f295088e;
    }

    @Override // l11.a
    public InputStream p1(WxaPkg$Info wxaPkg$Info) {
        return null;
    }

    @Override // l11.a
    public Map w(FileChannel fileChannel, r6 r6Var) throws IOException {
        WxaPkgBaseImpl$Info wxaPkgBaseImpl$Info = null;
        if (fileChannel == null) {
            m2.e("MicroMsg.WxaPkgNormalImpl", "fileChannel is null", null);
            return null;
        }
        if (r6Var == null) {
            m2.e("MicroMsg.WxaPkgNormalImpl", "file is null", null);
            return null;
        }
        fileChannel.position(14L);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f295087d);
        byteBufferAllocateDirect.order(f295086f);
        fileChannel.read(byteBufferAllocateDirect);
        byte[] bArrA = h.a(byteBufferAllocateDirect);
        int i16 = 0;
        this.f295088e = b.a(bArrA, 0, 4);
        t0.b bVar = new t0.b();
        int i17 = 4;
        while (i16 < this.f295088e) {
            int iA = b.a(bArrA, i17, 4);
            int i18 = i17 + 4;
            String str = new String(bArrA, i18, iA);
            int i19 = i18 + iA;
            int iA2 = b.a(bArrA, i19, 4);
            int i26 = i19 + 4;
            int iA3 = b.a(bArrA, i26, 4);
            i17 = i26 + 4;
            WxaPkgBaseImpl$Info wxaPkgBaseImpl$Info2 = new WxaPkgBaseImpl$Info(r6Var.o(), str, iA2, iA3);
            bVar.put(str, wxaPkgBaseImpl$Info2);
            i16++;
            wxaPkgBaseImpl$Info = wxaPkgBaseImpl$Info2;
        }
        if (wxaPkgBaseImpl$Info != null && wxaPkgBaseImpl$Info.f71030f + wxaPkgBaseImpl$Info.f71031g > r6Var.z()) {
            m2.e("MicroMsg.WxaPkgNormalImpl", "getInfo, lastFileOffset(%d) + lastFileLength(%d) > totalFileLength(%d), infoMap.size(%d), filesCount(%d)", Integer.valueOf(wxaPkgBaseImpl$Info.f71030f), Integer.valueOf(wxaPkgBaseImpl$Info.f71031g), Long.valueOf(r6Var.z()), Integer.valueOf(bVar.f360074f), Integer.valueOf(this.f295088e));
        }
        return bVar;
    }
}
