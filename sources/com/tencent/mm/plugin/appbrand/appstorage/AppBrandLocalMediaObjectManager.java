package com.tencent.mm.plugin.appbrand.appstorage;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.autogen.mmdata.rpt.WeAppFileSystemTempFileSingleAllocStatStruct;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.utils.t4;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.zip.Adler32;
import java.util.zip.CheckedInputStream;

@Deprecated
/* loaded from: classes8.dex */
public final class AppBrandLocalMediaObjectManager {

    /* renamed from: a */
    public static final Collection f71707a;

    /* renamed from: b */
    public static final v55.n0 f71708b = new v55.n0(new AppBrandLocalMediaObjectManager$$a());

    /* renamed from: c */
    public static final AppBrandLocalMediaObject f71709c;

    /* renamed from: com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager$3 */
    public class AnonymousClass3 extends AppBrandLocalMediaObject {
        @Override // com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject
        public String toString() {
            return "AppBrandLocalMediaObject::Nil";
        }
    }

    static {
        LinkedList linkedList = new LinkedList();
        linkedList.add(new x(null));
        f71707a = Collections.unmodifiableCollection(linkedList);
        f71709c = new AppBrandLocalMediaObject() { // from class: com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager.3
            @Override // com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject
            public String toString() {
                return "AppBrandLocalMediaObject::Nil";
            }
        };
    }

    public static long a(String str) {
        InputStream inputStreamF = w6.F(str);
        CheckedInputStream checkedInputStream = new CheckedInputStream(inputStreamF, new Adler32());
        while (checkedInputStream.read(new byte[2048]) >= 0) {
        }
        long value = checkedInputStream.getChecksum().getValue();
        x8.v1(checkedInputStream);
        x8.v1(inputStreamF);
        return value;
    }

    public static AppBrandLocalMediaObject b(String str, String str2, String str3, boolean z16) {
        return c(str, str2, AppBrandLocalMediaObject.class, str3, z16);
    }

    public static AppBrandLocalMediaObject c(String str, String str2, Class cls, String str3, boolean z16) {
        AppBrandLocalMediaObject appBrandLocalMediaObject;
        String str4;
        QualitySessionRuntime qualitySessionRuntimeB;
        String strL;
        String str5;
        if (x8.K0(str) || !w6.k(str2)) {
            return null;
        }
        String strC = wm5.c.c(str2);
        if (!x8.K0(strC)) {
            str3 = strC;
        }
        Iterator it = f71707a.iterator();
        h65.c cVarD = null;
        while (it.hasNext()) {
            ((x) ((w) it.next())).getClass();
            String str6 = x8.K0(str3) ? Platform.UNKNOWN : str3;
            try {
                try {
                    strL = x8.l(new t4().d(String.format(Locale.US, "%d|%s", Long.valueOf(a(str2)), str6).getBytes(), str.getBytes()));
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
                String str7 = "tmp_" + strL;
                String str8 = e(str) + str7;
                StringBuilder sb6 = new StringBuilder("wxfile://");
                sb6.append(str7);
                if (x8.K0(str6)) {
                    str5 = "";
                } else {
                    str5 = "." + str6;
                }
                sb6.append(str5);
                cVarD = h65.j.d(sb6.toString(), str8, str6);
            }
            if (cVarD != null) {
                break;
            }
        }
        if (cVarD == null || cVarD.h() < 2) {
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(cVarD == null ? -1 : cVarD.h());
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LocalMediaObjectManager", "attachCast, no handler return correct info, attach.size = %d", objArr);
            return null;
        }
        try {
            appBrandLocalMediaObject = (AppBrandLocalMediaObject) cls.newInstance();
            appBrandLocalMediaObject.f71700d = (String) cVarD.a(0);
            appBrandLocalMediaObject.f71702f = mt4.g.b(str3);
            str4 = (String) cVarD.a(1);
            appBrandLocalMediaObject.f71701e = str4;
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.LocalMediaObjectManager", e18, "", new Object[0]);
        }
        if (x8.K0(str4)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LocalMediaObjectManager", "attachCast appId %s, Null Or Nil fileFullPath", null);
            return null;
        }
        if (x8.K0(str3)) {
            str3 = Platform.UNKNOWN;
        }
        String str9 = (String) cVarD.a(3);
        if (str9 != null) {
            str3 = str9;
        }
        appBrandLocalMediaObject.f71703g = str3;
        String str10 = appBrandLocalMediaObject.f71701e;
        if ((z16 && w6.y(str2, str10, true)) || (!z16 && w6.d(str2, str10, false) >= 0)) {
            r6 r6Var = new r6(appBrandLocalMediaObject.f71701e);
            appBrandLocalMediaObject.f71705i = r6Var.z();
            appBrandLocalMediaObject.f71706m = r6Var.y();
            if (((u1) uc.f.d(u1.class, true)) != null && str != null && (qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(str, true)) != null) {
                WeAppFileSystemTempFileSingleAllocStatStruct weAppFileSystemTempFileSingleAllocStatStructA = com.tencent.mm.plugin.appbrand.jsapi.file.e.a(qualitySessionRuntimeB);
                weAppFileSystemTempFileSingleAllocStatStructA.f59366h = fi5.d.c(r6Var.z() / 1024.0d);
                weAppFileSystemTempFileSingleAllocStatStructA.k();
            }
            return appBrandLocalMediaObject;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject d(java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager.d(java.lang.String, java.lang.String):com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject");
    }

    public static String e(String str) throws IOException {
        z7 z7VarA;
        z7 z7Var;
        String strF = f(str);
        w6.v(strF);
        if (strF == null) {
            z7VarA = null;
        } else {
            try {
                z7VarA = z7.a(strF);
            } catch (Exception unused) {
            }
        }
        if (z7VarA == null) {
            z7Var = new z7(null, null, e8.k(".nomedia", false, false), null, null);
        } else {
            z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, e8.k(z7VarA.f199965f + "/.nomedia", false, false), z7VarA.f199966g, z7VarA.f199967h);
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7Var, null);
        if (!z2VarO.a()) {
            throw new FileNotFoundException("Cannot resolve path or URI: " + z7Var);
        }
        com.tencent.mm.vfs.q2 q2Var = z2VarO.f199952a;
        String str2 = z2VarO.f199953b;
        if (!q2Var.B(str2)) {
            q2Var.c(str2, false).close();
        }
        return strF;
    }

    public static String f(String str) {
        return ((String) f71708b.b()) + str + "/";
    }

    public static String genMediaFilePath(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return null;
        }
        return e(str) + str2;
    }
}
