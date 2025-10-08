package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.em3;
import wq4.fm3;
import wq4.gm3;
import wq4.im3;
import wq4.kv2;
import wq4.lv2;
import wq4.nv2;
import wq4.pb0;
import wq4.qv2;

/* loaded from: classes10.dex */
public abstract class t4 {
    public static e0 a(kv2 kv2Var) {
        if (kv2Var == null) {
            return null;
        }
        e0 e0Var = new e0();
        e0Var.f136575d = kv2Var.f403479d;
        Iterator it = kv2Var.f403480e.iterator();
        while (it.hasNext()) {
            pb0 pb0Var = (pb0) it.next();
            k kVar = new k();
            kVar.f136725d = pb0Var.f407255d;
            kVar.f136726e = pb0Var.f407256e;
            kVar.f136727f = pb0Var.f407257f;
            e0Var.f136576e.add(kVar);
        }
        return e0Var;
    }

    public static em3 b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        em3 em3Var = new em3();
        em3Var.f398297e = jSONObject.optInt("subType", -1);
        em3Var.f398296d = jSONObject.optString("corpName");
        em3Var.f398298f = jSONObject.optString("materialId");
        em3Var.f398300h = jSONObject.optString("expire_desc");
        em3Var.f398301i = jSONObject.optInt("is_expired");
        em3Var.f398308s = jSONObject.optInt("detail_link_type");
        em3Var.f398309t = jSONObject.optString("detail_link_appname");
        em3Var.f398310u = jSONObject.optString("detail_link_url");
        em3Var.f398311v = jSONObject.optString("detail_link_title");
        em3Var.f398312w = jSONObject.optString("exchange_title");
        em3Var.f398313x = jSONObject.optString("exchange_url");
        em3Var.f398314y = jSONObject.optInt("has_source");
        em3Var.f398315z = jSONObject.optLong("last_obtain_time");
        em3Var.A = jSONObject.optInt("disable");
        em3Var.B = jSONObject.optString("disable_text");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sourceObject");
        if (jSONObjectOptJSONObject != null) {
            fm3 fm3Var = new fm3();
            fm3Var.f399168e = jSONObjectOptJSONObject.optString("bubbleImage");
            fm3Var.f399171h = jSONObjectOptJSONObject.optString("bubbleImageMd5");
            fm3Var.f399167d = jSONObjectOptJSONObject.optString("corpLogo");
            fm3Var.f399174n = jSONObjectOptJSONObject.optString("corpLogoMd5");
            fm3Var.f399169f = jSONObjectOptJSONObject.optString("coverImage");
            fm3Var.f399172i = jSONObjectOptJSONObject.optString("coverImageMd5");
            fm3Var.f399170g = jSONObjectOptJSONObject.optString("detailImage");
            fm3Var.f399173m = jSONObjectOptJSONObject.optString("detailImageMd5");
            em3Var.f398299g = fm3Var;
        }
        return em3Var;
    }

    public static f5 c(JSONObject jSONObject) {
        f5 f5Var = new f5();
        f5Var.f136633n = jSONObject.optString("spidLogo");
        f5Var.f136634o = jSONObject.optString("spidWishing");
        f5Var.f136635p = jSONObject.optString("spidName");
        f5Var.f136633n = jSONObject.optString("spidLogo");
        f5Var.f136636q = jSONObject.optInt("hbStatus");
        f5Var.f136637r = jSONObject.optInt("receiveStatus");
        f5Var.f136638s = jSONObject.optString("statusMess");
        jSONObject.optString("hintMess");
        f5Var.f136639t = jSONObject.optString("watermark");
        f5Var.f136631i = jSONObject.optString("sendId");
        f5Var.f136640u = jSONObject.optInt("focusFlag");
        f5Var.f136641v = jSONObject.optString("focusWording");
        f5Var.f136642w = jSONObject.optString("focusAppidUserName");
        f5Var.f136643x = jSONObject.optInt("isFocus");
        f5Var.f136644y = jSONObject.optInt("hbType");
        f5Var.B = new d0();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("atomicFunc");
        if (jSONObjectOptJSONObject != null) {
            f5Var.B.f136554d = jSONObjectOptJSONObject.optInt("enable");
            f5Var.B.f136556f = jSONObjectOptJSONObject.optString("fissionContent");
            f5Var.B.f136555e = jSONObjectOptJSONObject.optString("fissionUrl");
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("agree_duty");
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject2.optString("agreed_flag", "-1");
            jSONObjectOptJSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
            jSONObjectOptJSONObject2.optString("service_protocol_wording", "");
            jSONObjectOptJSONObject2.optString("service_protocol_url", "");
            jSONObjectOptJSONObject2.optString("button_wording", "");
            f5Var.A = jSONObjectOptJSONObject2.optLong("delay_expired_time", 0L);
        }
        if (f5Var.A > 0) {
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_REALNAME_DISCLAIMER_QUERY_EXPIRED_TIME_LONG_SYNC, Long.valueOf(System.currentTimeMillis() + (f5Var.A * 1000)));
        }
        h(jSONObject.optJSONObject("operationTail"));
        return f5Var;
    }

    public static z0 d(JSONObject jSONObject) throws JSONException {
        z0 z0Var = new z0();
        if (jSONObject != null) {
            z0Var.f137021d = jSONObject.optInt("hbType");
            z0Var.f137022e = jSONObject.optInt("hbStatus");
            z0Var.f137023f = jSONObject.optString("statusMess");
            z0Var.f137024g = jSONObject.optString("gameMess");
            z0Var.f137025h = jSONObject.optString("wishing");
            z0Var.f137026i = jSONObject.optString("sendNick");
            z0Var.f137027m = jSONObject.optString("sendHeadImg");
            z0Var.f137028n = jSONObject.optString("sendId");
            z0Var.f137029o = jSONObject.optString("adMessage");
            z0Var.f137030p = jSONObject.optString("adUrl");
            z0Var.f137031q = jSONObject.optLong("amount");
            z0Var.f137032r = jSONObject.optLong("recNum");
            z0Var.f137033s = jSONObject.optLong("recAmount");
            z0Var.f137034t = jSONObject.optInt("totalNum");
            z0Var.f137035u = jSONObject.optLong("totalAmount");
            z0Var.f137036v = jSONObject.optString("receiveId");
            z0Var.f137037w = jSONObject.optInt("hasWriteAnswer");
            z0Var.f137038x = jSONObject.optInt("isSender");
            z0Var.f137039y = jSONObject.optInt("isContinue");
            z0Var.f137040z = jSONObject.optString("headTitle");
            z0Var.A = jSONObject.optInt("receiveStatus");
            z0Var.B = jSONObject.optInt("canShare");
            z0Var.D = jSONObject.optInt("jumpChange");
            z0Var.E = jSONObject.optString("changeWording");
            z0Var.N = jSONObject.optString("changeUrl");
            z0Var.f137020J = jSONObject.optInt("hbKind");
            z0Var.L = jSONObject.optString("externMess");
            z0Var.Q = jSONObject.optString("sendUserName");
            if (x8.K0(z0Var.f137026i)) {
                z0Var.Y = true;
            }
            if (x8.K0(z0Var.f137026i) && !x8.K0(z0Var.Q)) {
                p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                String str = z0Var.Q;
                ((o53.a) u0Var).getClass();
                z0Var.f137026i = nt0.x1.c(str);
            }
            z0Var.Z = jSONObject.optInt("not_show_avatar", 0);
            z0Var.X = jSONObject.optString("sendsuffix");
            z0Var.C = new d0();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("atomicFunc");
            if (jSONObjectOptJSONObject != null) {
                z0Var.C.f136554d = jSONObjectOptJSONObject.optInt("enable");
                z0Var.C.f136556f = jSONObjectOptJSONObject.optString("fissionContent");
                z0Var.C.f136555e = jSONObjectOptJSONObject.optString("fissionUrl");
            }
            z0Var.F = new LinkedList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("operationHeader");
            if (jSONArrayOptJSONArray != null) {
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    z0Var.F.add(h(jSONArrayOptJSONArray.getJSONObject(i16)));
                }
            }
            z0Var.H = jSONObject.optString("watermark");
            z0Var.I = jSONObject.optString("context");
            z0Var.P = jSONObject.optString("contextMd5");
            z0Var.K = jSONObject.optInt("resourceId");
            z0Var.G = h(jSONObject.optJSONObject("operationTail"));
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("record");
            LinkedList linkedList = new LinkedList();
            if (jSONArrayOptJSONArray2 != null) {
                for (int i17 = 0; i17 < jSONArrayOptJSONArray2.length(); i17++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i17);
                    u4 u4Var = new u4();
                    if (jSONObject2 != null) {
                        u4Var.f136925d = jSONObject2.optString("receiveName");
                        u4Var.f136926e = jSONObject2.optString("receiveHeadImg");
                        u4Var.f136927f = jSONObject2.optLong("receiveAmount");
                        u4Var.f136928g = jSONObject2.optString("receiveTime");
                        u4Var.f136929h = jSONObject2.optString("answer");
                        u4Var.f136930i = jSONObject2.optString("receiveId");
                        u4Var.f136931m = jSONObject2.optString("gameTips");
                        u4Var.f136932n = jSONObject2.optString("userName");
                        u4Var.f136934p = jSONObject2.optString("receivesuffix");
                        if (x8.K0(u4Var.f136925d) && !x8.K0(u4Var.f136932n)) {
                            rg0.j1.i();
                            if (x8.K0(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().f0(u4Var.f136932n).h1())) {
                                u4Var.f136935q = true;
                            } else {
                                p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
                                String str2 = u4Var.f136932n;
                                ((o53.a) u0Var2).getClass();
                                u4Var.f136925d = nt0.x1.c(str2);
                            }
                        }
                    }
                    linkedList.add(u4Var);
                }
            }
            z0Var.M = linkedList;
            z0Var.R = jSONObject.optInt("jumpChangeType");
            z0Var.S = jSONObject.optString("changeIconUrl");
            z0Var.T = jSONObject.optString("showSourceOpen");
        }
        return z0Var;
    }

    public static z0 e(nv2 nv2Var) {
        if (nv2Var == null) {
            return null;
        }
        z0 z0Var = new z0();
        z0Var.f137021d = nv2Var.f406053r;
        z0Var.f137022e = nv2Var.f406055t;
        z0Var.f137023f = nv2Var.f406057v;
        z0Var.f137025h = nv2Var.f406049n;
        z0Var.f137028n = nv2Var.f406047i;
        z0Var.f137031q = nv2Var.f406048m;
        z0Var.U = nv2Var.f406041J;
        z0Var.f137032r = nv2Var.f406044f;
        z0Var.f137033s = nv2Var.f406060y;
        z0Var.f137034t = nv2Var.f406045g;
        z0Var.f137035u = nv2Var.f406046h;
        z0Var.f137036v = nv2Var.f406051p;
        z0Var.f137038x = nv2Var.f406050o;
        z0Var.f137039y = nv2Var.f406054s;
        z0Var.f137040z = nv2Var.f406058w;
        z0Var.A = nv2Var.f406056u;
        z0Var.D = nv2Var.B;
        z0Var.E = nv2Var.C;
        z0Var.N = nv2Var.E;
        String str = nv2Var.D;
        z0Var.Q = str;
        if (!x8.K0(str)) {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str2 = z0Var.Q;
            ((o53.a) u0Var).getClass();
            z0Var.f137026i = nt0.x1.c(str2);
        }
        z0Var.R = nv2Var.F;
        z0Var.S = nv2Var.G;
        z0Var.F = new LinkedList();
        LinkedList linkedList = nv2Var.f406052q;
        if (!linkedList.isEmpty()) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                qv2 qv2Var = (qv2) it.next();
                b6 b6Var = new b6();
                b6Var.f136540g = qv2Var.f408521f;
                b6Var.f136543m = qv2Var.f408525m;
                b6Var.f136537d = qv2Var.f408522g;
                b6Var.f136542i = qv2Var.f408523h;
                b6Var.f136538e = qv2Var.f408519d;
                b6Var.f136541h = qv2Var.f408524i;
                int i16 = qv2Var.f408520e;
                if (i16 == 1) {
                    b6Var.f136539f = "Appid";
                } else if (i16 == 2) {
                    b6Var.f136539f = "Text";
                } else if (i16 == 3) {
                    b6Var.f136539f = "Pic";
                } else if (i16 == 4) {
                    b6Var.f136539f = "Native";
                }
                z0Var.F.add(b6Var);
            }
        }
        if (nv2Var.A != null) {
            b6 b6Var2 = new b6();
            z0Var.G = b6Var2;
            qv2 qv2Var2 = nv2Var.A;
            b6Var2.f136540g = qv2Var2.f408521f;
            b6Var2.f136543m = qv2Var2.f408525m;
            b6Var2.f136537d = qv2Var2.f408522g;
            b6Var2.f136542i = qv2Var2.f408523h;
            b6Var2.f136538e = qv2Var2.f408519d;
            b6Var2.f136541h = qv2Var2.f408524i;
            int i17 = qv2Var2.f408520e;
            if (i17 == 1) {
                b6Var2.f136539f = "Appid";
            } else if (i17 == 2) {
                b6Var2.f136539f = "Text";
            } else if (i17 == 3) {
                b6Var2.f136539f = "Pic";
            } else if (i17 == 4) {
                b6Var2.f136539f = "Native";
            }
        }
        z0Var.W = a(nv2Var.L);
        z0Var.M = new LinkedList();
        LinkedList linkedList2 = nv2Var.f406061z;
        if (!linkedList2.isEmpty()) {
            Iterator it5 = linkedList2.iterator();
            while (it5.hasNext()) {
                lv2 lv2Var = (lv2) it5.next();
                u4 u4Var = new u4();
                u4Var.f136931m = lv2Var.f404426h;
                u4Var.f136930i = lv2Var.f404424f;
                u4Var.f136927f = lv2Var.f404422d;
                u4Var.f136928g = lv2Var.f404423e;
                u4Var.f136932n = lv2Var.f404427i;
                u4Var.f136933o = lv2Var.f404428m;
                if (x8.K0(u4Var.f136925d) && !x8.K0(u4Var.f136932n)) {
                    p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
                    String str3 = u4Var.f136932n;
                    ((o53.a) u0Var2).getClass();
                    u4Var.f136925d = nt0.x1.c(str3);
                }
                z0Var.M.add(u4Var);
            }
        }
        return z0Var;
    }

    public static a4 f(JSONObject jSONObject) throws JSONException {
        a4 a4Var = new a4();
        if (jSONObject != null) {
            a4Var.f136502d = jSONObject.optInt("recTotalNum");
            a4Var.f136503e = jSONObject.optLong("recTotalAmount");
            a4Var.f136504f = jSONObject.optInt("sendTotalNum");
            a4Var.f136505g = jSONObject.optLong("sendTotalAmount");
            a4Var.f136507i = jSONObject.optInt("isContinue");
            a4Var.f136506h = jSONObject.optInt("gameCount");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("record");
            LinkedList linkedList = new LinkedList();
            if (jSONArrayOptJSONArray != null) {
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i16);
                    b4 b4Var = new b4();
                    b4Var.f136516d = jSONObject2.optString("sendName");
                    b4Var.f136517e = jSONObject2.optString("sendHeadImg");
                    b4Var.f136518f = jSONObject2.optLong("receiveAmount");
                    b4Var.f136519g = jSONObject2.optString("receiveTime");
                    b4Var.f136520h = jSONObject2.optInt("hbType");
                    b4Var.f136521i = jSONObject2.optString("sendTitle");
                    b4Var.f136522m = jSONObject2.optString("sendTime");
                    b4Var.f136523n = jSONObject2.optLong("totalAmount");
                    b4Var.f136524o = jSONObject2.optLong("totalNum");
                    b4Var.f136525p = jSONObject2.optLong("recNum");
                    b4Var.f136526q = jSONObject2.optInt("status");
                    b4Var.f136527r = jSONObject2.optInt("thxCount");
                    b4Var.f136528s = jSONObject2.optString("receiveId");
                    b4Var.f136529t = jSONObject2.optString("sendId");
                    b4Var.f136530u = jSONObject2.optInt("hbKind");
                    b4Var.f136531v = jSONObject2.optString("sendsuffix");
                    b4Var.f136532w = jSONObject2.optString("sendDesc");
                    linkedList.add(b4Var);
                }
            }
            a4Var.f136508m = linkedList;
        }
        return a4Var;
    }

    public static f4 g(JSONObject jSONObject) {
        f4 f4Var = new f4();
        if (jSONObject != null) {
            f4Var.f136618d = jSONObject.optString("cdnFileId");
            f4Var.f136619e = jSONObject.optString("cdnAesKey");
            f4Var.f136621g = jSONObject.optString("pagName");
            f4Var.f136627p = jSONObject.optString("maskPagName");
            f4Var.f136620f = jSONObject.optString("wishKeyWord");
            f4Var.f136622h = jSONObject.optString("videoUrl");
            f4Var.f136623i = jSONObject.optString("videoThumbUrl");
            f4Var.f136624m = jSONObject.optInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH);
            f4Var.f136625n = jSONObject.optInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT);
            f4Var.f136626o = jSONObject.optString("verifyInfo");
            f4Var.f136628q = jSONObject.optString("videoUrlWithVoice");
            f4Var.f136629r = jSONObject.optString("videoThumbUrlWithVoice");
        }
        return f4Var;
    }

    public static b6 h(JSONObject jSONObject) {
        b6 b6Var = new b6();
        if (jSONObject != null) {
            b6Var.f136537d = jSONObject.optInt("enable", 0);
            b6Var.f136540g = jSONObject.optString("content");
            b6Var.f136542i = jSONObject.optString("iconUrl");
            b6Var.f136539f = jSONObject.optString("type");
            b6Var.f136538e = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            b6Var.f136541h = jSONObject.optInt("ossKey");
            b6Var.f136543m = jSONObject.optInt("focus");
        }
        return b6Var;
    }

    public static ArrayList i(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyParseHelper", "parseOptionItemList res\uff1a%s", jSONArray.toString());
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                if (jSONObject != null) {
                    arrayList.add(j(jSONObject));
                }
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyParseHelper", "parseOptionItemList error\uff1a%s", e16.getMessage());
            }
        }
        return arrayList;
    }

    public static im3 j(JSONObject jSONObject) {
        im3 im3Var = new im3();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        im3Var.f401718d = jSONObject.optString("wording");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("jump_info");
        gm3 gm3Var = new gm3();
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        gm3Var.f400047d = jSONObjectOptJSONObject.optInt("type");
        gm3Var.f400048e = jSONObjectOptJSONObject.optString("url");
        gm3Var.f400049f = jSONObjectOptJSONObject.optString(gl.d4.COL_USERNAME);
        gm3Var.f400050g = jSONObjectOptJSONObject.optString("pagepath");
        im3Var.f401719e = gm3Var;
        return im3Var;
    }
}
