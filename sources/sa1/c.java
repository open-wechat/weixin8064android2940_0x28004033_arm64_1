package sa1;

import com.tencent.mm.plugin.appbrand.app.k0;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f354217a = new c();

    public final String a(MaterialModel materialModel, boolean z16) {
        String string;
        r4 r4VarA;
        String string2;
        m2.j("MicroMsg.AppBrand.OpenMaterialsTempStorage", "getSessionIdInner, materialModel: " + materialModel + ", remove: " + z16, null);
        JSONObject jSONObjectE = d.e(materialModel);
        if (jSONObjectE == null || (string = jSONObjectE.toString()) == null || (r4VarA = k0.f70805a.a()) == null) {
            return null;
        }
        if (z16) {
            String strConcat = string.concat("#sessionId");
            string2 = r4VarA.getString(strConcat, null);
            r4VarA.remove(strConcat);
        } else {
            string2 = r4VarA.getString(string.concat("#sessionId"), null);
        }
        if (string2 == null) {
            return null;
        }
        m2.j("MicroMsg.AppBrand.OpenMaterialsTempStorage", "getReporterInner, sessionId: ".concat(string2), null);
        return string2;
    }
}
