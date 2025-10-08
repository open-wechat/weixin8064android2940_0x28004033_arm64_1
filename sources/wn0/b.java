package wn0;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.n0;
import rd5.t0;

/* loaded from: classes.dex */
public final class b extends f {
    public static final int CTRL_INDEX = 1522;
    public static final String NAME = "applyHPatch";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject data, int i16) throws JSONException {
        c0 env = (c0) lVar;
        o.g(env, "env");
        o.g(data, "data");
        m2.j("AppBrand.WVA.JsApiApplyHPatch", "HPatch in jsapi", null);
        t1 fileSystem = env.getFileSystem();
        o.d(fileSystem);
        r6 absoluteFile = fileSystem.getAbsoluteFile(data.optString("oldFile"));
        r6 absoluteFile2 = fileSystem.getAbsoluteFile(data.optString("patchFile"));
        r6 r6VarResolvePath = fileSystem.resolvePath(data.optString("newFile"));
        if (absoluteFile != null && absoluteFile2 != null && r6VarResolvePath != null) {
            m2.j("AppBrand.WVA.JsApiApplyHPatch", "HPatch resolve path: ok: oldFile=" + absoluteFile + ", patch=" + absoluteFile2 + ", newFile=" + r6VarResolvePath, null);
            ((t0) t0.f344539d).g(new a(absoluteFile, absoluteFile2, r6VarResolvePath, env, i16, this));
            return;
        }
        m2.e("AppBrand.WVA.JsApiApplyHPatch", "HPatch resolve path: failed: oldFile=" + absoluteFile + ", patch=" + absoluteFile2 + ", newFile=" + r6VarResolvePath, null);
        ArrayList arrayList = new ArrayList();
        if (absoluteFile == null) {
            arrayList.add("oldFile");
        }
        if (absoluteFile2 == null) {
            arrayList.add("patchFile");
        }
        if (r6VarResolvePath == null) {
            arrayList.add("newFile");
        }
        String strConcat = "fail: path invalid: ".concat(n0.e0(arrayList, null, null, null, 0, null, null, 63, null));
        if (TextUtils.isEmpty(strConcat)) {
            strConcat = "fail:jsapi invalid request data";
        }
        if (strConcat == null) {
            strConcat = "";
        }
        String str = strConcat;
        String str2 = z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 101);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        env.a(i16, u(str, jSONObject));
    }
}
