package q24;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Objects;

/* loaded from: classes7.dex */
public class i {

    /* renamed from: a */
    public RandomAccessFile f332696a = null;

    /* renamed from: b */
    public final String f332697b;

    public i(String str) {
        this.f332697b = "";
        this.f332697b = str;
    }

    public static int a(String str) {
        int iZ;
        nh5.a.g(null, str.length() >= 0);
        r6 r6Var = new r6(z7.a(str));
        if (r6Var.m() && (iZ = (int) r6Var.z()) > 0) {
            return iZ;
        }
        return 0;
    }

    public h b(int i16, int i17) throws IOException {
        h hVar = new h();
        if (i16 < 0 || i17 <= 0) {
            hVar.f332695d = -3;
            return hVar;
        }
        RandomAccessFile randomAccessFile = this.f332696a;
        String str = this.f332697b;
        if (randomAccessFile == null) {
            boolean z16 = true;
            nh5.a.g(null, str.length() >= 0);
            nh5.a.g(null, this.f332696a == null);
            Objects.toString(this.f332696a);
            try {
                this.f332696a = w6.B(z7.a(str), false);
            } catch (Exception e16) {
                m2.e("MicroMsg.SpxFileOperator", "ERR: OpenFile[" + str + "] failed:[" + e16.getMessage() + "]", null);
                this.f332696a = null;
                z16 = false;
            }
            if (!z16) {
                hVar.f332695d = -2;
                return hVar;
            }
        }
        hVar.f332692a = new byte[i17];
        try {
            this.f332696a.length();
            this.f332696a.seek(i16);
            int i18 = this.f332696a.read(hVar.f332692a, 0, i17);
            this.f332696a.getFilePointer();
            if (i18 < 0) {
                i18 = 0;
            }
            hVar.f332693b = i18;
            hVar.f332694c = i18 + i16;
            hVar.f332695d = 0;
            return hVar;
        } catch (Exception e17) {
            m2.e("MicroMsg.SpxFileOperator", "ERR: ReadFile[" + str + "] Offset:" + i16 + "  failed:[" + e17.getMessage() + "] ", null);
            RandomAccessFile randomAccessFile2 = this.f332696a;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                    this.f332696a = null;
                } catch (IOException unused) {
                }
            }
            hVar.f332695d = -1;
            return hVar;
        }
    }
}
