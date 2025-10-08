package ni4;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Properties;
import kotlin.jvm.internal.o;
import oh5.l;
import org.json.JSONObject;
import ph5.c0;
import ph5.g0;
import wk5.i0;

/* loaded from: classes6.dex */
public final class h extends b {

    /* renamed from: g */
    public final HashMap f311616g;

    /* renamed from: h */
    public int f311617h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i16, String templatePath, String zipFileName, String assetDir, long j16) {
        super(i16, templatePath, zipFileName, assetDir, j16);
        o.g(templatePath, "templatePath");
        o.g(zipFileName, "zipFileName");
        o.g(assetDir, "assetDir");
        m2.j("MicroMsg.WebSearch.WebSearchVersionTemplate", "Init WebSearchVersionTemplate templatePath:" + templatePath + " zipFileName:" + zipFileName + " assetDir:" + assetDir, null);
        this.f311616g = new HashMap();
        this.f311617h = 1;
    }

    @Override // ni4.b, ni4.c
    public void a(String filePath) throws NumberFormatException {
        o.g(filePath, "filePath");
        a aVar = b.f311604f;
        aVar.d(this.f311609e, 0L, 1L, false);
        String str = this.f311606b;
        int i16 = this.f311605a;
        int iB = aVar.b(str, filePath, i16);
        int iB2 = b();
        if (iB == 1) {
            aVar.d(this.f311609e, 1L, 1L, false);
        } else {
            aVar.d(this.f311609e, 2L, 1L, false);
        }
        String strT = t(iB);
        if (iB <= iB2) {
            aVar.d(this.f311609e, 3L, 1L, false);
            return;
        }
        m2.j("MicroMsg.WebSearch.WebSearchVersionTemplate", "updateTemplateByCheckResUpdate update template currentVersion %d zipFileVersion %d", Integer.valueOf(iB2), Integer.valueOf(iB));
        aVar.d(this.f311609e, 4L, 1L, false);
        for (int i17 = 0; i17 < 3; i17++) {
            s(filePath, strT);
            if (aVar.c(strT, i16)) {
                break;
            }
            m2.j("MicroMsg.WebSearch.WebSearchVersionTemplate", "updateTemplateByCheckResUpdate invalid md5 and delete template folder retryTimes:%s", Integer.valueOf(i17));
        }
        if (aVar.c(strT, i16)) {
            aVar.d(this.f311609e, 6L, 1L, false);
            m2.j("MicroMsg.WebSearch.WebSearchVersionTemplate", "updateTemplateByCheckResUpdate final update success version %d", Integer.valueOf(iB));
        } else {
            m2.j("MicroMsg.WebSearch.WebSearchVersionTemplate", "updateTemplateByCheckResUpdate final md5 is invalid! deleteResult:" + w6.g(strT, true), null);
            aVar.d(this.f311609e, 5L, 1L, false);
        }
        k();
    }

    @Override // ni4.c
    public int b() throws NumberFormatException {
        if (this.f311617h == 1) {
            k();
        }
        return this.f311617h;
    }

    @Override // ni4.c
    public String c() {
        return l().concat("/app.html");
    }

    @Override // ni4.b, ni4.c
    public void d(String filePath) throws NumberFormatException {
        o.g(filePath, "filePath");
        a aVar = b.f311604f;
        String str = this.f311606b;
        int i16 = this.f311605a;
        int iB = aVar.b(str, filePath, i16);
        if (iB == 1 || !w6.g(new r6(n(), str).o(), true)) {
            return;
        }
        String strT = t(iB);
        s(filePath, strT);
        if (!aVar.c(strT, i16)) {
            m2.j("MicroMsg.WebSearch.WebSearchVersionTemplate", "updateLocalTemplate final md5 is invalid! deleteResult:" + w6.g(strT, true), null);
        }
        k();
    }

    @Override // ni4.c
    public String e() {
        String str = this.f311608d;
        if (x8.K0(str)) {
            return "config.conf";
        }
        return str + "/config.conf";
    }

    @Override // ni4.c
    public HashMap f() throws NumberFormatException {
        int iB = b();
        HashMap map = this.f311616g;
        Integer numValueOf = Integer.valueOf(iB);
        Object map2 = map.get(numValueOf);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(numValueOf, map2);
        }
        HashMap map3 = (HashMap) map2;
        if (map3.isEmpty()) {
            try {
                r6 r6VarP = p();
                Properties properties = new Properties();
                if (r6VarP.x()) {
                    try {
                        InputStream inputStreamD = w6.D(r6VarP);
                        try {
                            properties.load(inputStreamD);
                            ai5.b.a(inputStreamD, null);
                        } finally {
                        }
                    } catch (Exception e16) {
                        m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e16, "", new Object[0]);
                    }
                }
                JSONObject jSONObject = new JSONObject(properties.getProperty("md5map"));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null && i0.l(next, ".js", false)) {
                        String str = l() + '/' + next;
                        if (w6.k(str)) {
                            String strOptString = jSONObject.optString(next, "");
                            o.d(strOptString);
                            map3.put(str, strOptString);
                        }
                    }
                }
                map.put(Integer.valueOf(iB), map3);
            } catch (Exception e17) {
                m2.n("MicroMsg.WebSearch.WebSearchVersionTemplate", e17, "", new Object[0]);
            }
        }
        return map3;
    }

    @Override // ni4.b, ni4.c
    public void g() throws NumberFormatException {
        r6 r6Var = new r6(n(), this.f311606b);
        ArrayList arrayList = new ArrayList();
        r6[] r6VarArrE = r6Var.E();
        if (r6VarArrE != null) {
            for (r6 r6Var2 : r6VarArrE) {
                if (!o.b(r6Var2.getName(), ".nomedia")) {
                    arrayList.add(new l(Integer.valueOf(x8.O(r6Var2.getName(), 0)), r6Var2.getName()));
                }
            }
        }
        g0.t(arrayList, g.f311615d);
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            l lVar = (l) obj;
            if (i16 >= 1 || ((Number) lVar.f319907d).intValue() == 0) {
                r6 r6Var3 = new r6(r6Var, (String) lVar.f319908e);
                m2.j("MicroMsg.WebSearch.WebSearchVersionTemplate", "delete lower version:" + r6Var3.o() + " deleteResult:" + (r6Var3.w() ? w6.g(r6Var3.o(), true) : w6.h(r6Var3.o())), null);
            }
            i16 = i17;
        }
        int iM = m();
        int iB = b();
        boolean z16 = iB < iM;
        int i18 = this.f311605a;
        a aVar = b.f311604f;
        if (!z16 && !aVar.c(l(), i18)) {
            w6.f(r6Var.o());
            m2.j("MicroMsg.WebSearch.WebSearchVersionTemplate", "current template invalid needInitTemplate", null);
            z16 = true;
        }
        if (z16) {
            String strT = t(iM);
            m2.j("MicroMsg.WebSearch.WebSearchVersionTemplate", "checkOrInitTemplate update template currentVersion %d assetVersion %d targetFolderPath %s", Integer.valueOf(iB), Integer.valueOf(iM), strT);
            for (int i19 = 0; i19 < 3; i19++) {
                r(strT);
                if (aVar.c(strT, i18)) {
                    break;
                }
                m2.j("MicroMsg.WebSearch.WebSearchVersionTemplate", "checkOrInitTemplate invalid md5 and delete template folder retryTimes:%s", Integer.valueOf(i19));
            }
            if (!aVar.c(strT, i18)) {
                m2.s("MicroMsg.WebSearch.WebSearchVersionTemplate", "checkOrInitTemplate final md5 is invalid! deleteResult:" + w6.g(strT, true), null);
                aVar.d(this.f311609e, 7L, 1L, false);
            }
            k();
        }
    }

    @Override // ni4.c
    public String h() {
        String strO = new r6(l(), this.f311607c).o();
        o.f(strO, "getAbsolutePath(...)");
        return strO;
    }

    @Override // ni4.b, ni4.c
    public String i() {
        String strO = new r6(n(), this.f311606b).o();
        o.f(strO, "getAbsolutePath(...)");
        return strO;
    }

    @Override // ni4.c
    public String j() {
        String str = this.f311608d;
        if (x8.K0(str)) {
            return "config.conf";
        }
        return str + '/' + this.f311607c;
    }

    @Override // ni4.c
    public void k() throws NumberFormatException {
        int i16;
        int i17;
        r6[] r6VarArrE = new r6(n(), this.f311606b).E();
        if (r6VarArrE != null) {
            i16 = 0;
            for (r6 r6Var : r6VarArrE) {
                int iO = x8.O(r6Var.getName(), 0);
                if (iO > i16) {
                    i16 = iO;
                }
            }
        } else {
            i16 = 0;
        }
        if (i16 <= 0) {
            m2.j("MicroMsg.WebSearch.WebSearchVersionTemplate", "refreshCurrentH5Config maxVersion is zero", null);
            return;
        }
        String strT = t(i16);
        z7 z7VarA = z7.a(strT);
        z7 z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, e8.k(z7VarA.f199965f + "/config.conf", false, false), z7VarA.f199966g, z7VarA.f199967h);
        Properties properties = new Properties();
        try {
            InputStream inputStreamE = w6.E(z7Var, a3.f199467a.o(z7Var, null));
            try {
                properties.load(inputStreamE);
                ai5.b.a(inputStreamE, null);
            } finally {
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e16, "getFolderVersion %s", strT);
        }
        try {
            String property = properties.getProperty(ProviderConstants.API_COLNAME_FEATURE_VERSION, "1");
            o.f(property, "getProperty(...)");
            i17 = Integer.parseInt(property);
        } catch (Exception unused) {
            i17 = 1;
        }
        this.f311617h = i17;
        m2.j("MicroMsg.WebSearch.WebSearchVersionTemplate", "refreshCurrentH5Config " + i16, null);
    }

    @Override // ni4.c
    public String l() {
        return t(b());
    }

    @Override // ni4.b
    public void q() {
        r(t(m()));
    }

    public final String t(int i16) {
        r6 r6Var = new r6(new r6(n(), this.f311606b), String.valueOf(i16));
        if (!r6Var.m()) {
            r6Var.H();
        }
        String strO = r6Var.o();
        o.f(strO, "getAbsolutePath(...)");
        return strO;
    }
}
