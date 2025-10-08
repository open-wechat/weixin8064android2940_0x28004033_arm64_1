package l81;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import ji5.p;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.d0;
import ph5.x0;

/* loaded from: classes6.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public final o a(JSONObject json) throws JSONException {
        o mVar;
        kotlin.jvm.internal.o.g(json, "json");
        if (json.has("subMetas")) {
            try {
                JSONArray jSONArray = json.getJSONArray("subMetas");
                ji5.k kVarL = p.l(0, jSONArray.length());
                ArrayList arrayList = new ArrayList(d0.q(kVarL, 10));
                Iterator it = kVarL.iterator();
                while (((ji5.j) it).hasNext()) {
                    arrayList.add(jSONArray.getJSONObject(((x0) it).b()));
                }
                ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    JSONObject jSONObject = (JSONObject) it5.next();
                    n nVar = o.f296588c;
                    kotlin.jvm.internal.o.d(jSONObject);
                    o oVarA = nVar.a(jSONObject);
                    kotlin.jvm.internal.o.d(oVarA);
                    arrayList2.add(oVarA);
                }
                String string = json.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                long j16 = json.getLong("lastModified");
                kotlin.jvm.internal.o.d(string);
                mVar = new m(string, j16, arrayList2, null);
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.AppBrandResCacheChecker", "DirMetaData#fromJsonFile, fail since " + e16, null);
                return null;
            }
        } else {
            try {
                String string2 = json.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                long j17 = json.getLong("lastModified");
                kotlin.jvm.internal.o.d(string2);
                mVar = new o(string2, j17);
            } catch (Exception e17) {
                m2.s("MicroMsg.AppBrand.AppBrandResCacheChecker", "FileMetaData#fromJsonFile, fail since " + e17, null);
                return null;
            }
        }
        return mVar;
    }
}
