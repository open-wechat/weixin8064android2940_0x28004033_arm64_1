package n11;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgIntegrityChecker;
import com.tencent.mm.plugin.appbrand.appcache.a6;
import com.tencent.mm.plugin.appbrand.appcache.b6;
import com.tencent.mm.plugin.appbrand.appcache.n8;
import com.tencent.mm.plugin.appbrand.appcache.u8;
import com.tencent.mm.plugin.appbrand.appcache.y5;
import com.tencent.mm.plugin.appbrand.appcache.z5;
import com.tencent.mm.plugin.appbrand.appcache.z9;
import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.TPOptionalID;
import wq4.b37;
import wq4.s27;

/* loaded from: classes4.dex */
public class n extends a {
    public static boolean g(y5 y5Var, String str, String str2, int i16, m mVar) throws Throwable {
        int i17 = mVar.ordinal() != 0 ? 127 : 131;
        o11.f fVar = o11.f.INSTANCE;
        fVar.b(i16, i17);
        String strF = n8.f(y5Var.field_appId, y5Var.field_version);
        int iAesDecryptFile = MMProtocalJni.aesDecryptFile(y5Var.field_pkgPath, strF, str.getBytes());
        m2.j("MicroMsg.AppBrand.Predownload.CmdIssueDecryptKey", "decryptPkgAndSave, appId(%s), version(%d), ret %d", y5Var.field_appId, Integer.valueOf(y5Var.field_version), Integer.valueOf(iAesDecryptFile));
        boolean zDelete = false;
        if (iAesDecryptFile != 0) {
            fVar.b(i16, mVar.ordinal() != 0 ? 129 : 133);
            return false;
        }
        String strQ = w6.q(strF);
        if (!strQ.equals(str2)) {
            m2.e("MicroMsg.AppBrand.Predownload.CmdIssueDecryptKey", "decryptPkgAndSave, file_md5(%s) expect_md5(%s) mismatch", strQ, str2);
            fVar.b(i16, mVar.ordinal() != 0 ? 130 : 134);
            return false;
        }
        z9 z9VarGa = h9.ga();
        String str3 = y5Var.field_appId;
        int i18 = y5Var.field_version;
        z9VarGa.h(str3);
        z9VarGa.l(str3, 0, i18, str2, null);
        boolean zH = h9.ga().H(y5Var.field_appId, 0, y5Var.field_version, strF);
        fVar.b(i16, mVar.ordinal() != 0 ? zH ? TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER : 144 : zH ? 147 : 148);
        w6.h(y5Var.field_pkgPath);
        fVar.b(i16, ((z5) h9.Ma(z5.class)).delete(y5Var, new String[0]) ? 139 : 140);
        if (mVar != m.ISSUE_DECRYPT) {
            b6 b6Var = (b6) h9.Ma(b6.class);
            String str4 = y5Var.field_appId;
            int i19 = y5Var.field_version;
            b6Var.getClass();
            if (!x8.K0(str4)) {
                a6 a6Var = new a6();
                a6Var.field_appId = str4;
                a6Var.field_appVersion = i19;
                zDelete = b6Var.delete(a6Var, new String[0]);
            }
            fVar.b(i16, zDelete ? 141 : TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS);
        }
        fVar.b(i16, mVar.ordinal() != 0 ? 128 : 132);
        return true;
    }

    public static boolean h(y5 y5Var, m mVar) {
        b6 b6Var = (b6) h9.Ma(b6.class);
        String str = y5Var.field_appId;
        int i16 = y5Var.field_version;
        b6Var.getClass();
        a6 a6Var = new a6();
        a6Var.field_appId = str;
        a6Var.field_appVersion = i16;
        if (!b6Var.get(a6Var, new String[0])) {
            a6Var = null;
        }
        if (a6Var != null) {
            return g(y5Var, a6Var.field_decryptKey, a6Var.field_pkgMd5, a6Var.field_reportId, mVar);
        }
        m2.j("MicroMsg.AppBrand.Predownload.CmdIssueDecryptKey", "decryptPkgAndSave get null key with %s", y5Var.y0());
        return false;
    }

    @Override // n11.a
    public Object b(String str, String str2, Object obj) {
        b37 b37Var = (b37) obj;
        int i16 = b37Var.f395281f;
        String str3 = b37Var.f395280e;
        if (x8.K0(str3)) {
            m2.e("MicroMsg.AppBrand.Predownload.CmdIssueDecryptKey", "call appId(%s) version(%d) key nil", str2, Integer.valueOf(i16));
            o11.f.INSTANCE.b(b37Var.f395279d.f409550f, 124);
            return Boolean.FALSE;
        }
        boolean zUpdate = false;
        if (WxaPkgIntegrityChecker.b(str2, 0, i16, null).first == u8.APP_READY) {
            m2.j("MicroMsg.AppBrand.Predownload.CmdIssueDecryptKey", "call, normal pkg ok appId(%s), version(%d)", str2, Integer.valueOf(i16));
            o11.f.INSTANCE.b(b37Var.f395279d.f409550f, 125);
            return Boolean.FALSE;
        }
        boolean zG = true;
        y5 y5VarO0 = ((z5) h9.Ma(z5.class)).O0(str2, 1, i16);
        if (y5VarO0 == null) {
            m2.e("MicroMsg.AppBrand.Predownload.CmdIssueDecryptKey", "call, null encrypt pkg info with %s, %d", str2, Integer.valueOf(i16));
            o11.f.INSTANCE.b(b37Var.f395279d.f409550f, 126);
        } else {
            zG = true ^ g(y5VarO0, b37Var.f395280e, b37Var.f395282g, b37Var.f395279d.f409550f, m.ISSUE_DECRYPT);
        }
        if (zG) {
            b6 b6Var = (b6) h9.Ma(b6.class);
            String str4 = b37Var.f395282g;
            int i17 = b37Var.f395279d.f409550f;
            b6Var.getClass();
            if (x8.K0(str2) || x8.K0(str3)) {
                m2.e("MicroMsg.AppBrand.Predownload.PushWxaPkgDecryptKeyStorage", "setDecryptKey, invalid appId[%s], decryptKey[%s]", str2, str3);
            } else {
                a6 a6Var = new a6();
                a6Var.field_appId = str2;
                a6Var.field_appVersion = i16;
                boolean z16 = b6Var.get(a6Var, new String[0]);
                a6Var.field_decryptKey = str3;
                a6Var.field_reportId = i17;
                a6Var.field_pkgMd5 = str4;
                zUpdate = z16 ? b6Var.update(a6Var, new String[0]) : b6Var.insert(a6Var);
            }
            o11.f.INSTANCE.b(b37Var.f395279d.f409550f, zUpdate ? 135 : 136);
        }
        return Boolean.TRUE;
    }

    @Override // n11.a
    public s27 d(Object obj) {
        return ((b37) obj).f395279d;
    }

    @Override // n11.a
    public String e() {
        return "CmdIssueDecryptKey";
    }
}
