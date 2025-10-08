package ou0;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class e {

    /* renamed from: a */
    public static int f322467a = 1;

    /* renamed from: b */
    public static String f322468b = "";

    public static int a() {
        z7 z7Var;
        InputStream inputStreamE = null;
        try {
            try {
                String strB = b();
                z7 z7VarA = strB == null ? null : z7.a(strB);
                if (z7VarA == null) {
                    z7Var = new z7(null, null, e8.k("config.conf", false, false), null, null);
                } else {
                    z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, e8.k(z7VarA.f199965f + "/config.conf", false, false), z7VarA.f199966g, z7VarA.f199967h);
                }
                inputStreamE = w6.E(z7Var, a3.f199467a.o(z7Var, null));
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamE));
                String str = "";
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        return new JSONObject(str).getInt(ProviderConstants.API_COLNAME_FEATURE_VERSION);
                    }
                    str = str + line;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.emoji.EmojiStoreExportLogic", e16, e16.getMessage(), new Object[0]);
                x8.v1(inputStreamE);
                return 1;
            }
        } finally {
            x8.v1(inputStreamE);
        }
    }

    public static String b() {
        if (x8.K0(f322468b)) {
            f322468b = vj0.b.h();
        }
        r6 r6Var = new r6(f322468b, "emoji/res");
        if (!r6Var.m()) {
            r6Var.H();
        }
        return r6Var.o();
    }

    public static void c(r6 r6Var) throws Throwable {
        InputStream inputStreamOpen;
        OutputStream outputStreamI;
        if (!r6Var.m()) {
            r6Var.H();
        }
        r6 r6Var2 = new r6(r6Var, ".nomedia");
        boolean z16 = false;
        if (!r6Var2.m()) {
            try {
                r6Var2.k();
            } catch (IOException e16) {
                m2.n("MicroMsg.emoji.EmojiStoreExportLogic", e16, "create nomedia file error", new Object[0]);
            }
        }
        r6 r6Var3 = new r6(r6Var, "emoji_template.zip");
        String strO = r6Var3.o();
        try {
            inputStreamOpen = com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets().open("emoji_template.zip");
        } catch (IOException e17) {
            m2.n("MicroMsg.emoji.EmojiStoreExportLogic", e17, "", new Object[0]);
            inputStreamOpen = null;
        }
        if (inputStreamOpen == null) {
            m2.e("MicroMsg.emoji.EmojiStoreExportLogic", "file inputStream not found", null);
        } else {
            r6 r6Var4 = new r6(z7.a(strO));
            if (r6Var4.m()) {
                r6Var4.l();
            }
            r6Var4.r().H();
            try {
                outputStreamI = w6.I(r6Var4);
            } catch (FileNotFoundException e18) {
                m2.n("MicroMsg.emoji.EmojiStoreExportLogic", e18, "", new Object[0]);
                outputStreamI = null;
            }
            if (outputStreamI != null) {
                try {
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i16 = inputStreamOpen.read(bArr);
                            if (i16 == -1) {
                                break;
                            } else {
                                outputStreamI.write(bArr, 0, i16);
                            }
                        }
                        x8.v1(inputStreamOpen);
                        x8.v1(outputStreamI);
                        z16 = true;
                    } catch (IOException e19) {
                        m2.n("MicroMsg.emoji.EmojiStoreExportLogic", e19, "", new Object[0]);
                        x8.v1(inputStreamOpen);
                        x8.v1(outputStreamI);
                    }
                } catch (Throwable th6) {
                    x8.v1(inputStreamOpen);
                    x8.v1(outputStreamI);
                    throw th6;
                }
            } else {
                x8.v1(inputStreamOpen);
            }
        }
        if (!z16) {
            m2.j("MicroMsg.emoji.EmojiStoreExportLogic", "copy template file from asset fail %s", r6Var3.o());
            return;
        }
        int iR = w6.R(r6Var3.o(), r6Var3.q());
        if (iR >= 0) {
            f322467a = a();
            m2.j("MicroMsg.emoji.EmojiStoreExportLogic", "Unzip Path%s version=%d", r6Var3.q(), Integer.valueOf(f322467a));
            return;
        }
        m2.e("MicroMsg.emoji.EmojiStoreExportLogic", "unzip fail, ret = " + iR + ", zipFilePath = " + r6Var3.o() + ", unzipPath = " + r6Var3.q(), null);
    }
}
