package dw0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.Objects;

/* loaded from: classes7.dex */
public class a implements j {

    /* renamed from: a, reason: collision with root package name */
    public RandomAccessFile f216554a = null;

    /* renamed from: b, reason: collision with root package name */
    public final String f216555b;

    public a(String str) {
        this.f216555b = "";
        this.f216555b = str;
    }

    @Override // dw0.j
    public int a(String str) throws Throwable {
        long jZ;
        String str2 = this.f216555b;
        m2.j("MicroMsg.AmrFileOperator", "write: fromPath %s, toPath %s", str, str2);
        r6 r6Var = new r6(z7.a(str));
        OutputStream outputStream = null;
        if (!r6Var.m()) {
            m2.e("MicroMsg.AmrFileOperator", "write: file not exists", null);
            return -1;
        }
        byte[] bArrO = w6.O(str, 0, (int) r6Var.z());
        byte[] bytes = "#!AMR\n".getBytes();
        try {
            if (e(bArrO)) {
                if (w6.y(str, str2, true)) {
                    r6 r6Var2 = new r6(str2);
                    if (r6Var2.m()) {
                        m2.j("MicroMsg.AmrFileOperator", "write: copy success, file size: %d", Long.valueOf(r6Var2.z()));
                        jZ = r6Var2.z();
                    } else {
                        m2.e("MicroMsg.AmrFileOperator", "write: copy file error", null);
                    }
                }
                return -1;
            }
            try {
                w6.v(w6.s(str2));
                OutputStream outputStreamL = w6.L(str2, false);
                try {
                    outputStreamL.write(bytes);
                    outputStreamL.write(bArrO);
                    outputStreamL.flush();
                    try {
                        outputStreamL.close();
                    } catch (IOException unused) {
                    }
                    r6 r6Var3 = new r6(str2);
                    if (!r6Var3.m()) {
                        m2.e("MicroMsg.AmrFileOperator", "write: write file error, new file not exists", null);
                        return -1;
                    }
                    if (r6Var3.z() != r6Var.z() + bytes.length) {
                        m2.e("MicroMsg.AmrFileOperator", "write: write file error, length %d, oldLength %d", Long.valueOf(r6Var3.z()), Long.valueOf(r6Var.z()));
                        return -1;
                    }
                    m2.j("MicroMsg.AmrFileOperator", "write: new file length %d", Long.valueOf(r6Var3.z()));
                    w6.h(str);
                    jZ = r6Var3.z();
                } catch (Exception e16) {
                    e = e16;
                    outputStream = outputStreamL;
                    m2.e("MicroMsg.AmrFileOperator", "moveWithOp: write exception", e);
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return -1;
                } catch (Throwable th6) {
                    th = th6;
                    outputStream = outputStreamL;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e17) {
                e = e17;
            }
            return (int) jZ;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    @Override // dw0.j
    public void b() throws IOException {
        RandomAccessFile randomAccessFile = this.f216554a;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
                this.f216554a = null;
            } catch (IOException unused) {
            }
        }
    }

    @Override // dw0.j
    public int c(byte[] bArr, int i16, int i17) throws IOException {
        boolean zE;
        nh5.a.g(null, bArr.length > 0 && i16 > 0);
        if (this.f216554a == null && !f(true)) {
            return -1;
        }
        m2.j("MicroMsg.AmrFileOperator", "writeOffset:%d, bufLen:%d", Integer.valueOf(i17), Integer.valueOf(i16));
        String str = this.f216555b;
        if (i17 == 0) {
            zE = e(bArr);
            if (!zE) {
                try {
                    this.f216554a.write("#!AMR\n".getBytes(), 0, 6);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AmrFileOperator", "ERR: WriteHeadToFile[" + str + "] failed:[" + e16.getMessage() + "]", null);
                    b();
                    return -2;
                }
            }
        } else {
            zE = false;
        }
        if (!zE) {
            i17 += 6;
        }
        try {
            this.f216554a.seek(i17);
            this.f216554a.write(bArr, 0, i16);
            int i18 = i17 + i16;
            nh5.a.g(null, ((int) this.f216554a.getFilePointer()) == i18);
            int i19 = i18 - 6;
            nh5.a.g(null, i19 >= 0);
            return i19;
        } catch (Exception e17) {
            m2.e("MicroMsg.AmrFileOperator", "ERR: WriteFile[" + str + "] Offset:" + i17 + " failed:[" + e17.getMessage() + "]", null);
            b();
            return -3;
        }
    }

    @Override // dw0.j
    public t d(int i16, int i17) throws IOException {
        t tVar = new t();
        if (i16 < 0 || i17 <= 0) {
            tVar.f216722d = -3;
            return tVar;
        }
        if (this.f216554a == null && !f(false)) {
            tVar.f216722d = -2;
            return tVar;
        }
        int i18 = i16 + 6;
        tVar.f216719a = new byte[i17];
        try {
            this.f216554a.length();
            this.f216554a.seek(i18);
            int i19 = this.f216554a.read(tVar.f216719a, 0, i17);
            this.f216554a.getFilePointer();
            if (i19 < 0) {
                i19 = 0;
            }
            tVar.f216720b = i19;
            tVar.f216721c = (i19 + i18) - 6;
            tVar.f216722d = 0;
            return tVar;
        } catch (Exception e16) {
            m2.e("MicroMsg.AmrFileOperator", "ERR: ReadFile[" + this.f216555b + "] Offset:" + i18 + "  failed:[" + e16.getMessage() + "] ", null);
            b();
            tVar.f216722d = -1;
            return tVar;
        }
    }

    public final boolean e(byte[] bArr) {
        try {
            String str = bArr.length > "#!AMR\n".getBytes().length ? new String(bArr, 0, "#!AMR\n".getBytes().length) : null;
            if (str != null && str.startsWith("#!AMR\n")) {
                m2.j("MicroMsg.AmrFileOperator", "content inBuf already has amr header, ignore write header", null);
                return true;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AmrFileOperator", e16, "", new Object[0]);
        }
        return false;
    }

    public final boolean f(boolean z16) {
        String str = this.f216555b;
        nh5.a.g(null, str.length() >= 0);
        nh5.a.g(null, this.f216554a == null);
        Objects.toString(this.f216554a);
        if (z16) {
            w6.v(w6.s(str));
        }
        try {
            this.f216554a = w6.C(str, z16);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.AmrFileOperator", "ERR: OpenFile[" + str + "] failed:[" + e16.getMessage() + "]", null);
            this.f216554a = null;
            return false;
        }
    }

    @Override // dw0.j
    public int getFormat() {
        return 0;
    }
}
