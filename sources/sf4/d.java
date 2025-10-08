package sf4;

import android.telephony.TelephonyManager;
import android.util.SparseArray;
import bv4.n0;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;
import com.tencent.mm.plugin.wallet_core.model.mall.MallNews;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.nw2;
import wq4.o03;
import wq4.ot6;
import wq4.ow2;

/* loaded from: classes10.dex */
public abstract class d {
    public static String a() {
        TelephonyManager telephonyManager = (TelephonyManager) a3.f181960a.getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getNetworkCountryIso() : "";
    }

    public static ArrayList b(int i16) {
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = d(i16).f406173d;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ow2 ow2Var = (ow2) it.next();
                if (ow2Var != null) {
                    Iterator it5 = ow2Var.f406853e.iterator();
                    while (it5.hasNext()) {
                        nw2 nw2Var = (nw2) it5.next();
                        if (nw2Var != null) {
                            nw2Var.f406091n = ow2Var.f406852d.f406792d;
                            arrayList.add(nw2Var);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static SparseArray c(int i16) {
        SparseArray sparseArray = new SparseArray();
        LinkedList linkedList = d(i16).f406173d;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ow2 ow2Var = (ow2) it.next();
                if (ow2Var != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it5 = ow2Var.f406853e.iterator();
                    while (it5.hasNext()) {
                        nw2 nw2Var = (nw2) it5.next();
                        if (nw2Var != null) {
                            arrayList.add(Integer.valueOf(nw2Var.f406084d.f404401d));
                        }
                    }
                    sparseArray.put(ow2Var.f406852d.f406792d, arrayList);
                }
            }
        }
        return sparseArray;
    }

    public static o03 d(int i16) {
        o03 o03Var = new o03();
        String str = (String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().i(f(i16), null);
        if (x8.K0(str)) {
            m2.j("MicroMsg.MallLogic", "getMallNewFunctionListRespone is null", null);
        } else {
            try {
                o03Var.parseFrom(vc5.e.c(str));
                m2.j("MicroMsg.MallLogic", "getMallNewFunctionListRespone success", null);
            } catch (Exception e16) {
                m2.e("MicroMsg.MallLogic", "getMallNewFunctionListRespone fail, " + e16.getLocalizedMessage(), null);
            }
        }
        return o03Var;
    }

    public static SparseArray e(int i16) {
        ot6 ot6Var;
        SparseArray sparseArray = new SparseArray();
        LinkedList linkedList = d(i16).f406173d;
        if (linkedList != null) {
            for (int i17 = 0; i17 < linkedList.size(); i17++) {
                ow2 ow2Var = (ow2) linkedList.get(i17);
                if (ow2Var != null && (ot6Var = ow2Var.f406852d) != null) {
                    sparseArray.put(ot6Var.f406792d, Integer.valueOf(i17 + 1));
                }
            }
        }
        return sparseArray;
    }

    public static y2 f(int i16) {
        m2.j("MicroMsg.MallLogic", "getStoreInfoKey walletRegion\uff1a%s", Integer.valueOf(i16));
        return i16 != 2 ? i16 != 4 ? i16 != 8 ? y2.WALLET_MALL_FUNCTION_LIST_RESPONE_NEW_STRING_SYNC : y2.WALLET_MALL_FUNCTION_LIST_RESPONE_NEW_HK_STRING_SYNC : y2.WALLET_MALL_FUNCTION_LIST_RESPONE_NEW_ZA_STRING_SYNC : y2.WALLET_MALL_FUNCTION_LIST_RESPONE_NEW_MY_STRING_SYNC;
    }

    public static ArrayList g(JSONArray jSONArray) {
        if (jSONArray == null) {
            m2.s("MicroMsg.MallLogic", "func[parseBannerActList], jsonArr null", null);
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                a aVar = new a();
                aVar.f355717a = jSONObject.optInt("banner_id");
                aVar.f355718b = jSONObject.optString("banner_title");
                aVar.f355719c = jSONObject.optString("banner_link");
                arrayList.add(aVar);
            }
            return arrayList;
        } catch (JSONException e16) {
            m2.s("MicroMsg.MallLogic", "func[parseBannerActList], exp:" + e16.getMessage(), null);
            return null;
        }
    }

    public static ArrayList h(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                MallFunction mallFunction = new MallFunction();
                mallFunction.f169789d = jSONObject.getString("func_id");
                mallFunction.f169790e = jSONObject.getString("func_name");
                mallFunction.f169791f = jSONObject.optString("func_icon_url");
                mallFunction.f169792g = jSONObject.optString("hd_icon_url");
                mallFunction.f169793h = jSONObject.optString("func_foregroud_icon_url");
                mallFunction.f169794i = jSONObject.optString("native_url");
                mallFunction.f169795m = jSONObject.optString("h5_url");
                mallFunction.f169798p = jSONObject.optInt("property_type", 0);
                mallFunction.f169799q = jSONObject.optString("third_party_disclaimer");
                mallFunction.f169800r = jSONObject.optInt("download_restrict", 0);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("remark_name_list");
                if (jSONArrayOptJSONArray != null) {
                    mallFunction.f169796n = new ArrayList();
                    int length2 = jSONArrayOptJSONArray.length();
                    for (int i17 = 0; i17 < length2; i17++) {
                        mallFunction.f169796n.add(jSONArrayOptJSONArray.getString(i17));
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("activity_info_list");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() != 0) {
                    mallFunction.f169797o = j(mallFunction.f169789d, jSONArrayOptJSONArray2.getJSONObject(0));
                }
                arrayList.add(mallFunction);
            }
            return arrayList;
        } catch (JSONException e16) {
            m2.n("MicroMsg.MallLogic", e16, "", new Object[0]);
            return null;
        }
    }

    public static ArrayList i(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    MallNews mallNews = new MallNews(jSONObject.optString("activity_jump_funcid"));
                    mallNews.f169808n = jSONObject.optString("activity_icon_link");
                    mallNews.f169806i = jSONObject.optString("activity_msg_content");
                    mallNews.f169810p = jSONObject.optString("activity_tips");
                    arrayList.add(mallNews);
                }
                return arrayList;
            } catch (JSONException e16) {
                m2.n("MicroMsg.MallLogic", e16, "", new Object[0]);
            }
        }
        return null;
    }

    public static MallNews j(String str, JSONObject jSONObject) {
        MallNews mallNews = new MallNews(str);
        mallNews.f169804g = jSONObject.optString(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID);
        mallNews.f169805h = jSONObject.optString("activity_ticket");
        mallNews.f169806i = jSONObject.optString("activity_msg_content");
        mallNews.f169807m = jSONObject.optString("activity_link");
        mallNews.f169808n = jSONObject.optString("activity_icon_link");
        mallNews.f169809o = jSONObject.optInt("activity_expired_time");
        mallNews.f169810p = jSONObject.optString("activity_tips");
        mallNews.f169813s = jSONObject.optInt("activity_type");
        mallNews.f169814t = jSONObject.optString("activity_url");
        mallNews.f169811q = jSONObject.optInt("is_msg_reserved");
        return mallNews;
    }

    public static SparseArray k(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            m2.s("MicroMsg.MallLogic", "func[parseTypeNameMap], jsonArr null", null);
            return null;
        }
        try {
            SparseArray sparseArray = new SparseArray();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                int iOptInt = jSONObject.optInt("type_id", 0);
                if (iOptInt != 0) {
                    sparseArray.put(iOptInt, jSONObject.optString("type_name"));
                }
            }
            return sparseArray;
        } catch (JSONException e16) {
            m2.s("MicroMsg.MallLogic", "func[parseBannerActList], exp:" + e16.getMessage(), null);
            return null;
        }
    }
}
