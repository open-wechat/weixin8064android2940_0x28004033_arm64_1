package y31;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.cb;

/* loaded from: classes4.dex */
public class x0 implements a65.a {
    public x0(y0 y0Var) {
    }

    @Override // a65.a
    public Object call(Object obj) {
        cb cbVar = (cb) obj;
        if (cbVar == null) {
            m2.e("MicroMsg.JsApiRequestAuthUserAutoFillData", "requestAuthUserAutoFillData cgi failed, null response", null);
        } else {
            int i16 = cbVar.BaseResponse.f403044d;
            if (i16 != 0) {
                m2.e("MicroMsg.JsApiRequestAuthUserAutoFillData", "requestAuthUserAutoFillData cgi failed, errCode = %d, errMsg = %s", Integer.valueOf(i16), cbVar.BaseResponse.f403045e);
            } else {
                m2.j("MicroMsg.JsApiRequestAuthUserAutoFillData", "requestAuthUserAutoFillData success", null);
            }
        }
        return null;
    }
}
