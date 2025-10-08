package ni4;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.mm7zip.SevenZipUtil;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Properties;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a {
    public a(i iVar) {
    }

    public final Properties a(r6 r6Var) {
        Properties properties = new Properties();
        if (r6Var != null && r6Var.x()) {
            try {
                InputStream inputStreamD = w6.D(r6Var);
                try {
                    properties.load(inputStreamD);
                    ai5.b.a(inputStreamD, null);
                } finally {
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e16, "", new Object[0]);
            }
        }
        return properties;
    }

    public final int b(String templatePath, String zipFilePath, int i16) {
        int iExtract;
        int i17;
        InputStream inputStreamE;
        o.g(templatePath, "templatePath");
        o.g(zipFilePath, "zipFilePath");
        r6 r6Var = new r6(a3.f181960a.getCacheDir(), "temp/".concat(templatePath));
        if (r6Var.m()) {
            w6.f(r6Var.o());
        }
        r6Var.H();
        try {
            iExtract = SevenZipUtil.extract(w6.i(zipFilePath, false), w6.i(r6Var.o(), true));
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e16, "SevenZipUtil unzip error", new Object[0]);
            iExtract = -1;
        }
        if (iExtract < 0) {
            m2.e("MicroMsg.WebSearch.BaseWebSearchTemplate", "unzip fail, ret = " + iExtract + ", zipFilePath = " + zipFilePath + ", unzipPath = " + r6Var.o(), null);
            return 1;
        }
        String strO = r6Var.o();
        o.f(strO, "getAbsolutePath(...)");
        if (!c(strO, i16)) {
            return 1;
        }
        String strK = e8.k("config.conf", false, true);
        z7 z7Var = r6Var.f199852d;
        if (strK != null && !strK.isEmpty()) {
            String str = z7Var.f199965f;
            z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str + '/' + strK, z7Var.f199966g, z7Var.f199967h);
        }
        Properties properties = new Properties();
        try {
            inputStreamE = w6.E(z7Var, com.tencent.mm.vfs.a3.f199467a.o(z7Var, null));
        } catch (Exception e17) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e17, "getZipFileVersion %s", zipFilePath);
        }
        try {
            properties.load(inputStreamE);
            ai5.b.a(inputStreamE, null);
            try {
                if (o.b(properties.getProperty("debug", "0"), "1")) {
                    i17 = Integer.MAX_VALUE;
                } else {
                    String property = properties.getProperty(ProviderConstants.API_COLNAME_FEATURE_VERSION, "1");
                    o.f(property, "getProperty(...)");
                    i17 = Integer.parseInt(property);
                }
                return i17;
            } catch (Exception unused) {
                return 1;
            }
        } finally {
        }
    }

    public final boolean c(String targetFolderPath, int i16) throws Throwable {
        o.g(targetFolderPath, "targetFolderPath");
        Properties propertiesA = a(new r6(targetFolderPath, "config.conf"));
        if (i16 != 0) {
            if (i16 == 1 && !o.b(propertiesA.getProperty("business"), "recommend")) {
                return false;
            }
        } else if (!o.b(propertiesA.getProperty("business"), "websearch")) {
            return false;
        }
        String property = propertiesA.getProperty("md5map");
        if (x8.K0(property)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(property);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                r6 r6Var = new r6(targetFolderPath, next);
                if (!r6Var.m()) {
                    m2.s("MicroMsg.WebSearch.BaseWebSearchTemplate", "isMd5Valid fail, file not exist %s", r6Var.o());
                    return false;
                }
                String strQ = w6.q(r6Var.o());
                String string = jSONObject.getString(next);
                if (x8.K0(strQ) || !o.b(strQ, string)) {
                    m2.s("MicroMsg.WebSearch.BaseWebSearchTemplate", "isMd5Valid fail, fileName %s, fileMd5 %s, expect md5 %s", next, strQ, string);
                    return false;
                }
            }
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e16, "", new Object[0]);
            return false;
        }
    }

    public final void d(long j16, long j17, long j18, boolean z16) {
        if (j16 > 0) {
            ql3.f.INSTANCE.idkeyStat(j16, j17, j18, z16);
        }
    }
}
