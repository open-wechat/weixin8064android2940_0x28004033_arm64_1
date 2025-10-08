package com.tencent.mm.plugin.websearch;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e9;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import f74.a5;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import mh4.a2;
import mh4.e3;
import mh4.n2;
import nt0.b2;
import nt0.x1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pa0.k3;
import pq3.u4;
import r53.i3;
import tq4.lf;
import vj.w8;
import wq4.ax6;
import wq4.de5;
import wq4.ef4;
import wq4.ff4;
import wq4.i70;
import wq4.lu6;
import wq4.sv3;
import yb0.g3;
import yt.u2;

/* loaded from: classes9.dex */
public class r0 implements com.tencent.mm.modelbase.u0, mh4.s0 {

    /* renamed from: d */
    public final Set f171591d;

    /* renamed from: f */
    public long f171593f;

    /* renamed from: g */
    public final HashMap f171594g;

    /* renamed from: h */
    public mh4.t1 f171595h;

    /* renamed from: o */
    public List f171599o;

    /* renamed from: p */
    public final a5 f171600p;

    /* renamed from: q */
    public yh4.k f171601q;

    /* renamed from: r */
    public yh4.l f171602r;

    /* renamed from: s */
    public mh4.k1 f171603s;

    /* renamed from: e */
    public final es2.x f171592e = new g0(this);

    /* renamed from: i */
    public final mh4.d1 f171596i = new i0(this);

    /* renamed from: m */
    public final Map f171597m = new HashMap();

    /* renamed from: n */
    public final mh4.m0 f171598n = new mh4.m0();

    public r0() {
        k0 k0Var = new k0(this);
        this.f171600p = k0Var;
        m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "create FTSWebViewLogic", null);
        this.f171594g = new HashMap();
        this.f171591d = Collections.synchronizedSet(new HashSet());
        ((k3) ((w8) bv4.n0.c(w8.class))).aa(k0Var);
        rg0.j1.d().a(2975, this);
    }

    public boolean a(Map map) {
        m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "doSearchWebQuery %s", map.toString());
        rg0.j1.d().g(new mh4.m1(o1.e(map, "requestId"), o1.e(map, "commReq"), o1.d(map, "webview_instance_id", -1)));
        return false;
    }

    public mh4.c b(int i16, int i17, boolean z16) {
        String strA = mh4.c.a(lh3.l.a(), i16, i17, true);
        HashMap map = this.f171594g;
        if (map.get(strA) == null) {
            mh4.c cVar = new mh4.c();
            cVar.d(lh3.l.a(), i16, i17);
            map.put(strA, cVar);
        }
        return (mh4.c) map.get(strA);
    }

    public String c(int i16, int i17, boolean z16) {
        String strA = mh4.c.a(lh3.l.a(), i16, i17, z16);
        HashMap map = this.f171594g;
        if (map.get(strA) == null) {
            mh4.c cVar = new mh4.c();
            cVar.d(lh3.l.a(), i16, i17);
            map.put(strA, cVar);
        }
        mh4.c cVar2 = (mh4.c) map.get(strA);
        String str = cVar2.c() ? cVar2.f305034c : "";
        return x8.K0(str) ? "" : str;
    }

    public final void d(yh4.l lVar, int i16, int i17, int i18) {
        String strD;
        lVar.getClass();
        JSONObject jSONObject = new JSONObject();
        if (lVar.f436976e && i16 >= 0 && i17 > 0) {
            int size = (i17 + i16) - 1;
            if (size > lVar.f436974c.size() - 1) {
                size = lVar.f436974c.size() - 1;
            }
            if (size >= i16) {
                try {
                    jSONObject.put("continueFlag", size == lVar.f436974c.size() - 1 ? 0 : 1);
                    jSONObject.put("offset", size + 1);
                    jSONObject.put("query", lVar.f436957a);
                    jSONObject.put("ret", 0);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("count", (size - i16) + 1);
                    jSONObject2.put("totalCount", b2.n());
                    JSONArray jSONArray = new JSONArray();
                    while (i16 <= size) {
                        fs2.w wVar = (fs2.w) lVar.f436974c.get(i16);
                        JSONObject jSONObject3 = new JSONObject();
                        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(wVar.f233145e, true);
                        jSONObject3.put("userName", d3VarN.h1());
                        jSONObject3.put("nickName", d3VarN.S0());
                        lVar.b(wVar, d3VarN, jSONObject3);
                        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                        com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(d3VarN.h1());
                        if (q0VarQ0 != null) {
                            strD = q0VarQ0.d();
                            if (x8.K0(strD)) {
                                strD = q0VarQ0.c();
                            }
                        } else {
                            strD = "";
                        }
                        jSONObject3.put("thumbUrl", strD);
                        jSONArray.put(jSONObject3);
                        i16++;
                    }
                    jSONObject2.put("items", jSONArray);
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(jSONObject2);
                    jSONObject.put("data", jSONArray2);
                } catch (JSONException e16) {
                    m2.n("JsapiFtsMatchContact", e16, "", new Object[0]);
                }
            }
        }
        ((cj4.e) ((g3) bv4.n0.c(g3.class))).getClass();
        com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(i18);
        y0VarA.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("fts_key_json_data", jSONObject.toString());
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = y0VarA.f175455x;
            if (z0Var != null) {
                z0Var.callback(137, bundle);
            }
        } catch (RemoteException e17) {
            m2.s("MicroMsg.MsgHandler", "onSearchSuggestionDataReady exception" + e17.getMessage(), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.HashMap] */
    public String e(String str) {
        ?? EmptyMap;
        if (TextUtils.isEmpty(str)) {
            EmptyMap = Collections.emptyMap();
        } else {
            EmptyMap = new HashMap();
            Uri uri = Uri.parse(str);
            new HashSet();
            for (String str2 : uri.getQueryParameterNames()) {
                EmptyMap.put(str2, uri.getQueryParameter(str2));
            }
        }
        if (EmptyMap == 0) {
            return null;
        }
        Object obj = EmptyMap.get("search_click_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public boolean f(Map map) {
        int i16;
        m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "getTeachSearchData: %s", map);
        int iD = o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        int iD2 = o1.d(map, "type", 0);
        int iD3 = o1.d(map, "requestType", 0);
        int iO1 = x8.o1(map.get("webview_instance_id"), -1);
        String str = (String) map.get("requestId");
        String str2 = (String) map.get("guideInfo");
        String str3 = (String) map.get("sessionId");
        boolean zC = o1.c(map, "ignoreCache", false);
        if (iD3 == 0) {
            mh4.c cVarB = b(iD, iD2, true);
            if (!cVarB.c() || zC) {
                ((z0) ((d0) ((t0) bv4.n0.c(t0.class)).Ca()).f171501o).d(2, str, Integer.valueOf(iO1), new h0(this, iO1, map, iD, iD2, str, str3, str2), this.f171596i);
            } else {
                m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "getTeachSearchData hit the cache: webviewID = %d %d %d %d %d, data %s", Integer.valueOf(iO1), Integer.valueOf(cVarB.f305032a), Long.valueOf(cVarB.f305035d), Long.valueOf(cVarB.f305036e), Integer.valueOf(cVarB.f305033b), cVarB.f305034c);
                ((cj4.e) ((g3) bv4.n0.c(g3.class))).Fa(iO1, iD3, cVarB.f305034c, 1, str);
                int i17 = cVarB.f305032a;
                if (i17 == 20 && (i16 = cVarB.f305033b) == 0) {
                    e3.b(i17, 0, cVarB.f305037f, i16, 2, cVarB.b(), 1);
                } else {
                    e3.b(i17, 0, cVarB.f305037f, cVarB.f305033b, 1, "", 0);
                }
            }
        } else {
            ff4 ff4VarC = n2.c();
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray2 = new JSONArray();
                for (int size = ff4VarC.f399022d.size() - 1; size >= 0; size--) {
                    JSONObject jSONObject3 = new JSONObject();
                    ef4 ef4Var = (ef4) ff4VarC.f399022d.get(size);
                    if (b2.H(ef4Var.f398166d)) {
                        u2 u2Var = (u2) bv4.n0.c(u2.class);
                        String str4 = ef4Var.f398166d;
                        ((xt.o) u2Var).getClass();
                        String str5 = bu0.z.b(str4).field_brandIconURL;
                        if (!x8.K0(str5)) {
                            jSONObject3.put("avatarUrl", str5);
                            jSONObject3.put("userName", ef4Var.f398166d);
                            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                            String str6 = ef4Var.f398166d;
                            ((o53.a) u0Var).getClass();
                            jSONObject3.put("nickName", x1.c(str6));
                            jSONArray2.put(jSONObject3);
                        }
                    }
                }
                jSONObject2.put("items", jSONArray2);
                jSONObject2.put("type", 5);
                jSONObject2.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
                jSONArray.put(jSONObject2);
                jSONObject.put("data", jSONArray);
                ((cj4.e) ((g3) bv4.n0.c(g3.class))).Fa(iO1, 1, jSONObject.toString(), 1, str);
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.FTSWebViewLogic", e16, "gen mostSearchBizContactList error", new Object[0]);
            }
        }
        return false;
    }

    public String g(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            jSONObject.put("searchClickId", str);
            return jSONObject.toString();
        } catch (JSONException e16) {
            m2.n("MicroMsg.WebSearch.FTSWebViewLogic", e16, "", new Object[0]);
            return null;
        }
    }

    public final JSONObject h(sv3 sv3Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("latitude", sv3Var.f410223e);
            jSONObject.put("longitude", sv3Var.f410222d);
            jSONObject.put("precision", sv3Var.f410224f);
            jSONObject.put("macAddr", sv3Var.f410223e);
            jSONObject.put("cellId", sv3Var.f410223e);
            jSONObject.put("gpsSource", sv3Var.f410223e);
            jSONObject.put("address", sv3Var.f410223e);
            return jSONObject;
        } catch (JSONException e16) {
            m2.n("MicroMsg.WebSearch.FTSWebViewLogic", e16, "", new Object[0]);
            return new JSONObject();
        }
    }

    public final mh4.e i(Map map) {
        mh4.e eVar = new mh4.e();
        eVar.f305108a = o1.e(map, "userName");
        eVar.f305109b = o1.e(map, "nickName");
        eVar.f305110c = o1.e(map, "alias");
        eVar.f305112e = o1.e(map, "signature");
        eVar.f305111d = o1.d(map, "sex", 0);
        eVar.f305113f = o1.e(map, "country");
        eVar.f305115h = o1.e(map, "city");
        eVar.f305114g = o1.e(map, "province");
        eVar.f305116i = o1.d(map, "snsFlag", 0);
        String strE = o1.e(map, "query");
        if (x8.K0(strE)) {
            eVar.f305118k = 3;
        } else {
            int i16 = Character.isDigit(strE.charAt(0)) ? 15 : 3;
            eVar.f305118k = i16;
            if (i16 == 15) {
                if ("mobile".equals(o1.e(map, "matchType"))) {
                    eVar.f305117j = strE;
                } else {
                    eVar.f305118k = 1;
                }
            }
        }
        return eVar;
    }

    public final mh4.d j(Map map) {
        mh4.d dVar = new mh4.d();
        dVar.f305057a = o1.e(map, "userName");
        dVar.f305058b = o1.e(map, "nickName");
        dVar.f305059c = o1.e(map, "headHDImgUrl");
        dVar.f305061e = o1.d(map, "verifyFlag", 0);
        dVar.f305060d = o1.e(map, "signature");
        dVar.f305062f = o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        dVar.f305063g = o1.d(map, "sceneActionType", 1);
        i70 i70Var = new i70();
        dVar.f305064h = i70Var;
        i70Var.f401386d = o1.d(map, "brandFlag", 0);
        dVar.f305064h.f401389g = o1.e(map, "iconUrl");
        dVar.f305064h.f401388f = o1.e(map, "brandInfo");
        dVar.f305064h.f401387e = o1.e(map, "externalInfo");
        dVar.f305065i = o1.e(map, "searchId");
        dVar.f305066j = o1.e(map, "searchClickId");
        dVar.f305067k = o1.e(map, "query");
        dVar.f305068l = o1.d(map, "position", 0);
        dVar.f305069m = o1.c(map, "isCurrentDetailPage", false);
        dVar.f305070n = o1.e(map, "extraParams");
        dVar.f305071o = o1.d(map, "friendScene", 0);
        dVar.f305073q = o1.d(map, "bizType", 0);
        if (o1.d(map, "bizTabType", 0) == 2) {
            dVar.f305072p = 1;
        } else {
            dVar.f305072p = 0;
        }
        return dVar;
    }

    public void k(ph4.d dVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("requestId", UUID.randomUUID().toString());
        linkedHashMap.put("commReq", new JSONObject(ph5.c1.j(new oh5.l("cgiName", "MMDataReport"), new oh5.l("data", ph5.c1.j(new oh5.l("clientversion", Integer.valueOf(lf.f366626g)), new oh5.l(TPReportKeys.Common.COMMON_DEVICE_NAME, Integer.valueOf(lf.f366620a)), new oh5.l(oa.b.ITEM_LIST, arrayList.toString())))).toString()));
        a(linkedHashMap);
    }

    public boolean l(Map map) {
        m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "reportSearchRealTimeReport: %s", map.toString());
        de5 de5Var = new de5();
        de5Var.f397325t = o1.e(map, "logString");
        rg0.j1.d().a(1134, this);
        rg0.j1.d().g(new mh4.u1(de5Var));
        return false;
    }

    public final void m(mh4.d dVar, boolean z16) {
        int i16 = dVar.f305071o;
        if (i16 == 0) {
            if (dVar.f305063g == 2) {
                i16 = 89;
            } else if (z16) {
                i16 = 85;
            } else {
                int i17 = dVar.f305062f;
                i16 = (i17 == 3 || i17 == 16) ? dVar.f305069m ? 88 : 87 : 39;
            }
        }
        n2.a(dVar.f305057a);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", dVar.f305057a);
        intent.putExtra("Contact_Nick", dVar.f305058b);
        intent.putExtra("Contact_BrandIconURL", dVar.f305059c);
        intent.putExtra("Contact_Signature", dVar.f305060d);
        intent.putExtra("Contact_VUser_Info_Flag", dVar.f305061e);
        intent.putExtra("Contact_Scene", i16);
        i70 i70Var = dVar.f305064h;
        if (i70Var != null) {
            try {
                intent.putExtra("Contact_customInfo", i70Var.toByteArray());
            } catch (IOException unused) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString("Contact_Ext_Args_Search_Id", dVar.f305065i);
        bundle.putString("Contact_Ext_Args_Search_Click_Id", dVar.f305066j);
        bundle.putString("Contact_Ext_Args_Query_String", dVar.f305067k);
        intent.putExtra("KOpenArticleSceneFromScene", 7);
        bundle.putInt("Contact_Scene", i16);
        bundle.putInt("Contact_Ext_Args_Index", dVar.f305068l);
        bundle.putString("Contact_Ext_Extra_Params", dVar.f305070n);
        intent.putExtra("preChatTYPE", 10);
        intent.putExtra("Contact_Ext_Args", bundle);
        intent.putExtra("biz_profile_tab_type", dVar.f305072p);
        intent.putExtra("biz_type", dVar.f305073q);
        intent.putExtra("force_get_contact", true);
        oq4.l.j(a3.f181960a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public final void n(mh4.e eVar) {
        Intent intent = new Intent();
        intent.putExtra("Contact_User", eVar.f305108a);
        intent.putExtra("Contact_Nick", eVar.f305109b);
        intent.putExtra("Contact_Alias", eVar.f305110c);
        intent.putExtra("Contact_Sex", eVar.f305111d);
        intent.putExtra("Contact_Scene", eVar.f305118k);
        intent.putExtra("Contact_KHideExpose", true);
        intent.putExtra("Contact_RegionCode", e9.q(eVar.f305113f, eVar.f305114g, eVar.f305115h));
        intent.putExtra("Contact_Signature", eVar.f305112e);
        intent.putExtra("Contact_KSnsIFlag", eVar.f305116i);
        intent.putExtra("Contact_full_Mobile_MD5", eVar.f305117j);
        oq4.l.j(a3.f181960a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public final void o(String str, String str2, String str3, boolean z16) {
        TimeLineObject timeLineObjectDa = ((u4) ((cw3.o0) bv4.n0.c(cw3.o0.class))).da(str2);
        Intent intent = new Intent();
        intent.putExtra("INTENT_TALKER", str3);
        intent.putExtra("INTENT_SNSID", new BigInteger(timeLineObjectDa.Id).longValue());
        intent.putExtra("SNS_FROM_MUSIC_ITEM", z16);
        try {
            intent.putExtra("INTENT_SNS_TIMELINEOBJECT", timeLineObjectDa.toByteArray());
        } catch (IOException unused) {
        }
        oq4.l.j(a3.f181960a, "sns", ".ui.SnsCommentDetailUI", intent, null);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof mh4.t1) {
            rg0.j1.d().s(1048, this);
            mh4.t1 t1Var = (mh4.t1) n1Var;
            ((z0) ((d0) ((t0) bv4.n0.c(t0.class)).Ca()).f171501o).b(2, t1Var.f305298m, new q0(i16, i17, t1Var), this.f171596i);
            return;
        }
        if (n1Var instanceof mh4.u1) {
            rg0.j1.d().s(1134, this);
            return;
        }
        if (n1Var instanceof mh4.p1) {
            rg0.j1.d().s(1866, this);
            if (i16 == 0 && i17 == 0) {
                mh4.p1 p1Var = (mh4.p1) n1Var;
                if (p1Var.f305262h != -1) {
                    ((cj4.e) ((g3) bv4.n0.c(g3.class))).ya(p1Var.f305262h, ((lu6) p1Var.f305258d.f66621b.f66604a).f404418d, 0, 0, 0);
                }
                a2 a2Var = p1Var.f305263i;
                if (a2Var != null) {
                    ((HashMap) this.f171597m).put(Integer.valueOf(a2Var.f305008a), p1Var.f305263i);
                    return;
                }
                return;
            }
            return;
        }
        try {
            if (n1Var instanceof mh4.k1) {
                rg0.j1.d().s(2999, this);
                mh4.k1 k1Var = (mh4.k1) n1Var;
                String str2 = k1Var.f305190o.f406011d;
                boolean z16 = x8.f182599a;
                String str3 = str2 != null ? str2 : "";
                if (k1Var.f305189n == -1) {
                    return;
                }
                g3 g3Var = (g3) bv4.n0.c(g3.class);
                int i18 = k1Var.f305189n;
                ((cj4.e) g3Var).getClass();
                com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(i18);
                y0VarA.getClass();
                Bundle bundle = new Bundle();
                bundle.putString("fts_key_json_data", str3);
                bundle.putString("fts_key_err_msg", str);
                bundle.putInt("fts_key_ret_code", i17);
                com.tencent.mm.plugin.webview.stub.z0 z0Var = y0VarA.f175455x;
                if (z0Var != null) {
                    z0Var.callback(152, bundle);
                }
            } else {
                if (!(n1Var instanceof mh4.m1)) {
                    return;
                }
                mh4.m1 m1Var = (mh4.m1) n1Var;
                String str4 = ((ax6) m1Var.f305229e.f66621b.f66604a).f395165d;
                boolean z17 = x8.f182599a;
                if (str4 == null) {
                    str4 = "";
                }
                int i19 = m1Var.f305232h;
                if (i19 == -1) {
                    return;
                }
                g3 g3Var2 = (g3) bv4.n0.c(g3.class);
                String str5 = m1Var.f305231g;
                ((cj4.e) g3Var2).getClass();
                ik4.x xVarA = ik4.x.f270687h.a(i19);
                if (xVarA != null) {
                    ah0.v.V(new ik4.r(str4, xVarA, str5, i17, str));
                    return;
                }
                com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA2 = h8.a(i19);
                y0VarA2.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putString("fts_key_id", str5);
                bundle2.putString("fts_key_json_data", str4);
                bundle2.putString("fts_key_err_msg", str);
                bundle2.putInt("fts_key_ret_code", i17);
                com.tencent.mm.plugin.webview.stub.z0 z0Var2 = y0VarA2.f175455x;
                if (z0Var2 != null) {
                    z0Var2.callback(ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS, bundle2);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void p(String str, Bundle bundle, int i16, String str2, String str3, int i17, String str4, int i18, int i19, String str5) {
        q(str, bundle, i16, str2, str3, i17, str4, i18, i19, str5, -1, "");
    }

    public final void q(String str, Bundle bundle, int i16, String str2, String str3, int i17, String str4, int i18, int i19, String str5, int i26, String str6) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("convertActivityFromTranslucent", false);
        intent.putExtra("customize_status_bar_color", i16);
        intent.putExtra("status_bar_style", str2);
        intent.putExtra("from_scence", i18);
        intent.putExtra("subtype", i19);
        intent.putExtra("key_h5pay_cookie", str5);
        try {
            if (x8.K0(str6)) {
                str6 = e(str);
            }
            intent.putExtra("KPageScene", 1);
            String strG = g(str6);
            if (strG == null) {
                strG = "";
            }
            intent.putExtra("KPageInfo", strG);
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.FTSWebViewLogic", e16, "startSearchItemDetailPageUrl getSearchClickId exception", new Object[0]);
        }
        if (!x8.K0(str3)) {
            intent.putExtra("prePublishId", str3);
            intent.putExtra("KPublisherId", str3);
        } else if (bundle != null && !x8.K0(str)) {
            String str7 = bundle.getString("publishIdPrefix", "gs") + "_" + rj.k.g(str.getBytes());
            intent.putExtra("prePublishId", str7);
            intent.putExtra("KPublisherId", str7);
        }
        if (i17 > 0) {
            intent.putExtra("pay_channel", i17);
        }
        intent.putExtra("geta8key_scene", 65);
        intent.putExtra("preChatTYPE", 10);
        if (!x8.K0(str4)) {
            intent.putExtra("srcUsername", str4);
        }
        if (i26 == 3) {
            intent.putExtra("show_native_web_view", true);
        }
        intent.putExtra("key_enable_fts_quick", true);
        oq4.l.j(a3.f181960a, "webview", ".ui.tools.fts.MMSosWebViewUI", intent, null);
    }
}
