package l81;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class m extends o {

    /* renamed from: e, reason: collision with root package name */
    public static final l f296586e = new l(null);

    /* renamed from: d, reason: collision with root package name */
    public final List f296587d;

    public m(String str, long j16, List list, kotlin.jvm.internal.i iVar) {
        super(str, j16);
        this.f296587d = list;
    }

    @Override // l81.o
    public JSONObject a() throws JSONException {
        try {
            JSONObject jSONObjectA = super.a();
            if (jSONObjectA == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f296587d.iterator();
            while (it.hasNext()) {
                jSONArray.put(((o) it.next()).a());
            }
            jSONObjectA.put("subMetas", jSONArray);
            return jSONObjectA;
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.AppBrandResCacheChecker", "DirMetaData#toJson, fail since " + e16, null);
            return null;
        }
    }

    public m(r6 unzipDir) {
        o oVar;
        kotlin.jvm.internal.o.g(unzipDir, "unzipDir");
        String name = unzipDir.getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        long jY = unzipDir.y();
        r6[] r6VarArrE = unzipDir.E();
        kotlin.jvm.internal.o.d(r6VarArrE);
        ArrayList arrayList = new ArrayList(r6VarArrE.length);
        for (r6 r6Var : r6VarArrE) {
            kotlin.jvm.internal.o.d(r6Var);
            if (r6Var.w()) {
                oVar = f296586e.a(r6Var);
                kotlin.jvm.internal.o.d(oVar);
            } else {
                String name2 = r6Var.getName();
                kotlin.jvm.internal.o.f(name2, "getName(...)");
                oVar = new o(name2, r6Var.y());
            }
            arrayList.add(oVar);
        }
        super(name, jY);
        this.f296587d = arrayList;
    }
}
