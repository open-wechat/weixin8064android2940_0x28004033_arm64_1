package com.tencent.mm.plugin.appbrand.appcache;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.appstorage.FileStat;
import com.tencent.mm.plugin.appbrand.appstorage.FileStructStat;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class h8 implements u3, Closeable {

    /* renamed from: o */
    public static final ByteOrder f71178o = ByteOrder.BIG_ENDIAN;

    /* renamed from: d */
    public final com.tencent.mm.vfs.r6 f71179d;

    /* renamed from: e */
    public volatile RandomAccessFile f71180e;

    /* renamed from: f */
    public volatile FileChannel f71181f;

    /* renamed from: g */
    public volatile boolean f71182g;

    /* renamed from: h */
    public volatile Map f71183h;

    /* renamed from: i */
    public volatile FileStructStat f71184i;

    /* renamed from: m */
    public volatile int f71185m;

    /* renamed from: n */
    public volatile l11.a f71186n;

    public h8(com.tencent.mm.vfs.r6 r6Var) {
        this.f71181f = null;
        this.f71182g = true;
        this.f71183h = null;
        this.f71185m = -1;
        this.f71179d = r6Var;
        i();
    }

    public static int f(String str) {
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
        if (!r6Var.m()) {
            return -1;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            h8 h8Var = new h8(r6Var);
            try {
                int iQ = h8Var.f71182g ? h8Var.q() : -1;
                h8Var.close();
                return iQ;
            } finally {
            }
        } finally {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkg", "getPkgInnerVersion(%s) cost:%dms", str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    public static String n(String str, String str2) {
        try {
            h8 h8Var = new h8(str);
            try {
                h8Var.a();
                String strD = zc1.h.d(h8Var.c(str2));
                h8Var.close();
                return strD;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0065  */
    @Override // com.tencent.mm.plugin.appbrand.appcache.u3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() {
        /*
            r6 = this;
            boolean r0 = r6.f71182g
            java.lang.String r1 = "MicroMsg.WxaPkg"
            r2 = 0
            if (r0 != 0) goto L17
            com.tencent.mm.vfs.r6 r0 = r6.f71179d
            java.lang.String r0 = r0.o()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r3 = "readInfo, file(%s) valid==false"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r0)
            return r2
        L17:
            l11.a r0 = r6.f71186n
            r3 = 1
            if (r0 != 0) goto L75
            boolean r0 = r6.k()
            if (r0 != 0) goto L24
        L22:
            r0 = r2
            goto L63
        L24:
            int r0 = r6.q()
            if (r0 >= 0) goto L2b
            goto L22
        L2b:
            r4 = 0
            if (r0 == 0) goto L38
            if (r0 == r3) goto L32
            r0 = r4
            goto L3d
        L32:
            l11.c r0 = new l11.c
            r0.<init>()
            goto L3d
        L38:
            l11.d r0 = new l11.d
            r0.<init>()
        L3d:
            r6.f71186n = r0
            l11.a r0 = r6.f71186n
            if (r0 != 0) goto L49
            java.lang.String r0 = "parseHeader, mIWxaPkgAction is null"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r4)
            goto L22
        L49:
            l11.a r0 = r6.f71186n     // Catch: java.io.IOException -> L52
            java.nio.channels.FileChannel r4 = r6.f71181f     // Catch: java.io.IOException -> L52
            boolean r0 = r0.g(r4)     // Catch: java.io.IOException -> L52
            goto L63
        L52:
            r0 = move-exception
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.c4.c(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r4 = "parseHeader, exp = %s"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r4, r0)
            goto L22
        L63:
            if (r0 != 0) goto L75
            com.tencent.mm.vfs.r6 r0 = r6.f71179d
            java.lang.String r0 = r0.o()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r3 = "readInfo, file(%s) parseHeaderFully==false"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r0)
            return r2
        L75:
            l11.a r0 = r6.f71186n
            int r0 = r0.R0()
            r4 = 4
            if (r0 > r4) goto La2
            com.tencent.mm.vfs.r6 r0 = r6.f71179d
            java.lang.String r0 = r0.o()
            com.tencent.mm.vfs.r6 r3 = r6.f71179d
            long r3 = r3.z()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            com.tencent.mm.vfs.r6 r4 = r6.f71179d
            boolean r4 = r4.m()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r3, r4}
            java.lang.String r3 = "readInfo, file(%s) getBodyInfoLength<=4, fileLength:%d, fileExists:%b"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r0)
            return r2
        La2:
            java.util.Map r0 = r6.f71183h
            if (r0 == 0) goto Lbd
            l11.a r0 = r6.f71186n
            int r0 = r0.o()
            if (r0 < 0) goto Lbd
            l11.a r0 = r6.f71186n
            int r0 = r0.o()
            java.util.Map r4 = r6.f71183h
            int r4 = r4.size()
            if (r0 != r4) goto Lbd
            return r3
        Lbd:
            l11.a r0 = r6.f71186n     // Catch: java.lang.Exception -> Lcf
            java.nio.channels.FileChannel r4 = r6.f71181f     // Catch: java.lang.Exception -> Lcf
            com.tencent.mm.vfs.r6 r5 = r6.f71179d     // Catch: java.lang.Exception -> Lcf
            java.util.Map r0 = r0.w(r4, r5)     // Catch: java.lang.Exception -> Lcf
            r6.f71183h = r0     // Catch: java.lang.Exception -> Lcf
            java.util.Map r0 = r6.f71183h
            if (r0 == 0) goto Lce
            r2 = r3
        Lce:
            return r2
        Lcf:
            r0 = move-exception
            com.tencent.mm.vfs.r6 r3 = r6.f71179d
            java.lang.String r3 = r3.o()
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.c4.c(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r0}
            java.lang.String r3 = "readInfo, file(%s) getInfo failed exp = %s"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.h8.a():boolean");
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.u3
    public String b() {
        return this.f71179d.o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.io.Closeable, java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // com.tencent.mm.plugin.appbrand.appcache.u3
    public InputStream c(String str) throws Throwable {
        Exception e16;
        ?? C;
        WxaPkg$Info wxaPkg$InfoOpenReadPartialInfo = openReadPartialInfo(str);
        String str2 = "can't find info of file: %s";
        ?? r36 = null;
        if (this.f71186n != null && this.f71186n.H(wxaPkg$InfoOpenReadPartialInfo)) {
            if (wxaPkg$InfoOpenReadPartialInfo != null) {
                return this.f71186n.p1(wxaPkg$InfoOpenReadPartialInfo);
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaPkg", "can't find info of file: %s", str);
            return null;
        }
        if (wxaPkg$InfoOpenReadPartialInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaPkg", "can't find info of file: %s", str);
            return null;
        }
        if (!Thread.currentThread().isInterrupted()) {
            try {
                if (!this.f71181f.isOpen()) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkg", "file channel closed unexpectly!", null);
                    i();
                }
                MappedByteBuffer map = this.f71181f.map(FileChannel.MapMode.READ_ONLY, wxaPkg$InfoOpenReadPartialInfo.f71030f, wxaPkg$InfoOpenReadPartialInfo.f71031g);
                map.order(f71178o);
                map.limit(wxaPkg$InfoOpenReadPartialInfo.f71031g);
                return new ue.a(map);
            } catch (Exception e17) {
                Integer numValueOf = Integer.valueOf(wxaPkg$InfoOpenReadPartialInfo.f71030f);
                Integer numValueOf2 = Integer.valueOf(wxaPkg$InfoOpenReadPartialInfo.f71031g);
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkg", "handleOpenReadFile, fileName = %s, fileOffset = %d, fileLength = %d, exp = %s", str, numValueOf, numValueOf2, com.tencent.mm.sdk.platformtools.c4.c(e17));
                return null;
            }
        }
        com.tencent.mm.vfs.r6 r6Var = this.f71179d;
        try {
            try {
                C = com.tencent.mm.vfs.w6.C(r6Var.t(), false);
            } catch (Exception e18) {
                e16 = e18;
                C = 0;
            } catch (Throwable th6) {
                th = th6;
                com.tencent.mm.sdk.platformtools.x8.v1(r36);
                throw th;
            }
            try {
                byte[] bArr = new byte[wxaPkg$InfoOpenReadPartialInfo.f71031g];
                C.seek(wxaPkg$InfoOpenReadPartialInfo.f71030f);
                C.readFully(bArr);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                com.tencent.mm.sdk.platformtools.x8.v1(C);
                r36 = byteArrayInputStream;
                str2 = C;
            } catch (Exception e19) {
                e16 = e19;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkg", "openReadOnThreadInterrupted pkgPath(%s) fileInfo.name(%s), e = %s", r6Var.t(), wxaPkg$InfoOpenReadPartialInfo.f71029e, e16);
                com.tencent.mm.sdk.platformtools.x8.v1(C);
                str2 = C;
                return r36;
            }
            return r36;
        } catch (Throwable th7) {
            th = th7;
            r36 = str2;
            com.tencent.mm.sdk.platformtools.x8.v1(r36);
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        wm5.d.a(this.f71181f);
        wm5.d.a(this.f71180e);
    }

    public void finalize() throws Throwable {
        try {
            close();
            if (this.f71186n != null) {
                this.f71186n.close();
            }
        } finally {
            super.finalize();
        }
    }

    public final void i() {
        com.tencent.mm.vfs.r6 r6Var = this.f71179d;
        this.f71182g = (r6Var != null && r6Var.m() && (r6Var.z() > 14L ? 1 : (r6Var.z() == 14L ? 0 : -1)) > 0) && q() >= 0;
    }

    public List j() {
        if (!a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkg", "listInfos readInfo returns false", null);
        }
        return this.f71183h == null ? Collections.emptyList() : new LinkedList(this.f71183h.values());
    }

    public final boolean k() {
        if (this.f71181f != null && this.f71181f.isOpen()) {
            return true;
        }
        try {
            wm5.d.a(this.f71181f);
            wm5.d.a(this.f71180e);
            RandomAccessFile randomAccessFileC = com.tencent.mm.vfs.w6.C(this.f71179d.t(), false);
            this.f71180e = randomAccessFileC;
            this.f71181f = randomAccessFileC.getChannel();
            return true;
        } catch (IOException e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkg", "open(), exp = %s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.u3
    public WxaPkg$Info openReadPartialInfo(String str) {
        if (this.f71183h != null && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            WxaPkg$Info wxaPkg$Info = (WxaPkg$Info) this.f71183h.get(str);
            if (wxaPkg$Info == null) {
                return (WxaPkg$Info) this.f71183h.get(com.tencent.mm.plugin.appbrand.appstorage.k1.b(str, true));
            }
            return wxaPkg$Info;
        }
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(this.f71183h == null);
        objArr[1] = Integer.valueOf(this.f71183h != null ? this.f71183h.size() : 0);
        objArr[2] = str;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkg", "handleInterruptReadFile, mFileMap null = %b, mFileMap size = %d, fileName = %s", objArr);
        return null;
    }

    public final int q() throws IOException {
        int iA = -1;
        if (!k()) {
            return -1;
        }
        if (this.f71185m >= 0) {
            return this.f71185m;
        }
        try {
            this.f71181f.position(1L);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
            byteBufferAllocateDirect.order(f71178o);
            this.f71181f.read(byteBufferAllocateDirect);
            iA = l11.b.a(zc1.h.a(byteBufferAllocateDirect), 0, 4);
            this.f71185m = iA;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkg", "parsed header version:%d, path:%s", Integer.valueOf(iA), this.f71179d.o());
            return iA;
        } catch (IOException e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkg", "parseHeaderVersion, exp = %s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            return iA;
        }
    }

    public FileStructStat t() {
        FileStructStat fileStructStat = this.f71184i;
        if (fileStructStat != null) {
            return fileStructStat;
        }
        FileStructStat fileStructStat2 = new FileStructStat();
        FileStat.vfsStat(this.f71179d.o(), fileStructStat2);
        this.f71184i = fileStructStat2;
        return fileStructStat2;
    }

    public h8(String str) {
        this(new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str)));
    }
}
