package vj;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class n {
    public String A;
    public boolean B;
    public e C;
    public List D;
    public String E;

    /* renamed from: d */
    public String f383191d;

    /* renamed from: e */
    public String f383192e;

    /* renamed from: n */
    public int f383201n;

    /* renamed from: r */
    public String f383205r;

    /* renamed from: u */
    public int f383208u;

    /* renamed from: v */
    public String f383209v;

    /* renamed from: w */
    public boolean f383210w;

    /* renamed from: x */
    public int f383211x;

    /* renamed from: y */
    public m f383212y;

    /* renamed from: z */
    public String f383213z;

    /* renamed from: a */
    public JSONObject f383188a = null;

    /* renamed from: b */
    public boolean f383189b = false;

    /* renamed from: c */
    public boolean f383190c = false;

    /* renamed from: f */
    public List f383193f = null;

    /* renamed from: g */
    public j f383194g = null;

    /* renamed from: h */
    public i f383195h = null;

    /* renamed from: i */
    public h f383196i = null;

    /* renamed from: j */
    public k f383197j = null;

    /* renamed from: k */
    public g f383198k = null;

    /* renamed from: l */
    public boolean f383199l = false;

    /* renamed from: m */
    public boolean f383200m = false;

    /* renamed from: o */
    public boolean f383202o = false;

    /* renamed from: p */
    public int f383203p = 0;

    /* renamed from: q */
    public int f383204q = 0;

    /* renamed from: s */
    public f f383206s = null;

    /* renamed from: t */
    public int f383207t = 0;

    public n() {
        ht4.e0 e0Var = o.f383248y0;
        this.f383208u = 0;
        this.f383210w = false;
        this.B = false;
    }

    public static n a(String str) {
        n nVar = new n();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            try {
                System.currentTimeMillis();
                nVar.f383188a = new JSONObject(str);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizInfo", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            }
        }
        return nVar;
    }

    public e b() {
        JSONObject jSONObject;
        e eVar;
        if (this.C == null && (jSONObject = this.f383188a) != null) {
            String strOptString = jSONObject.optString("AcctTransferInfo");
            if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
                eVar = null;
            } else {
                e eVar2 = new e();
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(strOptString).optJSONArray("origin_name_list");
                    if (jSONArrayOptJSONArray != null) {
                        eVar2.f383012a = new ArrayList();
                        for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                            eVar2.f383012a.add(jSONArrayOptJSONArray.optString(i16));
                        }
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizInfo", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                }
                eVar = eVar2;
            }
            this.C = eVar;
        }
        return this.C;
    }

    public h c() {
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null && this.f383196i == null) {
            String strOptString = jSONObject.optString("MMBizMenu");
            this.E = strOptString;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
                String str = this.E;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfo", "MenuInfo = " + str, null);
                h hVar = new h();
                if (str != null && str.length() > 0) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str);
                        jSONObject2.optInt("update_time");
                        hVar.f383078a = jSONObject2.optInt("type", 0);
                        hVar.f383079b = bu0.g0.d(jSONObject2.optJSONArray("button_list"));
                    } catch (JSONException e16) {
                        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizInfo", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                    }
                }
                this.f383196i = hVar;
            }
        }
        return this.f383196i;
    }

    public g d() {
        String strOptString;
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null && this.f383198k == null && (strOptString = jSONObject.optString("EnterpriseBizInfo")) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfo", "EnterpriseBizInfo = ".concat(strOptString), null);
            g gVar = new g();
            if (strOptString.length() > 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    gVar.f383060a = jSONObject2.optString("belong");
                    jSONObject2.optString("freeze_wording");
                    gVar.f383061b = jSONObject2.optInt("child_type");
                    gVar.f383062c = jSONObject2.optString("home_url");
                    String strOptString2 = jSONObject2.optString("exattr");
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString2)) {
                        gVar.f383063d = null;
                    } else {
                        JSONObject jSONObject3 = new JSONObject(strOptString2);
                        gVar.f383063d = jSONObject3.optString("chat_extension_url");
                        gVar.f383064e = jSONObject3.optLong(ConstantsKinda.INTENT_LITEAPP_APPID);
                    }
                } catch (JSONException e16) {
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizInfo", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                }
            }
            this.f383198k = gVar;
        }
        return this.f383198k;
    }

    public f e() {
        String strOptString;
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null && this.f383206s == null && (strOptString = jSONObject.optString("HardwareBizInfo")) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfo", "HardwareBizInfo = ".concat(strOptString), null);
            f fVar = new f();
            if (strOptString.length() > 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    fVar.f383035a = jSONObject2.optInt("hardware_flag");
                    fVar.f383036b = jSONObject2.optInt("connect_status_display_mode");
                    fVar.f383037c = jSONObject2.optInt("special_internal_brand_type");
                } catch (JSONException e16) {
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizInfo", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                }
            }
            this.f383206s = fVar;
        }
        return this.f383206s;
    }

    public k f() throws JSONException {
        int length;
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null && this.f383197j == null) {
            String strOptString = jSONObject.optString("PayShowInfo");
            k kVar = null;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
                try {
                    k kVar2 = new k();
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    kVar2.f383128a = jSONObject2.optInt("reputation_level", -1);
                    kVar2.f383129b = jSONObject2.optString("scope_of_business");
                    kVar2.f383131d = jSONObject2.optString("guarantee_detail_h5_url");
                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("guarantee_info");
                    if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
                        kVar2.f383130c = new ArrayList();
                        for (int i16 = 0; i16 < length; i16++) {
                            String string = jSONArrayOptJSONArray.getString(i16);
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                                ((ArrayList) kVar2.f383130c).add(string);
                            }
                        }
                    }
                    kVar = kVar2;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizInfo", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                }
            }
            this.f383197j = kVar;
        }
        return this.f383197j;
    }

    public List g() {
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null && this.f383193f == null) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Privilege");
            LinkedList linkedList = new LinkedList();
            if (jSONArrayOptJSONArray != null) {
                try {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        l lVar = new l();
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                        lVar.f383157a = jSONObjectOptJSONObject.optString("icon");
                        lVar.f383158b = jSONObjectOptJSONObject.optString("description");
                        lVar.f383159c = jSONObjectOptJSONObject.optString("description_key");
                        linkedList.add(lVar);
                    }
                } catch (Exception e16) {
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizInfo", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                }
            }
            this.f383193f = linkedList;
        }
        return this.f383193f;
    }

    public m h() {
        String strOptString;
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null && this.f383212y == null && (strOptString = jSONObject.optString("RegisterSource")) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfo", "RegisterSource = %s", strOptString);
            m mVar = new m();
            if (strOptString.length() > 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    mVar.f383178a = jSONObject2.optString("RegisterBody");
                    mVar.f383179b = jSONObject2.optString("IntroUrl");
                    boolean z16 = true;
                    if (jSONObject2.optInt("IsClose", 0) != 1) {
                        z16 = false;
                    }
                    mVar.f383180c = z16;
                    mVar.f383181d = jSONObject2.optBoolean("IsOversea", false);
                    mVar.f383182e = jSONObject2.optString("AboutBizUrl");
                } catch (JSONException e16) {
                    boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizInfo", "exception in RegisterSource:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                }
            }
            this.f383212y = mVar;
        }
        return this.f383212y;
    }

    public int i() {
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null) {
            this.f383204q = jSONObject.optInt("ServiceType", 0);
        }
        return this.f383204q;
    }

    public j j() {
        j jVar;
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null && this.f383194g == null) {
            String strOptString = jSONObject.optString("VerifySource");
            if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
                jVar = null;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfo", "biz verify info is [%s]", strOptString);
                j jVar2 = new j();
                try {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    jVar2.f383109a = jSONObject2.optInt("Type");
                    jVar2.f383110b = jSONObject2.optString("Description");
                    jVar2.f383111c = jSONObject2.optString("Name");
                    jVar2.f383112d = jSONObject2.optString("IntroUrl");
                    jVar2.f383113e = jSONObject2.optString("VerifySubTitle");
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizInfo", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfo", "type[%d],desc[%s],name[%s],url[%s]", Integer.valueOf(jVar2.f383109a), jVar2.f383110b, jVar2.f383111c, jVar2.f383112d);
                jVar = jVar2;
            }
            this.f383194g = jVar;
        }
        return this.f383194g;
    }

    public String k() {
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null) {
            this.f383191d = jSONObject.optString("VerifyContactPromptTitle");
        }
        return this.f383191d;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List l() {
        /*
            r7 = this;
            java.util.List r0 = r7.D
            if (r0 != 0) goto L80
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r7.D = r0
            org.json.JSONObject r0 = r7.f383188a
            if (r0 == 0) goto L80
            java.lang.String r1 = "BindWxaInfo"
            java.lang.String r0 = r0.optString(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            if (r1 != 0) goto L22
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L22
            r1.<init>(r0)     // Catch: org.json.JSONException -> L22
            goto L23
        L22:
            r1 = r2
        L23:
            if (r1 == 0) goto L2c
            java.lang.String r0 = "wxaEntryInfo"
            org.json.JSONArray r2 = r1.optJSONArray(r0)
        L2c:
            if (r2 == 0) goto L80
            r0 = 0
        L2f:
            int r1 = r2.length()
            if (r0 >= r1) goto L80
            org.json.JSONObject r1 = r2.optJSONObject(r0)
            if (r1 != 0) goto L3c
            goto L7d
        L3c:
            java.lang.String r3 = "username"
            java.lang.String r3 = r1.optString(r3)
            java.lang.String r4 = "title"
            java.lang.String r4 = r1.optString(r4)
            java.lang.String r5 = "title_key"
            java.lang.String r5 = r1.optString(r5)
            java.lang.String r6 = "icon_url"
            java.lang.String r1 = r1.optString(r6)
            boolean r6 = android.text.TextUtils.isEmpty(r3)
            if (r6 == 0) goto L5e
            goto L7d
        L5e:
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            if (r6 == 0) goto L6b
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto L6b
            goto L7d
        L6b:
            com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaEntryInfo r6 = new com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaEntryInfo
            r6.<init>()
            r6.f73008d = r3
            r6.f73009e = r4
            r6.f73010f = r5
            r6.f73011g = r1
            java.util.List r1 = r7.D
            r1.add(r6)
        L7d:
            int r0 = r0 + 1
            goto L2f
        L80:
            java.util.List r0 = r7.D
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vj.n.l():java.util.List");
    }

    public boolean m() {
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null && jSONObject.optJSONObject("WifiBizInfo") != null && this.f383188a.optJSONObject("WifiBizInfo").optInt("IsWXWiFi") == 1) {
            this.B = true;
        }
        return this.B;
    }

    public boolean n() {
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null) {
            this.f383199l = com.tencent.mm.sdk.platformtools.x8.O(jSONObject.optString("ReportLocationType"), 0) > 0;
        }
        return this.f383199l;
    }

    public boolean o() {
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null) {
            this.f383190c = "1".equals(jSONObject.optString("IsShowMember"));
        }
        return this.f383190c;
    }

    public boolean p() {
        JSONObject jSONObject = this.f383188a;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("NotifyManage");
            ht4.e0 e0Var = o.f383248y0;
            this.f383208u = com.tencent.mm.sdk.platformtools.x8.O(strOptString, 0);
        }
        int i16 = this.f383208u;
        ht4.e0 e0Var2 = o.f383248y0;
        return i16 == 1;
    }
}
