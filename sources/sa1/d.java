package sa1;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.d0;
import ph5.p0;
import ph5.x0;

/* loaded from: classes6.dex */
public abstract class d {
    public static final AppBrandOpenMaterialCollection a(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("materialModel");
            kotlin.jvm.internal.o.f(jSONObject2, "getJSONObject(...)");
            MaterialModel materialModelB = b(jSONObject2);
            kotlin.jvm.internal.o.d(materialModelB);
            JSONArray jSONArray = jSONObject.getJSONArray("appBrandOpenMaterialModels");
            ji5.k kVarL = ji5.p.l(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(d0.q(kVarL, 10));
            Iterator it = kVarL.iterator();
            while (((ji5.j) it).hasNext()) {
                Object obj = jSONArray.get(((x0) it).b());
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
                arrayList.add(d((JSONObject) obj));
            }
            JSONArray jSONArray2 = jSONObject.getJSONArray("appBrandOpenMaterialDetailModels");
            ji5.k kVarL2 = ji5.p.l(0, jSONArray2.length());
            ArrayList arrayList2 = new ArrayList(d0.q(kVarL2, 10));
            Iterator it5 = kVarL2.iterator();
            while (((ji5.j) it5).hasNext()) {
                Object obj2 = jSONArray2.get(((x0) it5).b());
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                arrayList2.add(c((JSONObject) obj2));
            }
            return new AppBrandOpenMaterialCollection(materialModelB, arrayList, arrayList2);
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.OpenMaterialsTempStorage", "deserializeOpenMaterialCollection, fail since " + e16, null);
            return null;
        }
    }

    public static final MaterialModel b(JSONObject jSONObject) {
        try {
            return new MaterialModel(jSONObject.optString("mimeType"), jSONObject.optString("materialExtension"), jSONObject.getString("materialPath"));
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.OpenMaterialsTempStorage", "deserializeMaterialModel, fail since " + e16, null);
            return null;
        }
    }

    public static final AppBrandOpenMaterialDetailModel c(JSONObject jSONObject) throws JSONException {
        try {
            AppBrandOpenMaterialModel appBrandOpenMaterialModelD = d(jSONObject);
            if (appBrandOpenMaterialModelD == null) {
                return null;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("categories");
            ji5.k kVarL = ji5.p.l(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(d0.q(kVarL, 10));
            Iterator it = kVarL.iterator();
            while (it.hasNext()) {
                Object obj = jSONArray.get(((x0) it).b());
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
                arrayList.add((String) obj);
            }
            AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = new AppBrandOpenMaterialDetailModel(appBrandOpenMaterialModelD.f81220d, appBrandOpenMaterialModelD.f81221e, appBrandOpenMaterialModelD.f81222f, appBrandOpenMaterialModelD.f81223g, appBrandOpenMaterialModelD.f81224h, arrayList, (float) jSONObject.getDouble(oa.b.SCORE), jSONObject.getString("functionDesc"), false, "", p0.f327427d);
            appBrandOpenMaterialDetailModel.f81213d.f81225i = appBrandOpenMaterialModelD.f81225i;
            return appBrandOpenMaterialDetailModel;
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.OpenMaterialsTempStorage", "deserializeOpenMaterialDetailModel, fail since " + e16, null);
            return null;
        }
    }

    public static final AppBrandOpenMaterialModel d(JSONObject jSONObject) throws JSONException {
        try {
            String string = jSONObject.getString("appId");
            int i16 = jSONObject.getInt("versionType");
            String string2 = jSONObject.getString("enterPath");
            String strOptString = jSONObject.optString("iconUrl");
            kotlin.jvm.internal.o.d(strOptString);
            boolean z16 = true;
            if (strOptString.length() == 0) {
                strOptString = null;
            }
            String string3 = jSONObject.getString("functionName");
            String strOptString2 = jSONObject.optString("appName");
            kotlin.jvm.internal.o.d(strOptString2);
            if (strOptString2.length() != 0) {
                z16 = false;
            }
            if (z16) {
                strOptString2 = null;
            }
            AppBrandOpenMaterialModel appBrandOpenMaterialModel = new AppBrandOpenMaterialModel(string, i16, string2, strOptString, string3);
            appBrandOpenMaterialModel.f81225i = strOptString2;
            return appBrandOpenMaterialModel;
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.OpenMaterialsTempStorage", "deserializeOpenMaterialModel, fail since " + e16, null);
            return null;
        }
    }

    public static final JSONObject e(MaterialModel materialModel) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mimeType", materialModel.f81227d);
            jSONObject.put("materialExtension", materialModel.f81228e);
            jSONObject.put("materialPath", materialModel.f81229f);
            return jSONObject;
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.OpenMaterialsTempStorage", "serialize#MaterialModel, fail since " + e16, null);
            return null;
        }
    }

    public static final JSONObject f(AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel) throws JSONException {
        try {
            AppBrandOpenMaterialModel model = appBrandOpenMaterialDetailModel.f81213d;
            kotlin.jvm.internal.o.f(model, "model");
            JSONObject jSONObjectG = g(model);
            if (jSONObjectG == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            List categories = appBrandOpenMaterialDetailModel.f81214e;
            kotlin.jvm.internal.o.f(categories, "categories");
            Iterator it = categories.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            jSONObjectG.put("categories", jSONArray);
            jSONObjectG.put(oa.b.SCORE, Float.valueOf(appBrandOpenMaterialDetailModel.f81215f));
            jSONObjectG.put("functionDesc", appBrandOpenMaterialDetailModel.f81216g);
            return jSONObjectG;
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.OpenMaterialsTempStorage", "serializeOpenMaterialDetailModel, fail since " + e16, null);
            return null;
        }
    }

    public static final JSONObject g(AppBrandOpenMaterialModel appBrandOpenMaterialModel) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appId", appBrandOpenMaterialModel.f81220d);
            jSONObject.put("versionType", appBrandOpenMaterialModel.f81221e);
            jSONObject.put("enterPath", appBrandOpenMaterialModel.f81222f);
            jSONObject.put("iconUrl", appBrandOpenMaterialModel.f81223g);
            jSONObject.put("functionName", appBrandOpenMaterialModel.f81224h);
            jSONObject.put("appName", appBrandOpenMaterialModel.f81225i);
            return jSONObject;
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.OpenMaterialsTempStorage", "serializeOpenMaterialModel, fail since " + e16, null);
            return null;
        }
    }
}
