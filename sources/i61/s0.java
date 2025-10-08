package i61;

import android.text.TextUtils;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class s0 extends q0 {
    public static final int CTRL_INDEX = 1443;
    public static final String NAME = "sendVoIPChatCmdMsg";

    public s0() {
        ib1.e.a(NAME);
    }

    @Override // i61.q0
    public void F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        m2.j("MicroMsg.OpenVoice.JsApiSendVoIPChatCmdMsg", "on sendVoIPChatCmdMsg invokeImp", null);
        ByteBuffer byteBuffer = (ByteBuffer) jSONObject.opt("data");
        if (byteBuffer == null) {
            m2.e("MicroMsg.OpenVoice.JsApiSendVoIPChatCmdMsg", "buffer is null", null);
            str = TextUtils.isEmpty(null) ? "fail:invalid request parameter" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1001);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str2, jSONObject2));
            return;
        }
        byte[] bArrArray = byteBuffer.array();
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var = o2.INSTANCE;
        int length = bArrArray.length;
        o2Var.getClass();
        int iSendCmdMsg = com.tencent.mm.plugin.cloudvoip.cloudvoice.service.g0.f90470c.SendCmdMsg(bArrArray, length);
        if (iSendCmdMsg == 0) {
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, u(str2, jSONObject3));
            return;
        }
        m2.e("MicroMsg.OpenVoice.JsApiSendVoIPChatCmdMsg", "Failed to send CmdMsg", null);
        str = TextUtils.isEmpty(null) ? "fail:" + iSendCmdMsg : null;
        str2 = str != null ? str : "";
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("errno", iSendCmdMsg);
        } catch (Exception e18) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        c0Var.a(i16, u(str2, jSONObject4));
    }
}
