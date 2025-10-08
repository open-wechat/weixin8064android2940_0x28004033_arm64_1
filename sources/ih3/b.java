package ih3;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.recharge.model.MallRechargeProduct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class b {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        String strReplaceAll = str.replaceAll("\\D", "");
        return strReplaceAll.startsWith("86") ? strReplaceAll.substring(2) : strReplaceAll;
    }

    public static String b(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder(str.replaceAll(" ", ""));
        int length = sb6.length();
        if (length < 4) {
            return sb6.toString();
        }
        sb6.insert(3, ' ');
        if (length >= 8) {
            sb6.insert(8, ' ');
        }
        return sb6.toString();
    }

    public static MallRechargeProduct c(String str, JSONObject jSONObject) {
        MallRechargeProduct mallRechargeProduct = new MallRechargeProduct(jSONObject.optInt("need_getlatestinfo", 1) == 1);
        mallRechargeProduct.f145854d = str;
        mallRechargeProduct.f145856f = jSONObject.getString("product_id");
        mallRechargeProduct.f145857g = jSONObject.getString("product_name");
        mallRechargeProduct.f145858h = jSONObject.optString("product_desc");
        mallRechargeProduct.f145859i = jSONObject.getInt("product_min_price") / 100.0f;
        mallRechargeProduct.f145860m = jSONObject.getInt("product_max_price") / 100.0f;
        mallRechargeProduct.f145855e = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_APPID);
        mallRechargeProduct.f145861n = jSONObject.getInt("is_infinite") == 1;
        mallRechargeProduct.f145862o = jSONObject.getInt("left_count");
        mallRechargeProduct.f145863p = jSONObject.getInt("discount");
        mallRechargeProduct.f145864q = jSONObject.optInt("is_default_choose", 0) == 1;
        mallRechargeProduct.f145865r = jSONObject.optInt("product_type", 0);
        return mallRechargeProduct;
    }

    public static ArrayList d(String str, JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                arrayList.add(c(str, jSONArray.getJSONObject(i16)));
            }
            return arrayList;
        } catch (JSONException e16) {
            m2.n("MicroMsg.MallLogic", e16, "", new Object[0]);
            return null;
        }
    }
}
