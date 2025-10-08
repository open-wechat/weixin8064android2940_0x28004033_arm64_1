package js4;

import android.content.Context;
import android.content.res.AssetManager;
import com.tencent.mm.mm7zip.SevenZipUtil;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import eo.h0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;

/* loaded from: classes8.dex */
public class t {

    /* renamed from: c, reason: collision with root package name */
    public static final h0 f284070c = new h0("UncompressStrings");

    /* renamed from: a, reason: collision with root package name */
    public final AssetManager f284071a;

    /* renamed from: b, reason: collision with root package name */
    public final r6 f284072b;

    public t(Context context, AssetManager assetManager) {
        this.f284071a = assetManager;
        this.f284072b = new r6(context.getFilesDir(), "uncompressed_strings");
    }

    public static String b(String str) {
        return str + ".mmstr";
    }

    public boolean a(String str, r6 r6Var) {
        try {
            InputStream inputStreamOpen = this.f284071a.open(str);
            try {
                OutputStream outputStreamNewOutputStream = Files.newOutputStream(Paths.get(r6Var.o(), new String[0]), new OpenOption[0]);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i16 = inputStreamOpen.read(bArr);
                        if (i16 == -1) {
                            outputStreamNewOutputStream.flush();
                            outputStreamNewOutputStream.close();
                            inputStreamOpen.close();
                            return true;
                        }
                        outputStreamNewOutputStream.write(bArr, 0, i16);
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.MMStringOpener", th6, "", new Object[0]);
            return false;
        }
    }

    public final boolean c(String str) {
        try {
            String[] list = this.f284071a.list("strings");
            if (list != null) {
                for (String str2 : list) {
                    if (str2.equals(str)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.MMStringOpener", th6, "", new Object[0]);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0068 A[Catch: all -> 0x008a, TryCatch #0 {all -> 0x008a, blocks: (B:23:0x0062, B:25:0x0068, B:27:0x006e), top: B:46:0x0062 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.io.InputStream d(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js4.t.d(java.lang.String):java.io.InputStream");
    }

    public final boolean e(String str) {
        r6 r6Var = this.f284072b;
        if (!r6Var.m()) {
            return true;
        }
        boolean zEquals = false;
        String strK = e8.k("strings-identify.hash", false, true);
        z7 z7Var = r6Var == null ? z7.f199962i : r6Var.f199852d;
        if (strK != null && !strK.isEmpty()) {
            String str2 = z7Var.f199965f;
            z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str2 + '/' + strK, z7Var.f199966g, z7Var.f199967h);
        }
        z2 z2VarO = a3.f199467a.o(z7Var, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            return true;
        }
        String strK2 = e8.k(b(str), false, true);
        z7 z7Var2 = r6Var == null ? z7.f199962i : r6Var.f199852d;
        if (strK2 != null && !strK2.isEmpty()) {
            String str3 = z7Var2.f199965f;
            z7Var2 = new z7(z7Var2.f199963d, z7Var2.f199964e, str3 + '/' + strK2, z7Var2.f199966g, z7Var2.f199967h);
        }
        z2 z2VarO2 = a3.f199467a.o(z7Var2, null);
        if (!(!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b))) {
            return true;
        }
        try {
            InputStream inputStreamOpen = this.f284071a.open("strings/strings-identify.hash");
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    if (line != null) {
                        try {
                            String strK3 = e8.k("strings-identify.hash", false, true);
                            z7 z7Var3 = r6Var == null ? z7.f199962i : r6Var.f199852d;
                            if (strK3 != null && !strK3.isEmpty()) {
                                String str4 = z7Var3.f199965f;
                                z7Var3 = new z7(z7Var3.f199963d, z7Var3.f199964e, str4 + '/' + strK3, z7Var3.f199966g, z7Var3.f199967h);
                            }
                            InputStream inputStreamE = w6.E(z7Var3, a3.f199467a.o(z7Var3, null));
                            try {
                                bufferedReader = new BufferedReader(new InputStreamReader(inputStreamE));
                                try {
                                    String line2 = bufferedReader.readLine();
                                    bufferedReader.close();
                                    if (inputStreamE != null) {
                                        inputStreamE.close();
                                    }
                                    if (line2 != null) {
                                        m2.j("MicroMsg.MMStringOpener", "identifyHashFromAssets = %s, identifyHashFromCache = %s", line, line2);
                                        zEquals = line2.equals(line);
                                    }
                                } finally {
                                    try {
                                        bufferedReader.close();
                                        throw th;
                                    } catch (Throwable th6) {
                                        th.addSuppressed(th6);
                                    }
                                }
                            } finally {
                            }
                        } catch (Throwable th7) {
                            m2.n("MicroMsg.MMStringOpener", th7, "", new Object[0]);
                        }
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th8) {
            m2.n("MicroMsg.MMStringOpener", th8, "", new Object[0]);
        }
        return !zEquals;
    }

    public boolean f() {
        boolean zV;
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.MMStringOpener", "uncompressStrings", null);
        r6 r6VarI0 = vj0.b.i0("uncompressStrings-" + System.currentTimeMillis());
        r6 r6Var = new r6(r6VarI0, "compressed-strings.7z");
        if (!a("strings/compressed-strings.7z", r6Var)) {
            return false;
        }
        m2.j("MicroMsg.MMStringOpener", "copy assets duration = %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        try {
            SevenZipUtil.extract(r6Var.o(), r6VarI0.o());
            r6Var.l();
            m2.j("MicroMsg.MMStringOpener", "extract duration = %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            r6[] r6VarArrE = r6VarI0.E();
            if (r6VarArrE == null) {
                m2.e("MicroMsg.MMStringOpener", "uncompress into %s failed", r6VarI0.o());
                return false;
            }
            for (r6 r6Var2 : r6VarArrE) {
                m2.j("MicroMsg.MMStringOpener", "uncompressed file %s", r6Var2.getName());
            }
            if (!a("strings/strings-identify.hash", new r6(r6VarI0, "strings-identify.hash"))) {
                return false;
            }
            r6 r6Var3 = this.f284072b;
            String name = r6Var3.getName();
            String strO = r6Var3.o();
            if (r6Var3.m()) {
                r6 r6Var4 = new r6(r6VarI0.r(), name);
                w6.f(r6Var4.o());
                if (!r6Var3.I(r6Var4) && r6Var3.m()) {
                    m2.e("MicroMsg.MMStringOpener", "Rename %s to %s failed", r6Var3.o(), r6Var4.o());
                    return false;
                }
            }
            z7 z7VarA = z7.a(strO);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarJ = r6VarI0.J();
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarJ.a() && z2VarO.a()) {
                try {
                    zV = z2VarO.f199952a.v(z2VarO.f199953b, z2VarJ.f199952a, z2VarJ.f199953b);
                } catch (IOException unused) {
                }
            } else {
                zV = false;
            }
            if (!zV) {
                z7 z7VarA2 = z7.a(strO);
                String str2 = z7VarA2.f199965f;
                if (str2 != null) {
                    String strK2 = e8.k(str2, false, false);
                    if (!str2.equals(strK2)) {
                        z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                    }
                }
                z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
                if (!(!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b))) {
                    m2.e("MicroMsg.MMStringOpener", "Rename %s to %s failed", r6VarI0.o(), strO);
                    return false;
                }
            }
            m2.j("MicroMsg.MMStringOpener", "all done duration = %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return true;
        } catch (Throwable th6) {
            m2.n("MicroMsg.MMStringOpener", th6, "", new Object[0]);
            return false;
        }
    }
}
