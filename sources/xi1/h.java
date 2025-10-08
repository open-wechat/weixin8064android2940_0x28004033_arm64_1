package xi1;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidClickStruct;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import m00.h0;
import rn0.o0;
import s00.u0;
import wk5.i0;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class h {

    /* renamed from: a */
    public static final h f423997a = new h();

    /* renamed from: b */
    public static final rj.j f423998b = new rj.l(50);

    /* renamed from: c */
    public static final rj.j f423999c = new rj.l(50);

    /* renamed from: d */
    public static final int f424000d = 1;

    /* renamed from: e */
    public static final int f424001e = 2;

    /* renamed from: f */
    public static final int f424002f = 3;

    public final boolean a(jp1 jp1Var) {
        if (jp1Var == null) {
            return false;
        }
        return jp1Var.getInteger(31) == 1 || jp1Var.getInteger(31) == 4 || jp1Var.getInteger(31) == 2 || jp1Var.getInteger(31) == 6 || jp1Var.getInteger(31) == 5;
    }

    public final boolean b(String msgContent, int i16) {
        kotlin.jvm.internal.o.g(msgContent, "msgContent");
        o0 o0VarE = e(msgContent, i16);
        boolean z16 = !x8.K0(o0VarE.f347379f);
        boolean z17 = !x8.K0(o0VarE.f347380g);
        boolean z18 = !x8.K0(o0VarE.f347389s);
        m2.j("BizChatUtil", "nonceIdOk = " + z16 + ", exportIdOk = " + z17 + ", coverOk = " + z18, null);
        return z16 && z17 && z18;
    }

    public final void c(String str, String str2, di5.l lVar) {
        if (x8.K0(str2) || x8.K0(str)) {
            m2.j("BizChatUtil", "exportId = " + str2 + ", nonceId = " + str, null);
            if (lVar != null) {
                lVar.invoke(null);
                return;
            }
            return;
        }
        if (((u2) f423999c).k(str2)) {
            m2.j("BizChatUtil", "get finderObject in cache", null);
            if (lVar != null) {
                lVar.invoke(d(str2, str));
                return;
            }
            return;
        }
        h0 h0Var = (h0) n0.c(h0.class);
        kotlin.jvm.internal.o.d(str2);
        kotlin.jvm.internal.o.d(h0Var);
        h0.M9(h0Var, 0L, str, 26, 2, "", false, null, null, 0L, null, false, false, str2, null, 0, null, 53216, null).j().K(new d(str2, lVar));
    }

    public final FinderObject d(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            m2.j("BizChatUtil", "exportId = " + str + ", nonceId = " + str2, null);
            return null;
        }
        r4 r4VarH = r4.H("test_biz_finder_live");
        boolean zI = r4VarH.i("clear", false);
        Object obj = f423999c;
        if (zI) {
            ((rj.l) f423998b).clear();
            ((rj.l) obj).clear();
            r4VarH.C("clear", false);
            m2.j("BizChatUtil", "clear bizFinderObjectCache", null);
        }
        FinderObject finderObject = (FinderObject) ((u2) obj).get(str);
        if (finderObject == null) {
            m2.j("BizChatUtil", "finder object get from cgi", null);
            c(str2, str, null);
        }
        return finderObject;
    }

    public final o0 e(String msgContent, int i16) {
        String str;
        kotlin.jvm.internal.o.g(msgContent, "msgContent");
        byte[] bytes = msgContent.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        Object obj = f423998b;
        if (((u2) obj).k(strG)) {
            m2.j("BizChatUtil", "get liveXmlObject from cache", null);
            Object obj2 = ((u2) obj).get(strG);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            return (o0) obj2;
        }
        String tagPrefix = ".msg.appmsg.mmreader.category.item" + (i16 == 0 ? "" : String.valueOf(i16)) + ".finder_live";
        m2.j("BizChatUtil", "get liveXmlObject from parse, prefix = " + tagPrefix, null);
        kotlin.jvm.internal.o.g(tagPrefix, "tagPrefix");
        Map mapW = rn0.q.w(msgContent);
        o0 o0Var = new o0();
        try {
            kotlin.jvm.internal.o.d(mapW);
            if (!mapW.isEmpty()) {
                String str2 = (String) mapW.get(tagPrefix.concat(".category"));
                boolean z16 = x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                o0Var.f347377d = str2;
                String str3 = (String) mapW.get(tagPrefix.concat(".finder_username"));
                if (str3 == null) {
                    str3 = "";
                }
                o0Var.f347378e = str3;
                String str4 = (String) mapW.get(tagPrefix.concat(".finder_nonce_id"));
                if (str4 == null) {
                    str4 = "";
                }
                o0Var.f347379f = str4;
                String str5 = (String) mapW.get(tagPrefix.concat(".export_id"));
                if (str5 == null) {
                    str5 = "";
                }
                o0Var.f347380g = str5;
                String str6 = (String) mapW.get(tagPrefix.concat(".nickname"));
                if (str6 == null) {
                    str6 = "";
                }
                o0Var.f347381h = str6;
                String str7 = (String) mapW.get(tagPrefix.concat(".head_url"));
                if (str7 == null) {
                    str7 = "";
                }
                o0Var.f347382i = str7;
                String str8 = (String) mapW.get(tagPrefix.concat(".desc"));
                if (str8 == null) {
                    str8 = "";
                }
                o0Var.f347383m = str8;
                o0Var.f347384n = x8.D1((String) mapW.get(tagPrefix.concat(".live_status")), 0);
                String str9 = (String) mapW.get(tagPrefix.concat(".live_source_type_str"));
                if (str9 == null) {
                    str9 = "";
                }
                o0Var.f347385o = str9;
                o0Var.f347386p = x8.D1((String) mapW.get(tagPrefix.concat(".ext_flag")), 0);
                String str10 = (String) mapW.get(tagPrefix.concat(".auth_icon_url"));
                if (str10 == null) {
                    str10 = "";
                }
                o0Var.f347387q = str10;
                String str11 = (String) mapW.get(tagPrefix.concat(".auth_icon_type_str"));
                if (str11 == null) {
                    str11 = "";
                }
                o0Var.f347388r = str11;
                String str12 = (String) mapW.get(tagPrefix.concat(".media.cover_url"));
                o0Var.f347389s = str12 == null ? "" : str12;
                o0Var.f347390t = x8.D1((String) mapW.get(tagPrefix.concat(".media.height")), 0);
                o0Var.f347391u = x8.D1((String) mapW.get(tagPrefix.concat(".media.width")), 0);
            }
            str = "BizChatUtil";
        } catch (Exception e16) {
            str = "BizChatUtil";
            m2.e(str, "parse error! %s", e16.getMessage());
        }
        m2.j(str, "parse ok, desc = " + o0Var.f347383m, null);
        ((u2) obj).put(strG, o0Var);
        return o0Var;
    }

    public final void f(String str, String str2, u0 statusCallback) {
        kotlin.jvm.internal.o.g(statusCallback, "statusCallback");
        if (!x8.K0(str2) && !x8.K0(str)) {
            c(str, str2, new e(statusCallback, str2));
            return;
        }
        m2.j("BizChatUtil", "exportId = " + str2 + ", nonceId = " + str, null);
    }

    public final void g(int i16, String str, FinderObject finderObject, String str2, String str3) {
        String str4;
        jp1 liveInfo;
        lf0.g gVar = new lf0.g();
        try {
            gVar.h("exportId", str);
            gVar.h("liveid", (finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null) ? null : Long.valueOf(liveInfo.getLong(0)));
            gVar.h("feedid", x8.q0(finderObject != null ? finderObject.getId() : 0L));
            gVar.h("finder_username", str2);
            gVar.h("wx_username", str3);
        } catch (lf0.f e16) {
            m2.e("BizChatUtil", e16.getMessage(), null);
        }
        switch (i16) {
            case 11:
                str4 = "service_card_one_big";
                break;
            case 12:
                str4 = "service_card_first";
                break;
            case 13:
                str4 = "service_card_second";
                break;
            case 14:
                str4 = "service_card_his_message";
                break;
            default:
                str4 = "";
                break;
        }
        FinderBroadcastEidClickStruct finderBroadcastEidClickStruct = new FinderBroadcastEidClickStruct();
        boolean z16 = x8.f182599a;
        finderBroadcastEidClickStruct.f53678d = System.currentTimeMillis();
        finderBroadcastEidClickStruct.s(str4);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderBroadcastEidClickStruct.t(i0.r(string, ",", ";", false));
        finderBroadcastEidClickStruct.k();
    }

    public final void h(ImageView rightCoverIv, ImageView blurCoverIv, String str) {
        kotlin.jvm.internal.o.g(rightCoverIv, "rightCoverIv");
        kotlin.jvm.internal.o.g(blurCoverIv, "blurCoverIv");
        if (x8.K0(str)) {
            m2.j("BizChatUtil", "coverUrl == null", null);
            return;
        }
        Context context = rightCoverIv.getContext();
        yi1.e.h(yi1.e.f437041a, rightCoverIv, is4.a.b(a3.f181960a, 4), false, false, 12, null);
        int iB = is4.a.b(context, 220);
        int iB2 = is4.a.B(context) - is4.a.b(context, 16);
        m2.j("BizChatUtil", "setCover, coverUrl = " + str + ", cardHeight = " + iB + ", cardWidth = " + iB2, null);
        wu0.f fVar = new wu0.f();
        fVar.f417280a = true;
        fVar.f417282c = true;
        fVar.f417294o = R.color.i1;
        fVar.f417285f = au.a.b(str);
        fVar.f417289j = iB2;
        fVar.f417290k = iB;
        vu0.a.b().i(str, rightCoverIv, fVar.a(), new g(blurCoverIv, str, iB2, iB));
    }

    public final void i(boolean z16, String str, FinderLiveOnliveWidget finderLiveOnliveWidget, FinderLiveOnliveWidget finderLiveOnliveWidget2) {
        if (z16) {
            finderLiveOnliveWidget.setVisibility(0);
            finderLiveOnliveWidget2.setVisibility(8);
            finderLiveOnliveWidget.setText(str);
        } else {
            finderLiveOnliveWidget.setVisibility(8);
            finderLiveOnliveWidget2.setVisibility(0);
            finderLiveOnliveWidget2.setText(str);
        }
    }

    public final void j(jp1 jp1Var, FinderLiveOnliveWidget liveOnIcon, FinderLiveOnliveWidget liveEndIcon) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(liveOnIcon, "liveOnIcon");
        kotlin.jvm.internal.o.g(liveEndIcon, "liveEndIcon");
        Integer numValueOf = jp1Var != null ? Integer.valueOf(jp1Var.getInteger(2)) : null;
        StringBuilder sb6 = new StringBuilder("setLiveStatusIcon: live status = ");
        sb6.append(numValueOf);
        sb6.append(", replay = ");
        sb6.append(jp1Var != null ? Integer.valueOf(jp1Var.getInteger(31)) : null);
        m2.j("BizChatUtil", sb6.toString(), null);
        kotlin.jvm.internal.o.f(a3.f181964e.getString(R.string.ajo), "getString(...)");
        kotlin.jvm.internal.o.f(a3.f181964e.getString(R.string.ajn), "getString(...)");
        String string = a3.f181964e.getString(R.string.ajm);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = a3.f181964e.getString(R.string.ajk);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String string3 = a3.f181964e.getString(R.string.aji);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        if (jp1Var == null) {
            i(false, string2, liveOnIcon, liveEndIcon);
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
            i(true, string, liveOnIcon, liveEndIcon);
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != 2) {
            i(false, string2, liveOnIcon, liveEndIcon);
            return;
        }
        if (a(jp1Var)) {
            i(false, string3, liveOnIcon, liveEndIcon);
            return;
        }
        if (jp1Var.getInteger(31) == 3) {
            i(false, string2, liveOnIcon, liveEndIcon);
        } else {
            i(false, string2, liveOnIcon, liveEndIcon);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(wq4.jp1 r13, com.tencent.mm.ui.widget.MMNeat7extView r14, java.lang.String r15) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xi1.h.k(wq4.jp1, com.tencent.mm.ui.widget.MMNeat7extView, java.lang.String):void");
    }

    public final void l(ImageView coverIv, String str) {
        kotlin.jvm.internal.o.g(coverIv, "coverIv");
        if (x8.K0(str)) {
            m2.j("BizChatUtil", "coverUrl == null", null);
            return;
        }
        coverIv.getContext();
        wu0.f fVar = new wu0.f();
        fVar.f417280a = true;
        fVar.f417282c = true;
        fVar.f417294o = R.color.i1;
        fVar.f417285f = au.a.b(str);
        vu0.a.b().h(str, coverIv, fVar.a());
    }
}
