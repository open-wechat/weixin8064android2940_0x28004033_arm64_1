package com.tencent.mm.plugin.appbrand.appcache;

import android.content.res.AssetManager;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;

/* loaded from: classes6.dex */
public class r implements u3, Closeable {

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f71527d;

    /* renamed from: e, reason: collision with root package name */
    public volatile AssetManager f71528e;

    /* renamed from: f, reason: collision with root package name */
    public volatile ByteArrayOutputStream f71529f;

    /* renamed from: g, reason: collision with root package name */
    public volatile int f71530g;

    /* renamed from: h, reason: collision with root package name */
    public volatile int f71531h;

    /* renamed from: m, reason: collision with root package name */
    public volatile String f71533m;

    /* renamed from: i, reason: collision with root package name */
    public volatile int f71532i = -1;

    /* renamed from: n, reason: collision with root package name */
    public volatile Map f71534n = null;

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public r(android.content.Context r6, java.lang.String r7) throws java.io.IOException {
        /*
            r5 = this;
            r5.<init>()
            r0 = 1
            r5.f71527d = r0
            r1 = 0
            r5.f71530g = r1
            r5.f71531h = r1
            r2 = -1
            r5.f71532i = r2
            r3 = 0
            r5.f71533m = r3
            r5.f71534n = r3
            android.content.res.AssetManager r6 = r6.getAssets()
            r5.f71528e = r6
            r5.f71533m = r7
            android.content.res.AssetManager r6 = r5.f71528e     // Catch: java.io.IOException -> L43
            java.io.InputStream r6 = r6.open(r7)     // Catch: java.io.IOException -> L43
            if (r6 != 0) goto L24
            goto L40
        L24:
            java.io.ByteArrayOutputStream r7 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L43
            r7.<init>()     // Catch: java.io.IOException -> L43
            r5.f71529f = r7     // Catch: java.io.IOException -> L43
            r7 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r7]     // Catch: java.io.IOException -> L43
        L2f:
            int r3 = r6.read(r7)     // Catch: java.io.IOException -> L43
            if (r3 <= r2) goto L3b
            java.io.ByteArrayOutputStream r4 = r5.f71529f     // Catch: java.io.IOException -> L43
            r4.write(r7, r1, r3)     // Catch: java.io.IOException -> L43
            goto L2f
        L3b:
            java.io.ByteArrayOutputStream r7 = r5.f71529f     // Catch: java.io.IOException -> L43
            r7.flush()     // Catch: java.io.IOException -> L43
        L40:
            r6.close()     // Catch: java.io.IOException -> L43
        L43:
            java.io.ByteArrayOutputStream r6 = r5.f71529f
            if (r6 == 0) goto L94
            java.io.ByteArrayOutputStream r6 = r5.f71529f
            if (r6 == 0) goto L55
            java.io.ByteArrayOutputStream r6 = r5.f71529f
            int r6 = r6.size()
            if (r6 <= 0) goto L55
            r6 = r0
            goto L56
        L55:
            r6 = r1
        L56:
            if (r6 == 0) goto L91
            java.io.ByteArrayOutputStream r6 = r5.f71529f
            if (r6 != 0) goto L5e
        L5c:
            r6 = r1
            goto L8e
        L5e:
            r6 = 14
            byte[] r7 = new byte[r6]
            java.io.ByteArrayOutputStream r2 = r5.f71529f
            byte[] r2 = r2.toByteArray()
            java.lang.System.arraycopy(r2, r1, r7, r1, r6)
            r6 = -66
            r2 = r7[r1]
            if (r6 != r2) goto L5c
            r6 = 13
            r6 = r7[r6]
            r2 = -19
            if (r2 == r6) goto L7a
            goto L5c
        L7a:
            r6 = 4
            f(r7, r0, r6)
            r2 = 5
            int r2 = f(r7, r2, r6)
            r5.f71530g = r2
            r2 = 9
            int r6 = f(r7, r2, r6)
            r5.f71531h = r6
            r6 = r0
        L8e:
            if (r6 == 0) goto L91
            goto L92
        L91:
            r0 = r1
        L92:
            r5.f71527d = r0
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.r.<init>(android.content.Context, java.lang.String):void");
    }

    public static int f(byte[] bArr, int i16, int i17) {
        if (bArr == null) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i16, i17);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        return byteBufferWrap.getInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.u3
    public boolean a() {
        if (!this.f71527d || this.f71529f == null || this.f71530g <= 4) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AssetsWxaPkgReader", "readInfo, valid = %b, (null == mInputStream) = %b, mBodyInfoLength = %d, skip", Boolean.valueOf(this.f71527d), this.f71529f, Integer.valueOf(this.f71531h));
            return false;
        }
        if (this.f71534n != null && this.f71532i >= 0 && this.f71532i == this.f71534n.size()) {
            return true;
        }
        byte[] bArr = new byte[this.f71530g];
        System.arraycopy(this.f71529f.toByteArray(), 14, bArr, 0, this.f71530g);
        this.f71532i = f(bArr, 0, 4);
        t0.b bVar = new t0.b();
        WxaPkg$Info wxaPkg$Info = null;
        int i16 = 0;
        int i17 = 4;
        while (i16 < this.f71532i) {
            int iF = f(bArr, i17, 4);
            int i18 = i17 + 4;
            String str = new String(bArr, i18, iF);
            int i19 = i18 + iF;
            int iF2 = f(bArr, i19, 4);
            int i26 = i19 + 4;
            int iF3 = f(bArr, i26, 4);
            i17 = i26 + 4;
            WxaPkg$Info wxaPkg$Info2 = new WxaPkg$Info(this.f71533m, str, iF2, iF3);
            bVar.put(str, wxaPkg$Info2);
            i16++;
            wxaPkg$Info = wxaPkg$Info2;
        }
        this.f71534n = bVar;
        int size = this.f71529f.size();
        if (wxaPkg$Info != null) {
            int i27 = wxaPkg$Info.f71030f;
            if (wxaPkg$Info.f71031g + i27 > size) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AssetsWxaPkgReader", "readInfo, lastFileOffset(%d) + lastFileLength(%d) > totalFileLength(%d)", Integer.valueOf(i27), Integer.valueOf(wxaPkg$Info.f71031g), Integer.valueOf(size));
                return false;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.u3
    public String b() {
        return "file:///android_asset/" + this.f71533m;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0088: MOVE (r1 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:37:0x0088 */
    @Override // com.tencent.mm.plugin.appbrand.appcache.u3
    public InputStream c(String str) throws Throwable {
        WxaPkg$Info wxaPkg$InfoOpenReadPartialInfo;
        Closeable closeable;
        InputStream inputStreamOpen;
        byte[] bArr;
        Closeable closeable2 = null;
        if (this.f71529f == null || this.f71529f.size() <= 0 || (wxaPkg$InfoOpenReadPartialInfo = openReadPartialInfo(str)) == null) {
            return null;
        }
        if (!Thread.currentThread().isInterrupted()) {
            byte[] bArr2 = new byte[wxaPkg$InfoOpenReadPartialInfo.f71031g];
            System.arraycopy(this.f71529f.toByteArray(), wxaPkg$InfoOpenReadPartialInfo.f71030f, bArr2, 0, wxaPkg$InfoOpenReadPartialInfo.f71031g);
            return new ByteArrayInputStream(bArr2);
        }
        if (this.f71528e == null || wxaPkg$InfoOpenReadPartialInfo.f71030f < 0) {
            return null;
        }
        int i16 = wxaPkg$InfoOpenReadPartialInfo.f71031g;
        try {
            if (i16 <= 0) {
                return null;
            }
            try {
                bArr = new byte[i16];
                inputStreamOpen = this.f71528e.open(this.f71533m);
            } catch (Exception e16) {
                e = e16;
                inputStreamOpen = null;
            } catch (Throwable th6) {
                th = th6;
                com.tencent.mm.sdk.platformtools.x8.v1(closeable2);
                throw th;
            }
            try {
                if (inputStreamOpen.skip(wxaPkg$InfoOpenReadPartialInfo.f71030f) != wxaPkg$InfoOpenReadPartialInfo.f71030f) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AssetsWxaPkgReader", "offset actual number != require", null);
                } else {
                    if (inputStreamOpen.read(bArr, 0, wxaPkg$InfoOpenReadPartialInfo.f71031g) == wxaPkg$InfoOpenReadPartialInfo.f71031g) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                        com.tencent.mm.sdk.platformtools.x8.v1(inputStreamOpen);
                        return byteArrayInputStream;
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AssetsWxaPkgReader", "length actual number != require", null);
                }
            } catch (Exception e17) {
                e = e17;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AssetsWxaPkgReader", "openReadOnThreadInterrupted pkgPath(%s) fileInfo.name(%s), e = %s", this.f71533m, wxaPkg$InfoOpenReadPartialInfo.f71029e, e);
                com.tencent.mm.sdk.platformtools.x8.v1(inputStreamOpen);
                return null;
            }
            com.tencent.mm.sdk.platformtools.x8.v1(inputStreamOpen);
            return null;
        } catch (Throwable th7) {
            th = th7;
            closeable2 = closeable;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f71529f == null || this.f71529f.size() <= 0) {
            return;
        }
        try {
            this.f71529f.close();
            this.f71529f = null;
        } catch (Exception unused) {
        }
    }

    public void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.u3
    public WxaPkg$Info openReadPartialInfo(String str) {
        if (this.f71534n != null && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return (WxaPkg$Info) ((t0.n) this.f71534n).getOrDefault(com.tencent.mm.plugin.appbrand.appstorage.k1.b(str, true), null);
        }
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(this.f71534n == null);
        objArr[1] = Integer.valueOf(this.f71534n != null ? ((t0.n) this.f71534n).f360074f : 0);
        objArr[2] = str;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AssetsWxaPkgReader", "openReadFile, mFileMap null = %b, mFileMap size = %d, fileName = %s", objArr);
        return null;
    }
}
