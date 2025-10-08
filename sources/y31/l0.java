package y31;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONArray;
import wq4.pg3;

/* loaded from: classes4.dex */
public class l0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ p5 f428995a;

    /* renamed from: b */
    public final /* synthetic */ int f428996b;

    /* renamed from: c */
    public final /* synthetic */ m0 f428997c;

    public l0(m0 m0Var, p5 p5Var, int i16) {
        this.f428997c = m0Var;
        this.f428995a = p5Var;
        this.f428996b = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        pg3 pg3Var = (pg3) obj;
        HashMap map = new HashMap();
        m0 m0Var = this.f428997c;
        int i16 = this.f428996b;
        p5 p5Var = this.f428995a;
        if (pg3Var == null) {
            m2.e("MicroMsg.JsApiGetUserAutoFillData", "getUserAutoFillData cgi failed, null response", null);
            map.put("ret", -99);
            p5Var.a(i16, m0Var.r("fail: ErrMsg: cgi fail", map));
        } else {
            int i17 = pg3Var.BaseResponse.f403044d;
            if (i17 != 0) {
                m2.e("MicroMsg.JsApiGetUserAutoFillData", "getUserAutoFillData cgi failed, errCode = %d, errMsg = %s", Integer.valueOf(i17), pg3Var.BaseResponse.f403045e);
                map.put("ret", Integer.valueOf(pg3Var.BaseResponse.f403044d));
                p5Var.a(i16, m0Var.r("fail: ErrMsg:" + pg3Var.BaseResponse.f403045e, map));
            } else {
                m2.j("MicroMsg.JsApiGetUserAutoFillData", "getUserAutoFillData success", null);
                String str = !TextUtils.isEmpty(pg3Var.f407353d) ? pg3Var.f407353d : "";
                String str2 = TextUtils.isEmpty(pg3Var.f407355f) ? "" : pg3Var.f407355f;
                int i18 = pg3Var.f407354e;
                LinkedList linkedList = pg3Var.f407356g;
                m2.j("MicroMsg.JsApiGetUserAutoFillData", "getUserAutoFillData auth_info:%s, auth_status:%d", str2, Integer.valueOf(i18));
                m2.j("MicroMsg.JsApiGetUserAutoFillData", "getUserAutoFillData user_info_json:%s", str);
                map.put("userData", str);
                map.put("authStatus", Integer.valueOf(i18));
                map.put("authInfo", str2);
                if (linkedList != null && linkedList.size() > 0) {
                    map.put("authGroupList", new JSONArray((Collection) linkedList));
                    m2.j("MicroMsg.JsApiGetUserAutoFillData", "getUserAutoFillData authGroupList:%s", new JSONArray((Collection) linkedList).toString());
                }
                p5Var.a(i16, m0Var.r("ok", map));
            }
        }
        return null;
    }
}
