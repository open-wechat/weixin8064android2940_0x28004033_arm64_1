package je3;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.u6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import rd5.t0;

/* loaded from: classes6.dex */
public abstract class d {

    /* renamed from: a */
    public static final r4 f279581a = r4.H("diagnostic_storage");

    /* renamed from: b */
    public static final String f279582b = "KEY_USER_MEM_CAP_INT_" + Build.FINGERPRINT;

    /* renamed from: c */
    public static int f279583c;

    public static String a(Object[] objArr) {
        if (objArr == null) {
            return "null";
        }
        int length = objArr.length - 1;
        if (length == -1) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        while (true) {
            sb6.append(String.valueOf(objArr[i16]));
            if (i16 == length) {
                return sb6.toString();
            }
            sb6.append(";");
            i16++;
        }
    }

    public static void b(r6 r6Var) {
        r6 r6Var2 = new r6(a3.f181960a.getExternalCacheDir() + "/Diagnostic");
        r6 r6Var3 = new r6(r6Var2, r6Var.getName());
        m2.j("MicroMsg.performance.Utils", "DevEnv: copy [%s] to sdcard [%s]", r6Var.o(), r6Var3.o());
        if (!r6Var2.m()) {
            r6Var2.H();
        }
        w6.x(r6Var.o(), r6Var3.o());
    }

    public static boolean c() {
        int iN = f279581a.n(f279582b, 0);
        f279583c = iN;
        if (iN == 0 && a3.q()) {
            ((t0) t0.f344539d).p(new c());
            return true;
        }
        m2.j("MicroMsg.performance.Utils", "[MEM] detect3GUserSpace = %d", Integer.valueOf(f279583c));
        return f279583c == 3;
    }

    public static void d(String str, r6 r6Var) throws Throwable {
        BufferedReader bufferedReader;
        IOException e16;
        m2.j(str, ">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> dump file = %s, modified = %s", r6Var.getName(), f(r6Var.y()));
        if (r6Var.m()) {
            BufferedReader bufferedReader2 = null;
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(w6.D(r6Var)));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            } else {
                                m2.j(str, line, null);
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            bufferedReader2 = bufferedReader;
                            x8.v1(bufferedReader2);
                            r6Var.l();
                            throw th;
                        }
                    } catch (IOException e17) {
                        e16 = e17;
                        m2.n(str, e16, "", new Object[0]);
                        x8.v1(bufferedReader);
                        r6Var.l();
                        m2.j(str, "<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<< dump file = %s, modified = %s", r6Var.getName(), f(r6Var.y()));
                    }
                }
                if (v9.f182560b || vs4.c.a()) {
                    b(r6Var);
                } else {
                    String str2 = z.f182616a;
                }
            } catch (IOException e18) {
                bufferedReader = null;
                e16 = e18;
            } catch (Throwable th7) {
                th = th7;
            }
            x8.v1(bufferedReader);
            r6Var.l();
        }
        m2.j(str, "<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<< dump file = %s, modified = %s", r6Var.getName(), f(r6Var.y()));
    }

    public static String e(String str) throws IOException {
        String str2;
        u6 u6Var;
        Charset charset = wk5.c.f393260a;
        r6 r6Var = new r6(z7.a(str));
        try {
            u6Var = new u6(r6Var);
        } catch (IOException e16) {
            e = e16;
            str2 = null;
        }
        try {
            int iZ = (int) r6Var.z();
            byte[] bArr = new byte[iZ];
            int i16 = 0;
            while (i16 < iZ) {
                int i17 = u6Var.read(bArr, i16, iZ - i16);
                if (i17 == -1) {
                    break;
                }
                i16 += i17;
            }
            str2 = new String(bArr, charset);
            try {
                u6Var.close();
            } catch (IOException e17) {
                e = e17;
                m2.n("MicroMsg.performance.Utils", e, "", new Object[0]);
                return str2;
            }
            return str2;
        } finally {
        }
    }

    public static String f(long j16) {
        return new SimpleDateFormat("yy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j16));
    }
}
