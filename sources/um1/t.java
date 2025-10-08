package um1;

import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ds;
import wq4.ev2;
import wq4.ic0;
import wq4.ii6;
import wq4.ma0;
import wq4.na0;
import wq4.ql;
import wq4.rr;
import wq4.rr5;
import wq4.s1;
import wq4.s20;
import wq4.t66;
import wq4.ts;
import wq4.xj3;
import wq4.zq;

/* loaded from: classes13.dex */
public abstract class t {
    public static String a(String str) {
        return (TextUtils.isEmpty(str) || "null".equals(str)) ? "" : str;
    }

    public static ql b(JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.e("MicroMsg.CardInfoParser", "parseBluetoothInfo json is null", null);
            return null;
        }
        ql qlVar = new ql();
        qlVar.f408377d = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        qlVar.f408378e = jSONObject.optInt("report_time_interval", 0);
        m2.j("MicroMsg.CardInfoParser", "blueToothInfo.name:%s", qlVar.f408377d);
        return qlVar;
    }

    public static ArrayList c(String str) {
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.CardInfoParser", "parseCardArray jsonContent is null", null);
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("card_array");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                ArrayList arrayList = new ArrayList();
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                    CardInfo cardInfo = new CardInfo();
                    j(cardInfo, jSONObjectOptJSONObject);
                    arrayList.add(cardInfo);
                }
                return arrayList;
            }
            m2.e("MicroMsg.CardInfoParser", "parseCardArray cardItemListJson is null", null);
            return null;
        } catch (JSONException e16) {
            m2.n("MicroMsg.CardInfoParser", e16, "", new Object[0]);
            return null;
        }
    }

    public static LinkedList d(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i16);
            ts tsVar = new ts();
            tsVar.f410998d = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            tsVar.f410999e = jSONObject.optString("sub_title");
            tsVar.f411000f = jSONObject.optString("tips");
            tsVar.f411001g = jSONObject.optString("url");
            tsVar.f411002h = jSONObject.optLong("show_flag");
            tsVar.f411003i = jSONObject.optString("primary_color");
            tsVar.f411004m = jSONObject.optString("secondary_color");
            tsVar.f411005n = jSONObject.optString("icon_url");
            tsVar.f411006o = jSONObject.optString("app_brand_user_name");
            tsVar.f411007p = jSONObject.optString("app_brand_pass");
            tsVar.f411008q = jSONObject.optString("finder_username");
            tsVar.f411009r = jSONObject.optString("feed_id");
            tsVar.f411010s = jSONObject.optString("nonce_id");
            linkedList.add(tsVar);
        }
        return linkedList;
    }

    public static LinkedList e(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            s20 s20VarL = l(jSONArray.getJSONObject(i16));
            if (s20VarL != null) {
                linkedList.add(s20VarL);
            }
        }
        return linkedList;
    }

    public static LinkedList f(JSONArray jSONArray) throws JSONException {
        LinkedList linkedList = new LinkedList();
        if (jSONArray != null) {
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                try {
                    s1 s1Var = new s1();
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    s1Var.f409497d = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
                    s1Var.f409498e = jSONObject.optString("url");
                    s1Var.f409500g = jSONObject.optString("tinyapp_path");
                    s1Var.f409499f = jSONObject.optString("tinyapp_username");
                    linkedList.add(s1Var);
                } catch (JSONException e16) {
                    m2.n("MicroMsg.CardInfoParser", e16, "", new Object[0]);
                }
            }
        }
        return linkedList;
    }

    public static rr g(JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.e("MicroMsg.CardInfoParser", "parserannoucement json is null", null);
            return null;
        }
        rr rrVar = new rr();
        rrVar.f409229d = jSONObject.optInt("type");
        rrVar.f409230e = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
        rrVar.f409231f = jSONObject.optString("url");
        rrVar.f409232g = jSONObject.optInt("endtime");
        rrVar.f409233h = jSONObject.optInt("create_time");
        rrVar.f409234i = jSONObject.optString("thumb_url");
        return rrVar;
    }

    public static zq h(JSONObject jSONObject) {
        LinkedList linkedList = null;
        if (jSONObject == null) {
            m2.e("MicroMsg.CardInfoParser", "parserCardDataInfo json is null", null);
            return null;
        }
        zq zqVar = new zq();
        try {
            zqVar.f416314d = jSONObject.optInt("status");
            zqVar.f416315e = jSONObject.optInt("init_balance");
            zqVar.f416316f = jSONObject.optInt("init_bonus");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cell_list0");
            if (jSONArrayOptJSONArray != null) {
                zqVar.f416317g = d(jSONArrayOptJSONArray);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("cell_list1");
            if (jSONArrayOptJSONArray2 != null) {
                zqVar.f416318h = d(jSONArrayOptJSONArray2);
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("cell_list2");
            if (jSONArrayOptJSONArray3 != null) {
                zqVar.f416319i = d(jSONArrayOptJSONArray3);
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("acceptors");
            if (jSONArrayOptJSONArray4 != null) {
                if (jSONArrayOptJSONArray4.length() != 0) {
                    linkedList = new LinkedList();
                    for (int i16 = 0; i16 < jSONArrayOptJSONArray4.length(); i16++) {
                        linkedList.add((String) jSONArrayOptJSONArray4.get(i16));
                    }
                }
                zqVar.f416320m = linkedList;
            }
            zqVar.f416321n = jSONObject.optInt("avail_num");
            zqVar.f416323p = jSONObject.optInt("code_type");
            zqVar.f416322o = jSONObject.optString("code");
            JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("secondary_fields");
            if (jSONArrayOptJSONArray5 != null) {
                zqVar.f416324q = e(jSONArrayOptJSONArray5);
            }
            zqVar.f416325r = jSONObject.optLong("stock_num");
            zqVar.f416326s = jSONObject.optInt("limit_num");
            zqVar.f416327t = jSONObject.optString("user_report_url");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("third_field");
            if (jSONObjectOptJSONObject != null) {
                zqVar.f416328u = l(jSONObjectOptJSONObject);
            }
            zqVar.f416329v = f(jSONObject.optJSONArray("action_sheets"));
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("card_list_field");
            if (jSONObjectOptJSONObject2 != null) {
                zqVar.f416330w = l(jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("operate_field");
            if (jSONObjectOptJSONObject3 != null) {
                zqVar.f416331x = l(jSONObjectOptJSONObject3);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("limit_field");
            if (jSONObjectOptJSONObject4 != null) {
                zqVar.f416332y = l(jSONObjectOptJSONObject4);
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("detail_table");
            if (jSONObjectOptJSONObject5 != null) {
                zqVar.f416333z = n(jSONObjectOptJSONObject5);
            }
            zqVar.A = jSONObject.optString("background_pic_url");
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("gifting_info_cell");
            if (jSONObjectOptJSONObject6 != null) {
                zqVar.B = l(jSONObjectOptJSONObject6);
            }
            zqVar.C = jSONObject.optString("sign_number");
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("unavailable_qrcode_field");
            if (jSONObjectOptJSONObject7 != null) {
                zqVar.D = l(jSONObjectOptJSONObject7);
            }
            zqVar.E = jSONObject.optBoolean("is_commom_card");
            zqVar.F = jSONObject.optBoolean("is_location_authorized");
            zqVar.G = l(jSONObject.optJSONObject("finder_field"));
            zqVar.H = l(jSONObject.optJSONObject("feed_field"));
        } catch (JSONException e16) {
            m2.n("MicroMsg.CardInfoParser", e16, "", new Object[0]);
        }
        return zqVar;
    }

    public static void i(CardInfo cardInfo, String str) {
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.CardInfoParser", "parserCardItemJson jsonContent is null", null);
            return;
        }
        try {
            j(cardInfo, new JSONObject(str));
        } catch (JSONException e16) {
            m2.n("MicroMsg.CardInfoParser", e16, "", new Object[0]);
        }
    }

    public static void j(CardInfo cardInfo, JSONObject jSONObject) {
        rr5 rr5Var = null;
        if (jSONObject == null) {
            m2.e("MicroMsg.CardInfoParser", "parserCardItemJson json is null", null);
            return;
        }
        cardInfo.field_card_id = a(jSONObject.optString("card_id"));
        cardInfo.field_card_tp_id = a(jSONObject.optString("card_tp_id"));
        cardInfo.field_delete_state_flag = jSONObject.optInt("state_flag");
        cardInfo.field_updateTime = jSONObject.optInt("update_time");
        cardInfo.field_updateSeq = jSONObject.optLong("sequence");
        cardInfo.field_from_username = jSONObject.optString("from_username");
        cardInfo.field_begin_time = jSONObject.optLong("begin_time", 0L);
        cardInfo.field_end_time = jSONObject.optLong("end_time", 0L);
        cardInfo.f89310t1 = jSONObject.optString("encrypt_code");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("card_data_info");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("card_tp_info");
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("share_info");
        cardInfo.f89307q1 = h(jSONObjectOptJSONObject);
        cardInfo.f89306p1 = k(jSONObjectOptJSONObject2);
        if (jSONObjectOptJSONObject3 == null) {
            m2.e("MicroMsg.CardInfoParser", "parserShareInfo json is null", null);
        } else {
            rr5Var = new rr5();
            rr5Var.f409245d = jSONObjectOptJSONObject3.optString("gift_msg_title");
        }
        cardInfo.f89308r1 = rr5Var;
        ds dsVar = cardInfo.f89306p1;
        if (dsVar != null) {
            cardInfo.f89306p1 = dsVar;
            try {
                cardInfo.field_cardTpInfoData = dsVar.toByteArray();
            } catch (Exception e16) {
                m2.e("MicroMsg.CardInfo", "setCardTpInfo fail, ex = %s", e16.getMessage());
            }
            cardInfo.field_block_mask = Integer.toString(cardInfo.f89306p1.B);
            cardInfo.field_card_type = cardInfo.f89306p1.f397566i;
            if (TextUtils.isEmpty(cardInfo.field_card_tp_id)) {
                cardInfo.field_card_tp_id = cardInfo.f89306p1.f397561d;
            }
            if (cardInfo.field_begin_time == 0 && jSONObjectOptJSONObject2 != null) {
                cardInfo.field_begin_time = jSONObjectOptJSONObject2.optLong("begin_time");
            }
            if (cardInfo.field_end_time == 0 && jSONObjectOptJSONObject2 != null) {
                cardInfo.field_end_time = jSONObjectOptJSONObject2.optLong("end_time");
            }
            ic0 ic0Var = cardInfo.f89306p1.f397572p0;
            if (ic0Var != null) {
                cardInfo.field_is_dynamic = ic0Var.f401475d;
            }
        }
        zq zqVar = cardInfo.f89307q1;
        if (zqVar != null) {
            cardInfo.s0(zqVar);
            cardInfo.field_status = cardInfo.f89307q1.f416314d;
        }
        rr5 rr5Var2 = cardInfo.f89308r1;
        if (rr5Var2 != null) {
            cardInfo.f89308r1 = rr5Var2;
            try {
                cardInfo.field_shareInfoData = rr5Var2.toByteArray();
            } catch (Exception e17) {
                m2.e("MicroMsg.CardInfo", "setShareInfo fail, ex = %s", e17.getMessage());
                m2.n("MicroMsg.CardInfo", e17, "", new Object[0]);
            }
        }
        cardInfo.field_local_updateTime = (int) (System.currentTimeMillis() / 1000);
    }

    public static ds k(JSONObject jSONObject) {
        s1 s1Var = null;
        if (jSONObject == null) {
            m2.e("MicroMsg.CardInfoParser", "parserCardTpInfo json is null", null);
            return null;
        }
        ds dsVar = new ds();
        try {
            dsVar.f397561d = jSONObject.optString("card_tp_id");
            dsVar.f397562e = jSONObject.optString("logo_url");
            dsVar.f397563f = jSONObject.optString("appid");
            dsVar.f397564g = jSONObject.optString("app_username");
            dsVar.f397565h = jSONObject.optInt("card_category");
            dsVar.f397566i = jSONObject.optInt("card_type");
            dsVar.f397568m = jSONObject.optString("brand_name");
            dsVar.f397569n = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            dsVar.f397570o = jSONObject.optString("sub_title");
            dsVar.f397571p = jSONObject.optString("color");
            dsVar.f397574q = jSONObject.optString("notice");
            dsVar.f397576r = jSONObject.optString("service_phone");
            dsVar.f397582u = jSONObject.optString("image_text_url");
            dsVar.f397584v = jSONObject.optString("source_icon");
            dsVar.f397586w = jSONObject.optString(oa.b.SOURCE);
            dsVar.f397581t1 = jSONObject.optString("brand_icon_url");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("primary_fields");
            if (jSONArrayOptJSONArray != null) {
                dsVar.f397578s = e(jSONArrayOptJSONArray);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("introduce_fields");
            if (jSONArrayOptJSONArray2 != null) {
                dsVar.f397580t = e(jSONArrayOptJSONArray2);
            }
            dsVar.f397587x = jSONObject.optInt("shop_count");
            dsVar.f397591z = jSONObject.optString("limit_wording");
            dsVar.f397589y = jSONObject.optString("card_type_name");
            dsVar.A = jSONObject.optString("h5_show_url");
            dsVar.B = jSONObject.optInt("block_mask");
            dsVar.C = jSONObject.optString("middle_icon");
            dsVar.D = jSONObject.optString("accept_wording");
            dsVar.E = jSONObject.optLong("control_flag");
            dsVar.F = jSONObject.optString("advertise_wording");
            dsVar.G = jSONObject.optString("advertise_url");
            dsVar.H = jSONObject.optString("public_service_name");
            dsVar.I = g(jSONObject.optJSONObject("announcement"));
            dsVar.f397560J = jSONObject.optString("public_service_tip");
            dsVar.K = jSONObject.optString("primary_sub_title");
            dsVar.L = jSONObject.optInt("gen_type");
            dsVar.M = m(jSONObject.optJSONObject("detail_struct"));
            dsVar.N = s(jSONObject.optJSONObject("use_condition"));
            dsVar.P = p(jSONObject.optJSONObject("follow_box"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("guidance");
            if (jSONObjectOptJSONObject == null) {
                m2.e("MicroMsg.CardInfoParser", "parserActionSheet json is null", null);
            } else {
                s1Var = new s1();
                s1Var.f409497d = jSONObjectOptJSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
                s1Var.f409498e = jSONObjectOptJSONObject.optString("url");
            }
            dsVar.Q = s1Var;
            dsVar.R = jSONObject.optInt("need_direct_jump", 0);
            dsVar.S = jSONObject.optInt("is_acceptable", 0);
            dsVar.T = jSONObject.optString("unacceptable_wording");
            dsVar.U = jSONObject.optInt("has_hongbao", 0);
            dsVar.V = jSONObject.optString("accept_ui_title");
            dsVar.W = jSONObject.optInt("show_accept_view", 0);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("brand_field");
            if (jSONObjectOptJSONObject2 != null) {
                dsVar.X = l(jSONObjectOptJSONObject2);
            }
            dsVar.Y = jSONObject.optString("shop_name");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("pay_and_qrcode_field");
            if (jSONObjectOptJSONObject3 != null) {
                dsVar.Z = l(jSONObjectOptJSONObject3);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("dynamic_qr_code_info");
            if (jSONObjectOptJSONObject4 != null) {
                dsVar.f397572p0 = o(jSONObjectOptJSONObject4);
            }
            dsVar.f397588x0 = jSONObject.optBoolean("is_card_code_exposed");
            dsVar.f397590y0 = jSONObject.optInt("qrcode_correct_level");
            dsVar.f397567l1 = jSONObject.optBoolean("dismiss_qrcode_icon_on_card");
            dsVar.f397573p1 = jSONObject.optBoolean("need_location");
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("bluetooth_info");
            if (jSONObjectOptJSONObject5 != null) {
                dsVar.f397575q1 = b(jSONObjectOptJSONObject5);
            }
            dsVar.f397577r1 = jSONObject.optString("biz_nickname");
            dsVar.f397579s1 = jSONObject.optString("gift_title");
            dsVar.f397581t1 = jSONObject.optString("brand_icon_url");
            dsVar.f397585v1 = jSONObject.optString("advertise_tinyapp_path");
            dsVar.f397583u1 = jSONObject.optString("advertise_tinyapp_username");
        } catch (JSONException e16) {
            m2.n("MicroMsg.CardInfoParser", e16, "", new Object[0]);
        }
        return dsVar;
    }

    public static s20 l(JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.e("MicroMsg.CardInfoParser", "parserThirdFiled json is null", null);
            return null;
        }
        s20 s20Var = new s20();
        s20Var.f409521d = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        s20Var.f409523f = jSONObject.optString("aux_title");
        s20Var.f409522e = jSONObject.optString("sub_title");
        s20Var.f409524g = jSONObject.optString("url");
        s20Var.f409525h = jSONObject.optLong("show_flag");
        s20Var.f409526i = jSONObject.optString("primary_color");
        s20Var.f409527m = jSONObject.optString("secondary_color");
        s20Var.f409528n = jSONObject.optString("icon_url");
        s20Var.f409532r = jSONObject.optString("cell_icon_url");
        s20Var.f409533s = jSONObject.optString("cell_link_icon_url");
        s20Var.f409534t = jSONObject.optString("finder_username");
        s20Var.f409535u = jSONObject.optString("cell_cover_url");
        s20Var.f409536v = jSONObject.optString("cell_center_icon_url");
        s20Var.f409537w = jSONObject.optString("feed_id");
        s20Var.f409538x = jSONObject.optString("nonce_id");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gifting_info");
        if (jSONObjectOptJSONObject != null) {
            xj3 xj3Var = new xj3();
            xj3Var.f414385d = rj.v.b(jSONObjectOptJSONObject.optString("biz_uin"));
            xj3Var.f414386e = jSONObjectOptJSONObject.optString("order_id");
            s20Var.f409529o = xj3Var;
        }
        s20Var.f409530p = jSONObject.optString("app_brand_user_name");
        s20Var.f409531q = jSONObject.optString("app_brand_pass");
        return s20Var;
    }

    public static ma0 m(JSONObject jSONObject) throws JSONException {
        String string;
        if (jSONObject == null) {
            m2.e("MicroMsg.CardInfoParser", "parserDetailStruct json is null", null);
            return null;
        }
        ma0 ma0Var = new ma0();
        ma0Var.f404794d = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        ma0Var.f404795e = jSONObject.optString("url");
        ma0Var.f404796f = jSONObject.optString("abstract");
        ma0Var.f404798h = jSONObject.optString("detail");
        ma0Var.f404799i = jSONObject.optString("ad_title");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("icon_url_list");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            m2.e("MicroMsg.CardInfoParser", "parserDetailStruct icon_url_list is null", null);
        } else {
            LinkedList linkedList = new LinkedList();
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                try {
                    string = jSONArrayOptJSONArray.getString(i16);
                } catch (JSONException e16) {
                    m2.n("MicroMsg.CardInfoParser", e16, "", new Object[0]);
                    m2.e("MicroMsg.CardInfoParser", "getMessage:" + e16.getMessage(), null);
                    string = "";
                }
                linkedList.add(string);
            }
            ma0Var.f404797g = linkedList;
        }
        return ma0Var;
    }

    public static na0 n(JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.e("MicroMsg.CardInfoParser", "parserDetailTable json is null", null);
            return null;
        }
        na0 na0Var = new na0();
        na0Var.f405529d = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        na0Var.f405530e = jSONObject.optString("sub_title");
        na0Var.f405531f = jSONObject.optInt("show_num", 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rows");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            m2.e("MicroMsg.CardInfoParser", "parserDetailTable jsonArray is  null", null);
        } else {
            try {
                na0Var.f405532g = e(jSONArrayOptJSONArray);
            } catch (JSONException e16) {
                m2.n("MicroMsg.CardInfoParser", e16, "", new Object[0]);
                m2.e("MicroMsg.CardInfoParser", e16.getMessage(), null);
            }
        }
        return na0Var;
    }

    public static ic0 o(JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.e("MicroMsg.CardInfoParser", "parserDynamicQrCodeInfo json is null", null);
            return null;
        }
        ic0 ic0Var = new ic0();
        ic0Var.f401475d = jSONObject.optBoolean("is_dynamic");
        ic0Var.f401476e = jSONObject.optBoolean("can_refresh");
        ic0Var.f401477f = jSONObject.optString("refresh_wording");
        m2.j("MicroMsg.CardInfoParser", "is_dynamic:" + ic0Var.f401475d + "\u3000can_refresh:" + ic0Var.f401476e + "\u3000refresh_wording:" + ic0Var.f401477f, null);
        return ic0Var;
    }

    public static ev2 p(JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.e("MicroMsg.CardInfoParser", "parserFollowBox json is null", null);
            return null;
        }
        ev2 ev2Var = new ev2();
        ev2Var.f398527d = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
        ev2Var.f398528e = jSONObject.optInt("follow");
        m2.j("MicroMsg.CardInfoParser", "follow:" + ev2Var.f398528e + "\u3000text:" + ev2Var.f398527d, null);
        return ev2Var;
    }

    public static void q(ShareCardInfo shareCardInfo, String str) {
        rr5 rr5Var;
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.CardInfoParser", "parserShareCardItemJson jsonContent is null", null);
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("share_card");
            if (jSONObjectOptJSONObject == null) {
                m2.e("MicroMsg.CardInfoParser", "parserShareCardItemJson json is null", null);
                return;
            }
            shareCardInfo.field_card_id = a(jSONObjectOptJSONObject.optString("card_id"));
            shareCardInfo.field_card_tp_id = a(jSONObjectOptJSONObject.optString("card_tp_id"));
            shareCardInfo.field_app_id = jSONObjectOptJSONObject.optString(ConstantsKinda.INTENT_LITEAPP_APPID);
            shareCardInfo.field_consumer = jSONObjectOptJSONObject.optString("consumer");
            shareCardInfo.field_share_time = jSONObjectOptJSONObject.optInt("share_time");
            shareCardInfo.field_updateTime = jSONObjectOptJSONObject.optInt("update_time");
            shareCardInfo.field_status = jSONObjectOptJSONObject.optInt("state_flag");
            shareCardInfo.field_updateSeq = jSONObjectOptJSONObject.optLong("sequence");
            shareCardInfo.field_from_username = jSONObjectOptJSONObject.optString("from_user_name");
            shareCardInfo.field_begin_time = jSONObjectOptJSONObject.optLong("begin_time");
            shareCardInfo.field_end_time = jSONObjectOptJSONObject.optInt("end_time");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("card_data_info");
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("card_tp_info");
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("share_info");
            shareCardInfo.Z = h(jSONObjectOptJSONObject2);
            shareCardInfo.Y = k(jSONObjectOptJSONObject3);
            if (jSONObjectOptJSONObject4 == null) {
                m2.e("MicroMsg.CardInfoParser", "parserShareInfo json is null", null);
                rr5Var = null;
            } else {
                rr5Var = new rr5();
                rr5Var.f409245d = jSONObjectOptJSONObject4.optString("gift_msg_title");
            }
            shareCardInfo.f89312p0 = rr5Var;
            zq zqVar = shareCardInfo.Z;
            if (zqVar != null) {
                shareCardInfo.s0(zqVar);
            }
            ds dsVar = shareCardInfo.Y;
            if (dsVar != null) {
                shareCardInfo.Y = dsVar;
                try {
                    shareCardInfo.field_cardTpInfoData = dsVar.toByteArray();
                } catch (Exception e16) {
                    m2.e("MicroMsg.ShareCardInfo", "setCardTpInfo fail, ex = %s", e16.getMessage());
                }
                shareCardInfo.field_end_time = jSONObjectOptJSONObject3.optInt("end_time");
                shareCardInfo.field_begin_time = jSONObjectOptJSONObject3.optInt("begin_time");
            }
            rr5 rr5Var2 = shareCardInfo.f89312p0;
            if (rr5Var2 != null) {
                shareCardInfo.f89312p0 = rr5Var2;
                try {
                    shareCardInfo.field_shareInfoData = rr5Var2.toByteArray();
                } catch (Exception e17) {
                    m2.e("MicroMsg.ShareCardInfo", "setShareInfo fail, ex = %s", e17.getMessage());
                    m2.n("MicroMsg.ShareCardInfo", e17, "", new Object[0]);
                }
            }
            shareCardInfo.field_local_updateTime = (int) (System.currentTimeMillis() / 1000);
        } catch (JSONException e18) {
            m2.n("MicroMsg.CardInfoParser", e18, "", new Object[0]);
            m2.e("MicroMsg.CardInfoParser", e18.getMessage(), null);
        }
    }

    public static t66 r(JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.e("MicroMsg.CardInfoParser", "parserUseCondition json is null", null);
            return null;
        }
        t66 t66Var = new t66();
        t66Var.f410523d = jSONObject.optString("tag");
        t66Var.f410524e = jSONObject.optString("color");
        return t66Var;
    }

    public static ii6 s(JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.e("MicroMsg.CardInfoParser", "parserUseCondition json is null", null);
            return null;
        }
        ii6 ii6Var = new ii6();
        ii6Var.f401628d = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("outer_tag_list");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            m2.e("MicroMsg.CardInfoParser", "parserUseCondition outer_tag_list is null", null);
        } else {
            ii6Var.f401629e = new LinkedList();
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                t66 t66VarR = r(jSONArrayOptJSONArray.optJSONObject(i16));
                if (t66VarR != null) {
                    ii6Var.f401629e.add(t66VarR);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("inner_tag_list");
        if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
            m2.e("MicroMsg.CardInfoParser", "parserUseCondition inner_tag_list is null", null);
        } else {
            ii6Var.f401630f = new LinkedList();
            for (int i17 = 0; i17 < jSONArrayOptJSONArray2.length(); i17++) {
                t66 t66VarR2 = r(jSONArrayOptJSONArray2.optJSONObject(i17));
                if (t66VarR2 != null) {
                    ii6Var.f401630f.add(t66VarR2);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("detail_field");
        if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() <= 0) {
            m2.e("MicroMsg.CardInfoParser", "parserUseCondition detail_field is null", null);
        } else {
            ii6Var.f401631g = e(jSONArrayOptJSONArray3);
        }
        return ii6Var;
    }
}
