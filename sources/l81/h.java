package l81;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.r6;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a */
    public static final h f296578a = new h();

    public final boolean a(r6 cacheFile) {
        o oVarA;
        kotlin.jvm.internal.o.g(cacheFile, "cacheFile");
        if (cacheFile.w()) {
            Objects.toString(cacheFile);
            String string = r4.H("AppBrandResCacheMeta").getString("metaData_dir_" + cacheFile.o(), null);
            if (string == null || string.length() == 0) {
                m2.s("MicroMsg.AppBrand.AppBrandResCacheChecker", "validateDir, metaDataStr is empty", null);
            } else {
                try {
                    oVarA = o.f296588c.a(new JSONObject(string));
                } catch (Exception e16) {
                    e16.toString();
                    oVarA = null;
                }
                if (oVarA == null) {
                    m2.s("MicroMsg.AppBrand.AppBrandResCacheChecker", "validateDir, metaData is null", null);
                } else {
                    r6 r6VarR = cacheFile.r();
                    kotlin.jvm.internal.o.d(r6VarR);
                    if (c(oVarA, r6VarR)) {
                        return true;
                    }
                    m2.s("MicroMsg.AppBrand.AppBrandResCacheChecker", "validateDir, validateMeta fail", null);
                }
            }
        } else {
            long j16 = r4.H("AppBrandResCacheMeta").getLong("metaData_file_" + cacheFile.o(), -1L);
            long jY = cacheFile.y();
            cacheFile.toString();
            if (j16 == jY) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(r6 cacheFile) throws JSONException {
        kotlin.jvm.internal.o.g(cacheFile, "cacheFile");
        if (!cacheFile.w()) {
            r4.H("AppBrandResCacheMeta").putLong("metaData_file_" + cacheFile.o(), cacheFile.y());
            return true;
        }
        Objects.toString(cacheFile);
        m mVar = cacheFile.w() ? new m(cacheFile) : null;
        if (mVar == null) {
            m2.s("MicroMsg.AppBrand.AppBrandResCacheChecker", "recordDir, metaData is null", null);
        } else {
            JSONObject jSONObjectA = mVar.a();
            String string = jSONObjectA != null ? jSONObjectA.toString() : null;
            if (!(string == null || string.length() == 0)) {
                r4.H("AppBrandResCacheMeta").putString("metaData_dir_" + cacheFile.o(), string);
                return true;
            }
            m2.s("MicroMsg.AppBrand.AppBrandResCacheChecker", "recordDir, metaDataStr is empty", null);
        }
        return false;
    }

    public final boolean c(o oVar, r6 r6Var) {
        r6 r6Var2 = new r6(r6Var, oVar.f296589a);
        r6Var2.toString();
        if (!(oVar instanceof m)) {
            if (r6Var2.m() && r6Var2.x()) {
                return oVar.f296590b == r6Var2.y();
            }
            return false;
        }
        List list = ((m) oVar).f296587d;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!f296578a.c((o) it.next(), r6Var2)) {
                return false;
            }
        }
        return true;
    }
}
