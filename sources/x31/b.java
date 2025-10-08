package x31;

import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1091;
    public static final String NAME = "createInferenceSession";

    /* JADX WARN: Removed duplicated region for block: B:96:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0197  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r31, org.json.JSONObject r32, int r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 592
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x31.b.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }

    public final void C(String str) {
        r6[] r6VarArrE;
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.w() || (r6VarArrE = r6Var.E()) == null) {
            return;
        }
        for (r6 r6Var2 : r6VarArrE) {
            if (r6Var2.w()) {
                String strO = r6Var2.o();
                o.f(strO, "getAbsolutePath(...)");
                C(strO);
            } else {
                r6Var2.L(System.currentTimeMillis());
            }
        }
    }

    public r6 D(l env, JSONObject jSONObject) {
        o.g(env, "env");
        t1 fileSystem = env.getFileSystem();
        if (fileSystem != null) {
            return fileSystem.getAbsoluteFile(jSONObject != null ? jSONObject.optString("model") : null);
        }
        return null;
    }
}
