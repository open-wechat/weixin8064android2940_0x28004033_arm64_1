package com.tencent.mm.plugin.appbrand.appstorage;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.appbrand.utils.t4;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.Adler32;
import java.util.zip.CheckedInputStream;

/* loaded from: classes8.dex */
public class t0 extends x0 {

    /* renamed from: d */
    public final String f71913d;

    /* renamed from: e */
    public final String f71914e;

    /* renamed from: f */
    public final e2 f71915f;

    public t0(String str, String str2, String str3, s0 s0Var) {
        this.f71914e = str;
        String strO = new r6(z7.a(str)).o();
        this.f71913d = str3;
        this.f71915f = new e2(strO, str2, str3, s0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public boolean accept(String str) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.startsWith(this.f71913d);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 access(String str) {
        return this.f71915f.a(str) == null ? i1.RET_NOT_EXISTS : i1.OK;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 getPrivateAbsoluteFile(String str) throws IOException {
        r6 r6Var;
        long value;
        String strL;
        z7 z7Var;
        e2 e2Var = this.f71915f;
        e2Var.getClass();
        if (!x8.K0(str)) {
            ByteBuffer byteBufferA = e2Var.a(str);
            Map map = e2Var.f71764h;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
            boolean zContainsKey = concurrentHashMap.containsKey(str);
            if (byteBufferA != null || !zContainsKey) {
                r6 r6Var2 = (r6) concurrentHashMap.get(str);
                if (zContainsKey && r6Var2 != null && r6Var2.m()) {
                    return r6Var2;
                }
                Iterator it = e2Var.f71763g.iterator();
                h65.c cVarD = null;
                while (it.hasNext()) {
                    d2 d2Var = (d2) ((c2) it.next());
                    d2Var.getClass();
                    boolean zK0 = x8.K0(Platform.UNKNOWN);
                    e2 e2Var2 = d2Var.f71755a;
                    if (zK0) {
                        e2Var2.getClass();
                    }
                    try {
                        ByteBuffer byteBufferA2 = e2Var2.a(str);
                        if (byteBufferA2 == null) {
                            value = -1;
                        } else {
                            CheckedInputStream checkedInputStream = new CheckedInputStream(new ue.a(byteBufferA2), new Adler32());
                            while (checkedInputStream.read(new byte[2048]) >= 0) {
                            }
                            value = checkedInputStream.getChecksum().getValue();
                            x8.v1(checkedInputStream);
                        }
                        try {
                            strL = x8.l(new t4().d(String.format(Locale.US, "%d|%s", Long.valueOf(value), Platform.UNKNOWN).getBytes(), e2Var2.f71758b.getBytes()));
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.LocalMediaObjectManager.V2Handler", e16, "attachMediaObject, enc exp = ", new Object[0]);
                            strL = null;
                        }
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LocalMediaObjectManager.V2Handler", "attachMediaObject, get crc exp = %s", c4.c(e17));
                    }
                    if (x8.K0(strL)) {
                        cVarD = null;
                    } else {
                        String str2 = "blob_" + strL;
                        StringBuilder sb6 = new StringBuilder();
                        String str3 = e2Var2.f71757a;
                        w6.v(str3);
                        z7 z7VarA = str3 == null ? null : z7.a(str3);
                        if (z7VarA == null) {
                            try {
                                z7Var = new z7(null, null, e8.k(".nomedia", false, false), null, null);
                            } catch (Exception unused) {
                            }
                        } else {
                            z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, e8.k(z7VarA.f199965f + "/.nomedia", false, false), z7VarA.f199966g, z7VarA.f199967h);
                        }
                        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7Var, null);
                        if (!z2VarO.a()) {
                            throw new FileNotFoundException("Cannot resolve path or URI: " + z7Var);
                        }
                        com.tencent.mm.vfs.q2 q2Var = z2VarO.f199952a;
                        String str4 = z2VarO.f199953b;
                        if (!q2Var.B(str4)) {
                            q2Var.c(str4, false).close();
                        }
                        sb6.append(str3);
                        sb6.append(str2);
                        String string = sb6.toString();
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(e2Var2.f71759c);
                        sb7.append(str2);
                        sb7.append(x8.K0(Platform.UNKNOWN) ? "" : ".".concat(Platform.UNKNOWN));
                        cVarD = h65.j.d(sb7.toString(), string, Platform.UNKNOWN);
                    }
                    if (cVarD != null) {
                        break;
                    }
                }
                if (cVarD == null || cVarD.h() < 2) {
                    r6Var = null;
                    Object[] objArr = new Object[1];
                    objArr[0] = Integer.valueOf(cVarD == null ? -1 : cVarD.h());
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LuggageBlobFileObjectManager", "createTempLocalFile, no handler return correct info, attach.size = %d", objArr);
                } else {
                    try {
                        String str5 = (String) cVarD.a(1);
                        if (x8.K0(str5)) {
                            try {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LuggageBlobFileObjectManager", "createTempLocalFile appId %s, Null Or Nil fileFullPath", null);
                                return null;
                            } catch (Exception e18) {
                                e = e18;
                                r6Var = null;
                            }
                        } else {
                            if (byteBufferA != null) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LuggageBlobFileObjectManager", "get buffer success", null);
                                w6.S(str5, zc1.h.a(byteBufferA));
                                r6 r6Var3 = new r6(str5);
                                ((ConcurrentHashMap) map).put(str, r6Var3);
                                return r6Var3;
                            }
                            r6Var = null;
                            try {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LuggageBlobFileObjectManager", "get buffer fail", null);
                            } catch (Exception e19) {
                                e = e19;
                            }
                        }
                    } catch (Exception e26) {
                        e = e26;
                        r6Var = null;
                    }
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.LuggageBlobFileObjectManager", e, "", new Object[0]);
                }
                return r6Var;
            }
            r6 r6Var4 = (r6) concurrentHashMap.remove(str);
            if (r6Var4 != null && r6Var4.m()) {
                r6Var4.l();
            }
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void initialize() {
        if (w6.v(this.f71914e)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Luggage.BlobFileSystem", "Initialization Failed", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, zc1.e0 e0Var) {
        if (!accept(str)) {
            return i1.ERR_NOT_SUPPORTED;
        }
        ByteBuffer byteBufferA = this.f71915f.a(str);
        if (byteBufferA == null) {
            return i1.RET_NOT_EXISTS;
        }
        e0Var.f443487a = byteBufferA;
        return i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void release() {
        e2 e2Var = this.f71915f;
        ((ConcurrentHashMap) e2Var.f71764h).clear();
        w6.f(e2Var.f71757a);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 stat(String str, FileStructStat fileStructStat) {
        if (!accept(str)) {
            return i1.ERR_NOT_SUPPORTED;
        }
        if (this.f71915f.a(str) == null) {
            return i1.RET_NOT_EXISTS;
        }
        if (fileStructStat == null) {
            return i1.ERR_OP_FAIL;
        }
        fileStructStat.st_mode = 33152;
        fileStructStat.st_size = r3.limit();
        return i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, long j16, long j17, zc1.e0 e0Var) {
        if (!accept(str)) {
            return i1.ERR_NOT_SUPPORTED;
        }
        ByteBuffer byteBufferA = this.f71915f.a(str);
        if (byteBufferA == null) {
            return i1.RET_NOT_EXISTS;
        }
        int iLimit = byteBufferA.limit();
        if (j17 > 2147483647L) {
            j17 = iLimit - j16;
        }
        i1 i1VarA = a(j16, j17, iLimit);
        i1 i1Var = i1.OK;
        if (i1VarA != i1Var) {
            return i1VarA;
        }
        int i16 = (int) j17;
        byte[] bArr = new byte[i16];
        byteBufferA.get(bArr, (int) j16, i16);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        e0Var.f443487a = byteBufferWrap;
        return i1Var;
    }
}
