package xz2;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.appstorage.FileStat;
import com.tencent.mm.plugin.appbrand.appstorage.FileStructStat;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.x0;
import com.tencent.mm.plugin.lite.logic.p2;
import com.tencent.mm.plugin.webview.model.j5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.core.Database;
import i40.g0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import xb0.h4;
import yb0.m3;
import zc1.e0;

/* loaded from: classes6.dex */
public class c extends x0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f428504d;

    /* renamed from: e, reason: collision with root package name */
    public String f428505e;

    /* renamed from: f, reason: collision with root package name */
    public long f428506f;

    public c(String str, String str2, long j16) {
        this.f428504d = new r6(z7.a(str)).o();
        this.f428505e = str2;
        this.f428506f = j16;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 access(String str) {
        ((h4) ((m3) n0.c(m3.class))).getClass();
        String strD = j5.d(str);
        return (strD == null || !w6.k(strD)) ? i1.RET_NOT_EXISTS : i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 allocTempFile(String str) {
        String str2 = this.f428504d;
        w6.v(str2);
        return new r6(str2 + "/" + str);
    }

    public final ByteBuffer b(r6 r6Var, long j16, long j17) throws IOException {
        if (r6Var == null || !r6Var.m() || !r6Var.x()) {
            return ByteBuffer.allocateDirect(0);
        }
        int iZ = (int) r6Var.z();
        if (iZ >= 0 && (j16 + j17) - 1 <= iZ - 1) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iZ);
            long j18 = iZ;
            if (j17 < 0) {
                j17 = j18;
            }
            try {
                RandomAccessFile randomAccessFileC = w6.C(r6Var.o(), false);
                try {
                    randomAccessFileC.getChannel().read(byteBufferAllocateDirect);
                    byteBufferAllocateDirect.flip();
                    if (j16 == 0 && j17 == j18) {
                        randomAccessFileC.close();
                        return byteBufferAllocateDirect;
                    }
                    int i16 = (int) j17;
                    byte[] bArr = new byte[i16];
                    byteBufferAllocateDirect.position((int) j16);
                    byteBufferAllocateDirect.get(bArr, 0, i16);
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    randomAccessFileC.close();
                    return byteBufferWrap;
                } catch (Throwable th6) {
                    try {
                        randomAccessFileC.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                    throw th6;
                }
            } catch (IOException e16) {
                m2.n("WxaLiteApp.LiteAppAppBrandFileSystem", e16, "readAsDirectByteBuffer", new Object[0]);
                ue.a.a(byteBufferAllocateDirect);
                return ByteBuffer.allocateDirect(0);
            } catch (BufferOverflowException unused) {
                m2.e("WxaLiteApp.LiteAppAppBrandFileSystem", "BufferOverflow, file_length %d, byte_allocated %d", Long.valueOf(r6Var.z()), Integer.valueOf(byteBufferAllocateDirect.capacity()));
                ue.a.a(byteBufferAllocateDirect);
                return ByteBuffer.allocateDirect(0);
            }
        }
        return ByteBuffer.allocateDirect(0);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 createTempFileFrom(r6 r6Var, String str, boolean z16, e0 e0Var) {
        m2.j("WxaLiteApp.LiteAppAppBrandFileSystem", "createTempFileFrom src[%s]", r6Var);
        e0Var.f443487a = ((h4) ((m3) n0.c(m3.class))).aa(r6Var.o()).f172704e;
        return i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public r6 getAbsoluteFile(String str, boolean z16) {
        return getAbsoluteFile(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 getTempDirectory(e0 e0Var) {
        e0Var.f443487a = this.f428504d;
        return i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void initialize() {
        if (w6.v(this.f428504d)) {
            return;
        }
        m2.e("WxaLiteApp.LiteAppAppBrandFileSystem", "Initialization Failed", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, e0 e0Var) {
        ((h4) ((m3) n0.c(m3.class))).getClass();
        String strD = j5.d(str);
        if (strD == null || !w6.k(strD)) {
            return i1.RET_NOT_EXISTS;
        }
        e0Var.f443487a = b(new r6(strD), 0L, -1L);
        return i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public final InputStream readStream(String str) {
        ((h4) ((m3) n0.c(m3.class))).getClass();
        String strD = j5.d(str);
        if (strD != null && w6.k(strD)) {
            try {
                return w6.F(strD);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 stat(String str, FileStructStat fileStructStat) {
        ((h4) ((m3) n0.c(m3.class))).getClass();
        String strD = j5.d(str);
        if (strD == null || !w6.k(strD)) {
            return i1.RET_NOT_EXISTS;
        }
        i1 i1Var = i1.ERR_OP_FAIL;
        return (fileStructStat != null && FileStat.vfsStat(strD, fileStructStat) == 0) ? i1.OK : i1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 getAbsoluteFile(String str) {
        String strQb = ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Qb(this.f428505e, this.f428506f, str);
        if (strQb != null && strQb.contains("DefaultWxaCacheManager")) {
            r6 r6Var = new r6(p2.e(this.f428505e, null, null) + "DefaultWxaCacheManager");
            if (!r6Var.m()) {
                r6Var.H();
            }
            r6 r6Var2 = new r6(z7.a(strQb));
            if (r6Var2.m()) {
                r6 r6Var3 = new r6(r6Var, r6Var2.getName());
                if (r6Var2.I(r6Var3)) {
                    return r6Var3;
                }
                return null;
            }
        }
        if (strQb == null || strQb.isEmpty()) {
            return null;
        }
        return new r6(z7.a(strQb));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, long j16, long j17, e0 e0Var) {
        ((h4) ((m3) n0.c(m3.class))).getClass();
        String strD = j5.d(str);
        if (strD != null && w6.k(strD)) {
            r6 r6Var = new r6(strD);
            long jZ = j17 == Database.DictDefaultMatchValue ? r6Var.z() - j16 : j17;
            i1 i1VarA = a(j16, jZ, r6Var.z());
            i1 i1Var = i1.OK;
            if (i1VarA != i1Var) {
                return i1VarA;
            }
            e0Var.f443487a = b(r6Var, j16, jZ);
            return i1Var;
        }
        return i1.RET_NOT_EXISTS;
    }
}
