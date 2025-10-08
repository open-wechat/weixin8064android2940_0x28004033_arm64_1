package o33;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.plugin.magicbrush.texture.IPCMBExternalInputData;
import com.tencent.mm.sdk.platformtools.z9;
import gl.d4;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.x;
import l23.z;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class h extends b0 {
    @Override // l23.c0
    public String f() {
        return "registerExternalTexture";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject(WxaLiteAppInfo.KEY_EXTRA_DATA);
        int iOptInt = data.optInt(d4.COL_ID);
        String strOptString = data.optString("type");
        af0.c.b("MicroMsg.MBJsApiRegisterExternalTexture", "registerExternalTexture id: " + iOptInt + ", type: " + strOptString, new Object[0]);
        if (!o.b(strOptString, "finder-live")) {
            t(x.f295369c, "type invalid, registerExternalTexture failed, id: " + iOptInt);
            return;
        }
        if (jSONObjectOptJSONObject != null) {
            l.a(z9.f182649a, new IPCMBExternalInputData(a43.l.f954d, iOptInt, null, null, 8, null), b.class, new e(this, jSONObjectOptJSONObject, iOptInt, strOptString));
            return;
        }
        t(x.f295370d, "no extraData, id: " + iOptInt);
    }

    public final void t(z zVar, String str) {
        af0.c.a("MicroMsg.MBJsApiRegisterExternalTexture", "errorCallback, extraErrMsg: " + str, new Object[0]);
        di5.l lVarR = r();
        if (str == null) {
            str = "";
        }
        lVarR.invoke(j(zVar, str));
    }
}
