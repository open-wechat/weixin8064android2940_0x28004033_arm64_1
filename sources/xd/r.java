package xd;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.nio.ByteBuffer;
import kotlin.Result;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.yf5;

/* loaded from: classes8.dex */
public final class r extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "responseClientRequest";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException, IllegalAccessException, InstantiationException {
        String str;
        String str2;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        if (yVar == null) {
            return;
        }
        if (jSONObject == null) {
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, u(str2, jSONObject2));
            return;
        }
        int iOptInt = jSONObject.optInt(d4.COL_ID, 0);
        boolean zOptBoolean = jSONObject.optBoolean("support");
        m2.j("Luggage.WXA.JsApiResponseClientRequest", "invoke requestId:" + iOptInt + ", support:" + zOptBoolean, null);
        la1.g gVarA = la1.g.f296997m.a(yVar);
        Object objOpt = jSONObject.opt("data");
        String str4 = gVarA.f297000e;
        m2.j(str4, "handleLibServerResponse(requestId:" + iOptInt + ", support:" + zOptBoolean + ')', null);
        if (zOptBoolean) {
            la1.b bVar = (la1.b) gVarA.f297003h.remove(Integer.valueOf(iOptInt));
            if (bVar == null) {
                m2.e(str4, "handleLibServerResponse supported but missing mario for requestId:" + iOptInt, null);
            } else if (objOpt instanceof ByteBuffer) {
                try {
                    Object objNewInstance = bVar.f296980b.newInstance();
                    kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ResponseProtoBuf");
                    com.tencent.mm.protobuf.f from = ((yf5) objNewInstance).parseFrom(zc1.h.a((ByteBuffer) objOpt));
                    kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ResponseProtoBuf");
                    ((kotlinx.coroutines.r) bVar.f296979a).resumeWith(Result.m311constructorimpl((yf5) from));
                    la1.f fVar = gVarA.f297004i;
                    fVar.getClass();
                    kotlin.jvm.internal.o.e(Integer.valueOf(iOptInt), "null cannot be cast to non-null type kotlin.Any");
                    fVar.removeMessages(fVar.f296995b, Integer.valueOf(iOptInt));
                    m2.j(str4, "handleLibServerResponse succeed for requestId:" + iOptInt, null);
                } catch (Exception e17) {
                    m2.e(str4, "handleLibServerResponse succeed but parse data failed for requestId:" + iOptInt + ", exception:" + e17, null);
                }
            } else {
                m2.e(str4, "handleLibServerResponse succeed but responded data(" + objOpt + ") invalid for requestId:" + iOptInt, null);
            }
        } else {
            gVarA.b(iOptInt);
        }
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 0);
        } catch (Exception e18) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        yVar.a(i16, u(str2, jSONObject3));
    }
}
