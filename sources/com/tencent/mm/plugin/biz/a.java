package com.tencent.mm.plugin.biz;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import bu0.m1;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.LinkedList;
import java.util.Map;
import r53.i3;
import rg0.j1;
import rn0.b0;
import rn0.c0;
import rn0.d0;
import rn0.f0;
import rn0.k0;
import rn0.p0;
import rn0.q0;
import wk5.i0;

@cv4.b
/* loaded from: classes7.dex */
public class a extends bv4.w implements ui1.l {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public int aa(Context context, m1 contentInfo) {
        int i16;
        int i17;
        String str;
        vj.o oVarB;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(contentInfo, "contentInfo");
        Map mapC = da.c(contentInfo.f17894b, "msg", null);
        if (mapC == null) {
            m2.j("MicroMsg.AppMsgBizClickHandler", "values map is null.", null);
        } else {
            int iO = x8.O((String) mapC.get(".msg.appmsg.mmreader.category.item.template_op_type"), -1);
            long j16 = contentInfo.f17895c;
            String str2 = contentInfo.f17898f;
            if (iO == -1 || iO == 0) {
                String str3 = (String) mapC.get(".msg.appmsg.mmreader.category.item.url");
                String str4 = (String) mapC.get(".msg.appmsg.template_id");
                String str5 = (String) mapC.get(".msg.fromusername");
                String strK2 = !x8.K0(str5) ? ((u1) ((i3) j1.s(i3.class))).fa().n(str5, true).k2() : null;
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i18 = (int) (jCurrentTimeMillis / 1000);
                m2.j("MicroMsg.AppMsgBizClickHandler", "WebViewClickListener onClick = %d", Integer.valueOf(i18));
                if (str3 == null || kotlin.jvm.internal.o.b(str3, "")) {
                    return 2;
                }
                String strB = f0.b(str3, 0, 10000, i18, null, "");
                Intent intent = new Intent();
                intent.putExtra("rawUrl", strB);
                intent.putExtra("shortUrl", strB);
                intent.putExtra("KTemplateId", str4);
                Bundle bundle = new Bundle();
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str2, true);
                kotlin.jvm.internal.o.f(d3VarN, "get(...)");
                if (d3VarN.o2()) {
                    intent.putExtra("geta8key_scene", 7);
                    i16 = 4;
                } else {
                    i16 = 0;
                }
                intent.putExtra("msg_id", contentInfo.f17896d);
                intent.putExtra("msg_talker", str2);
                intent.putExtra("KPublisherId", "msg_" + j16);
                intent.putExtra("pre_username", str2);
                intent.putExtra("prePublishId", "msg_" + j16);
                intent.putExtra("preChatName", str2);
                bundle.putInt("snsWebSource", i16);
                intent.putExtra("jsapiargs", bundle);
                intent.putExtra("geta8key_username", str2);
                if (x8.K0(str5)) {
                    i17 = 1;
                } else {
                    intent.putExtra("srcUsername", str5);
                    intent.putExtra("srcDisplayname", strK2);
                    i17 = 1;
                    intent.putExtra("mode", 1);
                }
                intent.putExtra("from_scence", i17);
                intent.putExtra("start_activity_time", jCurrentTimeMillis);
                intent.putExtra("key_enable_teen_mode_check", (boolean) i17);
                intent.putExtra("key_enable_fts_quick", (boolean) i17);
                intent.addFlags(536870912);
                ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
                if (p1.e(2)) {
                    str = "rawUrl";
                    if (((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).M(context, strB, 0, false, 0, 10000, intent)) {
                        m2.j("MicroMsg.AppMsgBizClickHandler", "jump to TmplWebview", null);
                    }
                    return i17;
                }
                str = "rawUrl";
                intent.putExtra(str, strB);
                oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                return i17;
            }
            if (iO == 1) {
                String str6 = (String) mapC.get(".msg.appmsg.mmreader.category.item.weapp_username");
                String str7 = (String) mapC.get(".msg.appmsg.mmreader.category.item.weapp_path");
                int iO2 = x8.O((String) mapC.get(".msg.appmsg.mmreader.category.item.weapp_version"), 0);
                int iO3 = x8.O((String) mapC.get(".msg.appmsg.mmreader.category.item.weapp_state"), 0);
                String str8 = (String) mapC.get(".msg.appmsg.template_id");
                if (str8 == null) {
                    str8 = "";
                }
                m2.j("MicroMsg.AppMsgBizClickHandler", "on app brand(%s) container click", str6);
                AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(j16);
                sb6.append(':');
                String str9 = contentInfo.f17897e;
                sb6.append(str9);
                sb6.append(':');
                sb6.append(str2);
                sb6.append(':');
                sb6.append(str8);
                appBrandStatObject.f82714g = sb6.toString();
                if (((a) ((ui1.l) n0.c(ui1.l.class))).fa(str9)) {
                    appBrandStatObject.f82713f = i0.w(str8, "SUBSCRIPTION", false) ? 1107 : 1014;
                    ((oc) ((b5) n0.c(b5.class))).Fa(context, str6, null, iO3, iO2, str7, appBrandStatObject);
                } else {
                    appBrandStatObject.f82713f = 1043;
                    String str10 = str9 != null ? str9 : "";
                    int length = str10.length() - 1;
                    int i19 = 0;
                    boolean z16 = false;
                    while (i19 <= length) {
                        boolean z17 = kotlin.jvm.internal.o.i(str10.charAt(!z16 ? i19 : length), 32) <= 0;
                        if (z16) {
                            if (!z17) {
                                break;
                            }
                            length--;
                        } else if (z17) {
                            i19++;
                        } else {
                            z16 = true;
                        }
                    }
                    String string = str10.subSequence(i19, length + 1).toString();
                    if (x8.K0(string)) {
                        oVarB = null;
                    } else {
                        oVarB = bu0.z.b(string);
                        if (oVarB == null) {
                            m2.s("MicroMsg.AppMsgBizClickHandler", "prepare to launch weapp, but bizInfo is null, username: %s", string);
                            g0.INSTANCE.idkeyStat(1908L, 10, 1L, false);
                            e65.d dVarS = ((e65.q) e65.u.d()).s(new rn0.x(context)).l(new rn0.z(string)).u(new b0(string)).s(c0.f347241a);
                            f65.j jVar = f65.d.f226142a;
                            e65.q qVar = (e65.q) dVarS;
                            qVar.q(jVar, d0.f347246a);
                            qVar.a(jVar, new rn0.v(string, context, str6, iO3, iO2, str7, appBrandStatObject));
                        }
                        g0.INSTANCE.idkeyStat(1908L, 0, 1L, false);
                    }
                    String str11 = oVarB != null ? oVarB.field_appId : null;
                    m2.j("MicroMsg.AppMsgBizClickHandler", "prepare to launch weapp, from(username:%s, appId:%s), weappUsername:%s", string, str11, str6);
                    ((oc) ((b5) n0.c(b5.class))).Ba(context, str6, null, iO3, iO2, str7, appBrandStatObject, str11);
                    g0.INSTANCE.idkeyStat(1908L, 1, 1L, false);
                    g0.INSTANCE.idkeyStat(1908L, 0, 1L, false);
                }
                return 1;
            }
        }
        return 2;
    }

    public String da(String str, String str2) {
        rj.j jVar = f0.f347272a;
        Map mapC = da.c(str, "msg", null);
        if (mapC == null) {
            m2.e("MicroMsg.AppMsgBizHelper", "getAppMsgDyeingTempTitle fail, values is null", null);
            return " ";
        }
        x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_show_type"), 0);
        String str3 = (String) mapC.get(".msg.appmsg.title");
        if (str3 == null) {
            str3 = "";
        }
        if (x8.K0(str3)) {
            str3 = (String) mapC.get(".msg.appmsg.mmreader.category.item.title");
        }
        return x8.K0(str3) ? " " : str3;
    }

    public boolean fa(String str) {
        rj.j jVar = f0.f347272a;
        return vt0.m.a(str);
    }

    public k0 ga(long j16, String str) {
        String str2;
        LinkedList linkedList;
        LinkedList linkedList2;
        String str3;
        String str4;
        long j17 = 0;
        int i16 = (j16 > 0L ? 1 : (j16 == 0L ? 0 : -1));
        Object obj = f0.f347272a;
        if (i16 > 0) {
            p0 p0Var = (p0) ((u2) obj).get(Long.valueOf(j16));
            if (p0Var != null) {
                return p0Var;
            }
        }
        Map mapW = rn0.q.w(str);
        if (mapW == null) {
            mapW = da.c(str, "msg", null);
        }
        if (mapW == null) {
            return new p0();
        }
        int i17 = 0;
        int iO = x8.O((String) mapW.get(".msg.appmsg.mmreader.category.$type"), 0);
        String str5 = (String) mapW.get(".msg.appmsg.mmreader.name");
        if (str5 == null) {
            str5 = "";
        }
        int iO2 = x8.O((String) mapW.get(".msg.appmsg.mmreader.forbid_forward"), 0);
        int iO3 = x8.O((String) mapW.get(".msg.appmsg.mmreader.category.$count"), 0);
        String str6 = (String) mapW.get(".msg.commenturl");
        p0 p0Var2 = new p0();
        p0Var2.f347344d = iO;
        p0Var2.f347345e = str5;
        p0Var2.f347348h = str6;
        p0Var2.f347350m = iO2;
        int i18 = 0;
        while (i18 < iO3) {
            q0 q0Var = new q0();
            StringBuilder sb6 = new StringBuilder(".msg.appmsg.mmreader.category.item");
            if (i18 == 0) {
                str2 = "";
            } else {
                str2 = "" + i18;
            }
            sb6.append(str2);
            String string = sb6.toString();
            q0Var.f347508d = (String) mapW.get(string + ".title");
            q0Var.f347509e = (String) mapW.get(string + ".url");
            q0Var.f347510f = (String) mapW.get(string + ".shorturl");
            q0Var.f347511g = (String) mapW.get(string + ".longurl");
            q0Var.f347512h = x8.U((String) mapW.get(string + ".pub_time"), j17);
            q0Var.f347514m = (String) mapW.get(string + ".tweetid");
            q0Var.f347515n = (String) mapW.get(string + ".digest");
            q0Var.f347516o = x8.O((String) mapW.get(string + ".itemshowtype"), i17);
            q0Var.f347519q = x8.O((String) mapW.get(string + ".play_length"), i17);
            q0Var.f347513i = (String) mapW.get(string + ".cover");
            String str7 = (String) mapW.get(string + ".cover_235_1");
            String str8 = (String) mapW.get(string + ".cover_16_9");
            q0Var.N = str8;
            if ((q0Var.f347516o != 5 && !x8.K0(str7)) || x8.K0(q0Var.f347513i)) {
                q0Var.f347513i = str7;
            }
            if (q0Var.f347516o == 8 && !x8.K0(str8)) {
                q0Var.f347513i = str8;
            }
            if (q0Var.f347516o == 5 && !x8.K0(str8)) {
                q0Var.f347513i = str8;
            }
            int i19 = 0;
            while (true) {
                linkedList = q0Var.H;
                if (i19 >= 100) {
                    break;
                }
                StringBuilder sb7 = new StringBuilder();
                sb7.append(string);
                sb7.append(".pic_urls.pic_url");
                if (i19 == 0) {
                    str4 = "";
                } else {
                    str4 = "" + i19;
                }
                sb7.append(str4);
                String str9 = (String) mapW.get(sb7.toString());
                if (x8.K0(str9)) {
                    break;
                }
                linkedList.add(str9);
                i19++;
            }
            if (linkedList.isEmpty() && !TextUtils.isEmpty(q0Var.f347513i)) {
                linkedList.add(q0Var.f347513i);
            }
            int i26 = 0;
            while (true) {
                linkedList2 = q0Var.f347527x0;
                if (i26 >= 100) {
                    break;
                }
                StringBuilder sb8 = new StringBuilder();
                sb8.append(string);
                sb8.append(".multi_picture_cover.cover_url");
                if (i26 == 0) {
                    str3 = "";
                } else {
                    str3 = "" + i26;
                }
                sb8.append(str3);
                String str10 = (String) mapW.get(sb8.toString());
                if (x8.K0(str10)) {
                    break;
                }
                linkedList2.add(str10);
                i26++;
            }
            if (linkedList2.isEmpty() && !TextUtils.isEmpty(q0Var.f347513i)) {
                linkedList2.add(q0Var.f347513i);
            }
            q0Var.f347529y0 = x8.O((String) mapW.get(string + ".multi_picture_cover.status"), 0);
            q0Var.D = (String) mapW.get(string + ".cover_1_1");
            q0Var.f347517p = x8.O((String) mapW.get(string + ".del_flag"), 0);
            q0Var.f347520r = (String) mapW.get(string + ".weapp_username");
            q0Var.f347521s = (String) mapW.get(string + ".weapp_path");
            q0Var.f347522t = x8.O((String) mapW.get(string + ".weapp_version"), 0);
            q0Var.f347523u = x8.O((String) mapW.get(string + ".weapp_state"), 0);
            q0Var.f347524v = (String) mapW.get(string + ".weapp_appid");
            q0Var.f347525w = (String) mapW.get(string + ".weapp_image_url");
            q0Var.f347526x = (String) mapW.get(string + ".weapp_icon");
            q0Var.f347528y = (String) mapW.get(string + ".weapp_nickname");
            q0Var.f347530z = (String) mapW.get(string + ".play_url");
            q0Var.A = (String) mapW.get(string + ".player");
            q0Var.B = x8.O((String) mapW.get(string + ".music_source"), 1);
            q0Var.C = x8.O((String) mapW.get(string + ".pic_num"), 1);
            q0Var.E = x8.O((String) mapW.get(string + ".video_width"), 0);
            q0Var.F = x8.O((String) mapW.get(string + ".video_height"), 0);
            q0Var.I = x8.O((String) mapW.get(string + ".is_pay_subscribe"), 0);
            q0Var.L = x8.U((String) mapW.get(string + ".comment_topic_id"), 0L);
            q0Var.G = (String) mapW.get(string + ".vid");
            q0Var.M = str;
            q0Var.X = (String) mapW.get(string + ".cover_235_1");
            q0Var.N = (String) mapW.get(string + ".cover_16_9");
            q0Var.P = (String) mapW.get(string + ".voice_id");
            q0Var.Q = (String) mapW.get(string + ".tid");
            q0Var.R = (String) mapW.get(string + ".nonce_id");
            q0Var.S = x8.O((String) mapW.get(string + ".voice_type"), 0);
            q0Var.T = (String) mapW.get(string + ".text_title");
            rn0.j1 j1Var = new rn0.j1();
            j1Var.f347341d = x8.O((String) mapW.get(string + ".product_activity.activity_type"), 0);
            j1Var.f347342e = (String) mapW.get(string + ".product_activity.activity_tag");
            j1Var.f347343f = (String) mapW.get(string + ".product_activity.activity_content");
            q0Var.V = j1Var;
            m2.j("MicroMsg.AppMsgBizHelper", "text_title:%s", q0Var.T);
            q0Var.U = x8.O((String) mapW.get(string + ".has_redpacket_cover"), 0);
            q0Var.W = x8.O((String) mapW.get(string + ".has_redpacket_cover_v2"), 0);
            q0Var.Y = x8.O((String) mapW.get(string + ".has_gift_activity"), 0);
            p0Var2.f347349i.add(q0Var);
            i18++;
            i16 = i16;
            i17 = 0;
            j17 = 0;
            iO3 = iO3;
        }
        int i27 = i16;
        int i28 = iO3;
        bu0.g0.c(mapW);
        String str11 = (String) mapW.get(".msg.fromusername");
        String str12 = str11 != null ? str11 : "";
        if (!x8.K0(str12)) {
            String strK2 = ((u1) ((i3) j1.s(i3.class))).fa().m(str12).k2();
            p0Var2.f347346f = str12;
            p0Var2.f347347g = strK2;
        }
        if (i27 > 0) {
            ((rj.l) obj).j(Long.valueOf(j16), p0Var2);
            f0.f347273b.put(Long.valueOf(j16), Integer.valueOf(i28));
        }
        return p0Var2;
    }

    public String ma(String str) {
        return f0.l(str);
    }
}
