package bu0;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gf5.r5;
import gf5.s5;
import gf5.u5;
import gf5.x5;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class g0 {

    /* renamed from: a */
    public int f17827a;

    /* renamed from: b */
    public int f17828b;

    /* renamed from: c */
    public String f17829c;

    /* renamed from: d */
    public String f17830d;

    /* renamed from: e */
    public String f17831e;

    /* renamed from: f */
    public String f17832f;

    /* renamed from: g */
    public List f17833g = null;

    /* renamed from: h */
    public String f17834h;

    /* renamed from: i */
    public int f17835i;

    /* renamed from: j */
    public String f17836j;

    /* renamed from: k */
    public int f17837k;

    /* renamed from: l */
    public x5 f17838l;

    public static LinkedList c(Map map) {
        int iO;
        if (map != null && (iO = x8.O((String) map.get(".msg.appmsg.buttonlist.$count"), 0)) > 0) {
            try {
                LinkedList linkedList = new LinkedList();
                for (int i16 = 0; i16 < iO; i16++) {
                    g0 g0Var = new g0();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(".msg.appmsg.buttonlist.button");
                    sb6.append(i16 != 0 ? "" + i16 : "");
                    String string = sb6.toString();
                    g0Var.f17827a = x8.O((String) map.get(string + ".id"), 0);
                    g0Var.f17828b = x8.O((String) map.get(string + ".type"), 0);
                    g0Var.f17829c = (String) map.get(string + ".name");
                    g0Var.f17830d = (String) map.get(string + ".key");
                    g0Var.f17831e = (String) map.get(string + ".value");
                    g0Var.f17835i = x8.O((String) map.get(string + ".acttype"), 0);
                    linkedList.add(g0Var);
                }
                return linkedList;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizMenuItem", "exception:%s", c4.c(e16));
            }
        }
        return null;
    }

    public static List d(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                g0 g0Var = new g0();
                g0Var.f17827a = jSONObject.getInt(d4.COL_ID);
                g0Var.f17828b = jSONObject.getInt("type");
                g0Var.f17829c = jSONObject.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                g0Var.f17830d = jSONObject.getString("key");
                g0Var.f17831e = jSONObject.optString("value");
                g0Var.f17832f = jSONObject.optString("native_url");
                g0Var.f17833g = d(jSONObject.optJSONArray("sub_button_list"));
                g0Var.f17835i = jSONObject.optInt("acttype");
                g0Var.f17837k = jSONObject.optInt("show_icon_type", 0);
                g0Var.f17838l = e(jSONObject.optJSONObject("menu_ecs_data"));
                arrayList.add(g0Var);
            }
            return arrayList;
        } catch (JSONException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizMenuItem", "exception:%s", c4.c(e16));
            return null;
        }
    }

    public static x5 e(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.optJSONObject("jump_info") == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("jump_info");
        x5 x5Var = new x5();
        x5Var.f246008d = jSONObjectOptJSONObject.optInt("jumpBizType", 0);
        boolean[] zArr = x5Var.f246018q;
        zArr[1] = true;
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("jumpPriority");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            x5Var.f246012h = new LinkedList();
            zArr[5] = true;
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                x5Var.f246012h.add(jSONArrayOptJSONArray.optString(i16));
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("mini_app_info");
        if (jSONObjectOptJSONObject2 != null) {
            u5 u5Var = new u5();
            u5Var.f244891d = jSONObjectOptJSONObject2.optString("appid");
            boolean[] zArr2 = u5Var.f244904t;
            zArr2[1] = true;
            u5Var.f244893f = jSONObjectOptJSONObject2.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
            zArr2[3] = true;
            u5Var.f244892e = jSONObjectOptJSONObject2.optString("app_username");
            zArr2[2] = true;
            u5Var.e(jSONObjectOptJSONObject2.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1035));
            u5Var.f(jSONObjectOptJSONObject2.optString("scene_note"));
            u5Var.f244896i = jSONObjectOptJSONObject2.optInt("version_type", 0);
            zArr2[6] = true;
            x5Var.f246009e = u5Var;
            zArr[2] = true;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("lite_app_info");
        if (jSONObjectOptJSONObject3 != null) {
            s5 s5Var = new s5();
            s5Var.f244160d = jSONObjectOptJSONObject3.optString("appid");
            boolean[] zArr3 = s5Var.f244164h;
            zArr3[1] = true;
            s5Var.f244161e = jSONObjectOptJSONObject3.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
            zArr3[2] = true;
            s5Var.f244162f = jSONObjectOptJSONObject3.optString("query");
            zArr3[3] = true;
            s5Var.f244163g = jSONObjectOptJSONObject3.optString("default_url");
            zArr3[4] = true;
            x5Var.f246010f = s5Var;
            zArr[3] = true;
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("html5_info");
        if (jSONObjectOptJSONObject4 != null) {
            r5 r5Var = new r5();
            r5Var.f243903d = jSONObjectOptJSONObject4.optString("url");
            r5Var.f243906g[1] = true;
            x5Var.f246011g = r5Var;
            zArr[4] = true;
        }
        return x5Var;
    }

    public void a(ArrayList arrayList) throws JSONException {
        if (arrayList == null || arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizMenuItem", "value null!", null);
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pic_md5", str);
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("pics", jSONArray);
            this.f17836j = jSONObject2.toString();
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizMenuItem", e16.toString(), null);
        }
    }

    public String b() {
        if (this.f17836j == null) {
            this.f17836j = "";
        }
        if (this.f17834h == null) {
            if (this.f17828b == 4) {
                this.f17834h = "menu_action_start";
            } else {
                this.f17834h = "menu_click";
            }
        }
        return String.format("%s<info><id><![CDATA[%d]]></id><key><![CDATA[%s]]></key><status><![CDATA[%s]]></status><content><![CDATA[%s]]></content></info>", "#bizmenu#", Integer.valueOf(this.f17827a), this.f17830d, this.f17834h, this.f17836j);
    }

    public String toString() {
        Object[] objArr = new Object[7];
        objArr[0] = Integer.valueOf(this.f17827a);
        objArr[1] = Integer.valueOf(this.f17835i);
        objArr[2] = Integer.valueOf(this.f17828b);
        String str = this.f17829c;
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        String str2 = this.f17830d;
        if (str2 == null) {
            str2 = "";
        }
        objArr[4] = str2;
        String str3 = this.f17831e;
        if (str3 == null) {
            str3 = "";
        }
        objArr[5] = str3;
        String str4 = this.f17836j;
        objArr[6] = str4 != null ? str4 : "";
        return String.format("id:%d, type:%d, acttype:%s, name:%s, key:%s, value:%s, content:%s", objArr);
    }
}
