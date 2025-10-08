package dw0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Objects;

/* loaded from: classes7.dex */
public class x implements j {

    /* renamed from: a, reason: collision with root package name */
    public RandomAccessFile f216758a = null;

    /* renamed from: b, reason: collision with root package name */
    public final String f216759b;

    public x(String str) {
        this.f216759b = "";
        this.f216759b = str;
    }

    @Override // dw0.j
    public int a(String str) {
        String str2 = this.f216759b;
        m2.j("MicroMsg.SilkFileOperator", "write: fromPath %s, toPath %s", str, str2);
        if (str.equals(str2)) {
            m2.j("MicroMsg.SilkFileOperator", "write: no need to move file", null);
            return 0;
        }
        if (w6.y(str, str2, true)) {
            r6 r6Var = new r6(str2);
            if (r6Var.m()) {
                m2.j("MicroMsg.SilkFileOperator", "write: copy success, file size: %d", Long.valueOf(r6Var.z()));
                return (int) r6Var.z();
            }
            m2.e("MicroMsg.SilkFileOperator", "write: copy file error", null);
        }
        return -1;
    }

    @Override // dw0.j
    public void b() throws IOException {
        RandomAccessFile randomAccessFile = this.f216758a;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
                this.f216758a = null;
            } catch (IOException unused) {
            }
        }
    }

    @Override // dw0.j
    public int c(byte[] bArr, int i16, int i17) throws IOException {
        nh5.a.g(null, bArr.length > 0 && i16 > 0);
        if (this.f216758a == null && !e(true)) {
            return -1;
        }
        try {
            this.f216758a.seek(i17);
            this.f216758a.write(bArr, 0, i16);
            int i18 = i17 + i16;
            nh5.a.g(null, ((int) this.f216758a.getFilePointer()) == i18);
            nh5.a.g(null, i18 >= 0);
            return i18;
        } catch (Exception e16) {
            m2.e("MicroMsg.SilkFileOperator", "ERR: WriteFile[" + this.f216759b + "] Offset:" + i17 + " failed:[" + e16.getMessage() + "]", null);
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
        if (this.f216758a == null && !e(false)) {
            tVar.f216722d = -2;
            return tVar;
        }
        tVar.f216719a = new byte[i17];
        try {
            this.f216758a.length();
            this.f216758a.seek(i16);
            int i18 = this.f216758a.read(tVar.f216719a, 0, i17);
            this.f216758a.getFilePointer();
            if (i18 < 0) {
                i18 = 0;
            }
            tVar.f216720b = i18;
            tVar.f216721c = i18 + i16;
            tVar.f216722d = 0;
            return tVar;
        } catch (Exception e16) {
            m2.e("MicroMsg.SilkFileOperator", "ERR: ReadFile[" + this.f216759b + "] Offset:" + i16 + "  failed:[" + e16.getMessage() + "] ", null);
            b();
            tVar.f216722d = -1;
            return tVar;
        }
    }

    public final boolean e(boolean z16) {
        String str = this.f216759b;
        nh5.a.g(null, str.length() >= 0);
        nh5.a.g(null, this.f216758a == null);
        Objects.toString(this.f216758a);
        if (z16) {
            w6.v(w6.s(str));
        }
        try {
            this.f216758a = w6.C(str, z16);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.SilkFileOperator", "ERR: OpenFile[" + str + "] failed:[" + e16.getMessage() + "]", null);
            this.f216758a = null;
            return false;
        }
    }

    @Override // dw0.j
    public int getFormat() {
        return 4;
    }
}
