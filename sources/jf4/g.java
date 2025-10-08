package jf4;

import bv4.n0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import pb0.a3;
import rf4.c1;
import rg0.j1;
import wq4.fl4;

/* loaded from: classes10.dex */
public class g extends com.tencent.mm.wallet_core.tenpay.model.o {
    public g() {
        ((a3) n0.c(a3.class)).Na().f372643d.i("WalletBulletin", "delete from WalletBulletin");
        setRequestData(new HashMap());
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1679;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1679;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/getbannerinfo";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        fl4 fl4Var;
        JSONArray jSONArray;
        int i17;
        m2.j("MicroMsg.NetSceneGetBannerInfo", "NetSceneGetBannerInfo errCode = " + i16 + " " + jSONObject, null);
        if (i16 == 0) {
            ht4.e0 e0Var = c1.D;
            uf4.e eVarNa = ((a3) n0.c(a3.class)).Na();
            if (jSONObject == null || eVarNa == null) {
                StringBuilder sb6 = new StringBuilder("json==null?");
                sb6.append(jSONObject == null);
                sb6.append("  stg==null?");
                sb6.append(eVarNa == null);
                m2.e("MicroMsg.WalletBulletin", sb6.toString(), null);
            } else {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("banner_map");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("banner_content_array");
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("notice_item_array");
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    int i18 = 0;
                    while (i18 < length) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i18);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("banner_type");
                            String strOptString2 = jSONObjectOptJSONObject.optString("banner_template_id");
                            jSONArray = jSONArrayOptJSONArray;
                            i17 = length;
                            m2.j("MicroMsg.WalletBulletin", "sceneid=" + strOptString + "; contentid=" + strOptString2, null);
                            if (!x8.K0(strOptString) && !x8.K0(strOptString2)) {
                                map.put(strOptString, strOptString2);
                                m2.j("MicroMsg.WalletBulletin", "sceneid:" + strOptString + " map contentid:" + strOptString2, null);
                            }
                        } else {
                            jSONArray = jSONArrayOptJSONArray;
                            i17 = length;
                        }
                        i18++;
                        jSONArrayOptJSONArray = jSONArray;
                        length = i17;
                    }
                }
                if (jSONArrayOptJSONArray2 != null) {
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i19 = 0; i19 < length2; i19++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i19);
                        if (jSONObjectOptJSONObject2 != null) {
                            map2.put(jSONObjectOptJSONObject2.optString("banner_template_id"), Integer.valueOf(i19));
                        }
                    }
                }
                if (jSONArrayOptJSONArray3 != null) {
                    for (int i26 = 0; i26 < jSONArrayOptJSONArray3.length(); i26++) {
                        fl4 fl4VarO0 = r1.o0(jSONArrayOptJSONArray3.optJSONObject(i26));
                        if (fl4VarO0 != null) {
                            map3.put(fl4VarO0.f399152h, fl4VarO0);
                        }
                    }
                }
                if (map.size() > 0) {
                    for (String str2 : map.keySet()) {
                        String str3 = (String) map.get(str2);
                        c1 c1Var = new c1();
                        c1Var.field_bulletin_scene = str2;
                        if (map3.containsKey(str3) && (fl4Var = (fl4) map3.get(str3)) != null) {
                            c1Var.field_is_show_notice = fl4Var.f399148d;
                            c1Var.field_wording = fl4Var.f399149e;
                            c1Var.field_jump_url = fl4Var.f399151g;
                            c1Var.field_left_icon = fl4Var.f399150f;
                            c1Var.field_notice_id = fl4Var.f399152h;
                            c1Var.field_type = 2;
                        }
                        if (map2.containsKey(str3)) {
                            m2.j("MicroMsg.WalletBulletin", "find contentid:" + str3 + "in contentMap", null);
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(((Integer) map2.get(str3)).intValue());
                            c1Var.field_bulletin_content = jSONObjectOptJSONObject3.optString("content");
                            c1Var.field_bulletin_url = jSONObjectOptJSONObject3.optString("url");
                            eVarNa.insert(c1Var);
                        }
                    }
                }
            }
            long jOptLong = jSONObject.optLong("banner_update_interval", 0L);
            m2.j("MicroMsg.NetSceneGetBannerInfo", "update_interval=" + jOptLong, null);
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_BULLETIN_UPDATE_INTERVAL_LONG, Long.valueOf(jOptLong));
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("lbs_info");
            if (jSONObjectOptJSONObject4 != null) {
                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject4.optJSONArray("config_array");
                if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                    if (rf4.g0.f345028a == null) {
                        rf4.g0.f345028a = new rf4.g0();
                    }
                    rf4.g0.f345028a.getClass();
                    jSONArrayOptJSONArray4.toString();
                    j1.i();
                    j1.u().d().x(y2.USERINFO_WALLET_LBS_REPORT_CONFIG_STRING_SYNC, jSONArrayOptJSONArray4.toString());
                }
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_LBS_REPORT_DIALOG_TITLE_STRING_SYNC, jSONObjectOptJSONObject4.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_LBS_REPORT_DIALOG_CONTENT_STRING_SYNC, jSONObjectOptJSONObject4.optString("content"));
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("realname_info");
            if (jSONObjectOptJSONObject5 != null) {
                String strOptString3 = jSONObjectOptJSONObject5.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                String strOptString4 = jSONObjectOptJSONObject5.optString("balance_title");
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_RELEAY_NAME_TIP_CONTENT_STRING_SYNC, strOptString3);
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_RELEAY_NAME_BALANCE_CONTENT_STRING_SYNC, strOptString4);
            }
        }
    }
}
