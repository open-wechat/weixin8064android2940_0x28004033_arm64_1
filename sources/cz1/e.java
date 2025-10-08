package cz1;

import com.tencent.mm.plugin.ext.openapi.provider.ExtControlProviderOpenApi;
import com.tencent.mm.pluginsdk.res.downloader.checkresupdate.k0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import rg0.j1;

/* loaded from: classes9.dex */
public abstract class e {

    /* renamed from: a */
    public static final HashSet f206997a = new HashSet();

    /* renamed from: b */
    public static final HashSet f206998b = new HashSet();

    /* renamed from: c */
    public static final ArrayList f206999c = new ArrayList();

    /* renamed from: d */
    public static final HashMap f207000d = new HashMap();

    public static boolean a(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.ExtQbarDataManager", "hy: null in fastJudgeInBlacklist", null);
            return false;
        }
        if (!f206998b.contains(str)) {
            return false;
        }
        m2.j("MicroMsg.ExtQbarDataManager", "hy: %s already in blacklist", str);
        return true;
    }

    public static String b() {
        String[] strArr = ExtControlProviderOpenApi.f94321t;
        String str = a3.f181960a.getFilesDir().getParent() + "/extqbar";
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            m2.j("MicroMsg.ExtQbarDataManager", "hy: face dir not exist. mk dir", null);
            z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        return str.concat("/ext_qbar_config.csv");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x001c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(java.lang.String r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cz1.e.c(java.lang.String):void");
    }

    public static void d() {
        if (!w6.k(b())) {
            m2.s("MicroMsg.ExtQbarDataManager", "hy: not found csv file", null);
            j1.d().g(new k0(46));
            return;
        }
        try {
            String strN = w6.N(b());
            m2.j("MicroMsg.ExtQbarDataManager", "hy: found qrcode config", null);
            c(strN);
        } catch (IOException e16) {
            m2.n("MicroMsg.ExtQbarDataManager", e16, "hy: read config file failed!", new Object[0]);
        }
    }
}
