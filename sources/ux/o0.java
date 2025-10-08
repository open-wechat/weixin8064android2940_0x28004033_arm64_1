package ux;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import android.widget.TextView;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import gf5.d6;
import gf5.e6;
import gf5.j6;
import gf5.r5;
import gf5.s5;
import gf5.u5;
import gf5.x5;
import gf5.y40;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.g9;
import org.json.JSONObject;
import r53.i3;

@cv4.b
/* loaded from: classes7.dex */
public final class o0 extends bv4.w implements ox.r1 {

    /* renamed from: d */
    public final List f376626d = Collections.synchronizedList(new LinkedList());

    /* renamed from: e */
    public final List f376627e = Collections.synchronizedList(new LinkedList());

    /* renamed from: f */
    public final List f376628f = Collections.synchronizedList(new LinkedList());

    /* renamed from: g */
    public final com.tencent.mm.sdk.platformtools.u2 f376629g = new com.tencent.mm.sdk.platformtools.u2(4);

    /* renamed from: h */
    public final q3 f376630h = new q3(Looper.getMainLooper());

    /* renamed from: i */
    public final Runnable f376631i = new u(this);

    /* renamed from: m */
    public final oh5.g f376632m = oh5.h.a(l0.f376610d);

    /* renamed from: n */
    public final d0 f376633n = new d0(this);

    public static final Context aa(o0 o0Var, Context context) {
        o0Var.getClass();
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            Context context2 = a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            return context2;
        }
        if (context == null) {
            context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
        }
        return context;
    }

    public static final void da(o0 o0Var, String str) {
        String string;
        o0Var.getClass();
        new d6();
        try {
            string = new JSONObject(ph5.c1.j(new oh5.l("errCode", j6.EcsOpenRespRet_Fail), new oh5.l("errMsg", "cgi request failed"))).toString();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "json to string fail:" + e16, null);
            string = "{}";
        }
        kotlin.jvm.internal.o.d(string);
        ox.q1 q1Var = (ox.q1) bv4.n0.c(ox.q1.class);
        e6 e6Var = e6.EcsOpenEventType_receiveGiftPageExit;
        d6 d6Var = new d6();
        d6Var.f239211f = string;
        d6Var.f239213h[3] = true;
        ((d) q1Var).da(str, e6Var, d6Var);
    }

    public String Ba(String content) {
        String string;
        cn4.a aVar;
        String strG;
        kotlin.jvm.internal.o.g(content, "content");
        qn4.c cVar = new qn4.c();
        cVar.fromXml(content);
        bn4.b bVarM = cVar.m();
        String string2 = bVarM != null ? bVarM.getString(bVarM.f437858d + 2) : null;
        String str = "";
        if (string2 == null || string2.length() == 0) {
            StringBuilder sb6 = new StringBuilder("generate gift msg summary with illegal msg: ");
            sb6.append(bVarM != null ? bVarM.getString(bVarM.f437858d + 2) : null);
            sb6.append('}');
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", sb6.toString(), null);
            return "";
        }
        Object[] objArr = new Object[2];
        if (bVarM == null || (string = bVarM.getString(bVarM.f437858d + 2)) == null) {
            string = "";
        }
        objArr[0] = string;
        if (bVarM != null && (aVar = (cn4.a) bVarM.getCustom(bVarM.f17155e + 64)) != null && (strG = aVar.G()) != null) {
            str = strG;
        }
        objArr[1] = str;
        String str2 = String.format("[%s] %s", Arrays.copyOf(objArr, 2));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        return str2;
    }

    public String Ca(String templateTitle, int i16, String talker, String recUserName, TextView textView) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(templateTitle, "templateTitle");
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(recUserName, "recUserName");
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strD = nt0.x1.d(recUserName, talker);
        if (!wk5.n0.y(templateTitle, "$nickname$", false)) {
            return templateTitle;
        }
        kotlin.jvm.internal.o.d(strD);
        String strR = wk5.i0.r(templateTitle, "$nickname$", strD, false);
        if (textView == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "getEcsExclusiveGiftTitle, titleTv is null", null);
            return strR;
        }
        int width = textView.getWidth();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "getEcsExclusiveGiftTitle viewWidth: %s", Integer.valueOf(width));
        if (width <= 0) {
            width = is4.a.f(a3.f181960a, R.dimen.c4);
        }
        String strSubstring = strR.substring(strR.length() - i16);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strSubstring2 = strR.substring(0, strR.length() - i16);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        float fMeasureText = textView.getPaint().measureText(strSubstring);
        float fMeasureText2 = textView.getPaint().measureText(strSubstring2);
        float fMeasureText3 = textView.getPaint().measureText("...");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "getEcsExclusiveGiftTitle, head:" + strSubstring2 + ", fixedTail:" + strSubstring + ", headSize:" + fMeasureText2 + ", viewWidth:" + width + ", tailSize:" + fMeasureText, null);
        float f16 = ((float) width) - fMeasureText;
        if (fMeasureText2 <= f16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "getEcsExclusiveGiftTitle, return head + fixedTail", null);
            return strSubstring2.concat(strSubstring);
        }
        if (f16 <= fMeasureText3) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "getEcsExclusiveGiftTitle, availableWidth <= ellipsisSize", null);
            return "...".concat(strSubstring);
        }
        int length = strSubstring2.length();
        int i17 = 0;
        int i18 = 0;
        while (i17 <= length) {
            int i19 = (i17 + length) / 2;
            String strSubstring3 = strSubstring2.substring(0, i19);
            kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
            if (textView.getPaint().measureText(strSubstring3) + fMeasureText3 <= f16) {
                i17 = i19 + 1;
                i18 = i19;
            } else {
                length = i19 - 1;
            }
        }
        String strSubstring4 = strSubstring2.substring(0, i18);
        kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "getEcsExclusiveGiftTitle, displayHead:" + strSubstring4 + ", fixedTail:" + strSubstring, null);
        return strSubstring4 + "..." + strSubstring;
    }

    public int Fa(p3 p3Var) {
        if (!ya()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "getEcsGiftRedLabelType, toggle close, not show red digest", null);
            int i16 = uy.b.f376843a;
            return 0;
        }
        if (p3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "getEcsGiftRedLabelType, conv is null", null);
            int i17 = uy.b.f376843a;
            return 0;
        }
        String strL1 = p3Var.l1();
        if (strL1 == null || strL1.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "getEcsGiftRedLabelType, talker is null", null);
            int i18 = uy.b.f376843a;
            return 0;
        }
        zy.g gVarAa = ((zy.d) ((ox.p1) bv4.n0.c(ox.p1.class))).aa();
        kotlin.jvm.internal.o.d(strL1);
        zy.f fVarX0 = gVarAa.x0(strL1);
        if (fVarX0 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "getEcsGiftRedLabelType, record is null", null);
            int i19 = uy.b.f376843a;
            return 0;
        }
        int i26 = fVarX0.field_ecsUnhandledGiftCount;
        int i27 = fVarX0.field_ecsGiftRedLabelType;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "getEcsGiftRedLabelType, unhandled cnt:" + i26 + ", red label type:" + i27, null);
        int i28 = uy.b.f376843a;
        if (i27 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "getEcsGiftRedLabelType, return lottery draw", null);
            return i27;
        }
        if (i26 <= 0) {
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "getEcsGiftRedLabelType, unhandled cnt:" + i26, null);
        return 1;
    }

    public String Ia(i8 msg, String msgXml) {
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(msgXml, "msgXml");
        if (d3.A4(msg.V0()) && msg.J0() == 0) {
            qn4.c cVar = new qn4.c();
            String strJ = msg.j();
            if (strJ == null) {
                strJ = "";
            }
            cVar.fromXml(strJ);
            String fromUsername = cVar.getFromUsername();
            bn4.b bVarM = cVar.m();
            cn4.a aVar = bVarM != null ? (cn4.a) bVarM.getCustom(bVarM.f17155e + 64) : null;
            if (aVar == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "handleGroupChatMsgIfNeeded, ecsGiftAppMsgInfo is null", null);
                return msgXml;
            }
            if (!(fromUsername == null || fromUsername.length() == 0)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "handleGroupChatSenderMsg, giftMsgId:" + aVar.w() + ", msgId:" + msg.getMsgId() + ", talker:" + msg.V0() + ", isChatroom msg, fromUserName:" + fromUsername, null);
                String strA = g9.A(msgXml, fromUsername);
                return strA == null ? msgXml : strA;
            }
            String strS = g9.s(msg.j());
            if (strS == null) {
                strS = g9.s(msgXml);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "handleGroupChatSenderMsg, giftMsgId:" + aVar.w() + ", msgId:" + msg.getMsgId() + ", talker:" + msg.V0() + ", isChatroom msg, sender:" + strS, null);
            if (strS != null) {
                if (strS.length() > 0) {
                    String strA2 = g9.A(msgXml, strS);
                    return strA2 == null ? msgXml : strA2;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "handleGroupChatSenderMsg, return origin msg xml", null);
        return msgXml;
    }

    public final void Ka(String str, String str2, boolean z16, Long l16) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        boolean z17;
        int i16;
        if (x8.K0(str) || x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "insertLocalGiftMsg, xml:" + str + ", touser:" + str2, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "insertLocalGiftMsg, xml:" + str + ", touser:" + str2, null);
        qn4.c cVar = new qn4.c();
        kotlin.jvm.internal.o.d(str);
        cVar.fromXml(str);
        bn4.b bVarM = cVar.m();
        cn4.a aVar = bVarM != null ? (cn4.a) bVarM.getCustom(bVarM.f17155e + 64) : null;
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "insertLocalGiftMsg, ecsGiftAppMsgInfo is null", null);
            return;
        }
        String strW = aVar.w();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "isGiftMsgIdHandled, giftMsgId: " + strW, null);
        List giftMsgIdList = this.f376626d;
        kotlin.jvm.internal.o.f(giftMsgIdList, "giftMsgIdList");
        synchronized (giftMsgIdList) {
            if (this.f376626d.contains(strW)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "isGiftMsgIdHandled, giftMsgId: " + strW + " contains", null);
                z17 = true;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "isGiftMsgIdHandled, giftMsgId: " + strW + " not contain", null);
                this.f376626d.add(strW);
                if (this.f376626d.size() >= 100) {
                    this.f376626d.remove(0);
                }
                z17 = false;
            }
        }
        if (z17 || wx.d.f417803a.a().O0(strW)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "insertLocalGiftMsg, giftMsgId:" + strW + " is handled or in db", null);
            wx.e eVarX0 = wx.d.f417803a.a().x0(strW);
            String str3 = eVarX0.field_talkerUserName;
            long j16 = eVarX0.field_msgLocalId;
            i8 i8VarK = sn0.g0.U0.k(str3, j16);
            if (i8VarK != null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "insertLocalGiftMsg check update svr id " + i8VarK.P0() + " to " + l16, null);
                if (l16 != null) {
                    i8VarK.v1(l16.longValue());
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(j16, i8VarK, true);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "insertLocalGiftMsg get msg null", null);
            }
        } else {
            d3.A4(str2);
            ym4.j jVar = new ym4.j();
            jVar.fromXml(str, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "insertLocalGiftMsg, start assemble msg, giftMsgId:" + strW + ", talker:" + str2 + ", type:" + jVar.getInteger(jVar.f437858d + 6), null);
            if (jVar.getInteger(jVar.f437858d + 6) == 115) {
                i16 = -2130706383;
            } else {
                jVar.getInteger(jVar.f437858d + 6);
                i16 = -2113929167;
            }
            i8 i8Var = new i8();
            i8Var.g1(str);
            i8Var.C1(2);
            i8Var.G1(str2);
            i8Var.h1(g9.o(str2));
            i8Var.p1(1);
            i8Var.setType(i16);
            if (l16 != null) {
                long jLongValue = l16.longValue();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "insertLocalGiftMsg, insert msg, with svrId:" + jLongValue, null);
                i8Var.v1(jLongValue);
            }
            long jKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Ka(i8Var);
            if (jKa < 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EcsGiftMsgService", "insertLocalGiftMsg, insert msg failed, msgId:" + jKa, null);
            } else {
                kotlin.jvm.internal.o.d(str2);
                Ma(str2, i8Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "insertLocalGiftMsg, msgId is " + jKa, null);
            }
        }
        if (z16) {
            long j17 = -1;
            if (x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "tryGetMsgId, xml:".concat(str), null);
            } else {
                qn4.c cVar2 = new qn4.c();
                cVar2.fromXml(str);
                bn4.b bVarM2 = cVar2.m();
                cn4.a aVar2 = bVarM2 != null ? (cn4.a) bVarM2.getCustom(bVarM2.f17155e + 64) : null;
                if (aVar2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "tryGetMsgId, ecsGiftAppMsgInfo is null", null);
                } else {
                    j17 = wx.d.f417803a.a().x0(aVar2.w()).field_msgLocalId;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "insertLocalGiftMsg, jump with msgId:" + j17, null);
            Context context = a3.f181960a;
            Intent intent = new Intent();
            intent.putExtra("Chat_User", str2);
            intent.putExtra("finish_direct", false);
            intent.putExtra("msg_local_id", j17);
            intent.putExtra("from_global_search", true);
            oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
        }
    }

    public void Ma(String talker, i8 msg) {
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(msg, "msg");
        qn4.c cVar = new qn4.c();
        String strJ = msg.j();
        if (strJ == null) {
            strJ = "";
        }
        cVar.fromXml(strJ);
        bn4.b bVarM = cVar.m();
        cn4.a aVar = bVarM != null ? (cn4.a) bVarM.getCustom(bVarM.f17155e + 64) : null;
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "insertToEcsGiftMsgStorage, ecsGiftAppMsgInfo is null", null);
            return;
        }
        String strW = aVar.w();
        String strK = aVar.k();
        long msgId = msg.getMsgId();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "insertToEcsGiftMsgStorage, giftMsgId:" + strW + ", msgId:" + msgId + ", talker:" + talker, null);
        wx.d.f417803a.a().G0(strW, msgId, talker, false, strK);
    }

    public final boolean Na(String str) {
        String strK = rg0.j1.b().k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "isExclusiveGiftReceiver, current user:" + strK + ", recv user:" + str, null);
        if (kotlin.jvm.internal.o.b(str, strK)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "isExclusiveGiftReceiver", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "is not ExclusiveGiftReceiver", null);
        return false;
    }

    public final boolean Pa(y40 y40Var) {
        if (y40Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "isPresentOrderRespValid, resp is null", null);
            return false;
        }
        if (y40Var.b() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "isPresentOrderRespValid, resp present_order_info is null", null);
            return false;
        }
        if (y40Var.b().b() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "isPresentOrderRespValid, resp present_order_info ecsgift is null", null);
            return false;
        }
        if (y40Var.b().b().c() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "isPresentOrderRespValid, resp present_order_info ecsgift gifts is null", null);
            return false;
        }
        if (y40Var.b().b().c().f243591d == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "isPresentOrderRespValid, resp present_order_info ecsgift gifts gift is null", null);
            return false;
        }
        if (y40Var.b().b().c().f243591d.size() >= 1) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "isPresentOrderRespValid, resp gift is null", null);
        return false;
    }

    public final void Ra(Context context, boolean z16, boolean z17, String str, long j16, Map map, di5.a aVar) {
        boolean zBooleanValue = false;
        int i16 = wx.d.f417803a.a().x0(str).field_hasMsgClicked ? 1 : 0;
        Object obj = map != null ? map.get("forceJumpDetail") : null;
        boolean zBooleanValue2 = obj instanceof Boolean ? ((Boolean) obj).booleanValue() : (obj instanceof Integer) && !kotlin.jvm.internal.o.b(obj, 0);
        Object obj2 = map != null ? map.get("forceJumpReceiveFloatPage") : null;
        if (obj2 instanceof Boolean) {
            zBooleanValue = ((Boolean) obj2).booleanValue();
        } else if ((obj2 instanceof Integer) && !kotlin.jvm.internal.o.b(obj2, 0)) {
            zBooleanValue = true;
        }
        Object obj3 = map != null ? map.get("giftTakeMethod") : null;
        Integer numValueOf = obj3 instanceof Number ? Integer.valueOf(((Number) obj3).intValue()) : obj3 instanceof String ? wk5.h0.g((String) obj3) : null;
        Object obj4 = map != null ? map.get("presentStyleType") : null;
        StringBuilder sb6 = new StringBuilder("openEcsGiftReceivePage, isSender:");
        sb6.append(z16);
        sb6.append(", isGroupChatroom:");
        sb6.append(z17);
        sb6.append(", isBoxUnWrapped:");
        sb6.append(i16);
        sb6.append(", giftStatus:");
        sb6.append(j16);
        sb6.append(", forceJumpDetail:");
        sb6.append(zBooleanValue2);
        sb6.append(", forceJumpReceiveFloatPage:");
        sb6.append(zBooleanValue);
        sb6.append(", params:");
        sb6.append(map != null ? map.toString() : null);
        sb6.append(", takeMethod:");
        sb6.append(numValueOf);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", sb6.toString(), null);
        if (numValueOf == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePage, take method is empty", null);
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        if (map != null) {
            map.put("isBoxUnWrapped", Integer.valueOf(i16));
        }
        if (map != null) {
            map.put("showGiftCover", Boolean.TRUE);
        }
        if (!kotlin.jvm.internal.o.b(obj4, 1)) {
            if (!zBooleanValue2 && !z16) {
                int i17 = uy.a.f376842a;
                if (j16 != 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithParams, single type open float page", null);
                    l.f376608a.b(context, map, "ecs_gift_preview_page_single", aVar);
                    return;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithParams, single type open detail page", null);
            l.f376608a.a(context, map, "ecs_gift_detail_page_single", aVar);
            return;
        }
        if (zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithParams, force jump receive float page", null);
            l.f376608a.b(context, map, "ecs_gift_preview_page_group", aVar);
            return;
        }
        if (zBooleanValue2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithParams, force jump detail page", null);
            l.f376608a.a(context, map, "ecs_gift_detail_page_group", aVar);
            return;
        }
        int i18 = uy.f.f376847a;
        if (numValueOf.intValue() != 2) {
            int i19 = uy.a.f376842a;
            if (j16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithParams, multiple type open detail page", null);
                l.f376608a.a(context, map, "ecs_gift_detail_page_group", aVar);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithParams, multiple type open preview page", null);
                l.f376608a.b(context, map, "ecs_gift_preview_page_group", aVar);
                return;
            }
        }
        Object obj5 = map != null ? map.get("userType") : null;
        Object obj6 = map != null ? map.get("exclusiveRecUserName") : null;
        Object obj7 = map != null ? map.get("recipientUserName") : null;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithParams, exclusive gift, is sender", null);
            l.f376608a.a(context, map, "ecs_gift_detail_page_group", aVar);
            return;
        }
        if ((obj5 == null || !kotlin.jvm.internal.o.b(obj5, 2)) && (obj6 == null || obj7 == null || !kotlin.jvm.internal.o.b(obj6, obj7))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithParams, exclusive gift by stand", null);
            l.f376608a.b(context, map, "ecs_gift_preview_page_group", aVar);
            return;
        }
        int i26 = uy.a.f376842a;
        if (j16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithParams, exclusive gift received", null);
            l.f376608a.a(context, map, "ecs_gift_detail_page_group", aVar);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithParams, exclusive gift open float page", null);
            l.f376608a.b(context, map, "ecs_gift_preview_page_group", aVar);
        }
    }

    public boolean Sa(p3 p3Var) {
        if (p3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "showEcsGiftRedLabel, conversation is null", null);
            return false;
        }
        if (!ya()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "showEcsGiftRedLabel, toggle close", null);
            return false;
        }
        if (p3Var.g2(4096)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "showEcsGiftRedLabel, conv ecs gift red digest attr flag", null);
            return true;
        }
        int iFa = Fa(p3Var);
        int i16 = uy.b.f376843a;
        if (iFa <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "showEcsGiftRedLabel, not show red label", null);
            return false;
        }
        p3Var.p1(p3Var.D0() | 4096);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "showEcsGiftRedLabel, update conv ret:" + ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().a0(p3Var, p3Var.l1(), true, true), null);
        return true;
    }

    public void Ta(Context context, i8 msg, Map map) {
        String strO;
        String strM;
        String strK;
        String strP;
        int i16;
        String str;
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(msg, "msg");
        qn4.c cVar = new qn4.c();
        String strJ = msg.j();
        if (strJ == null) {
            strJ = "";
        }
        cVar.fromXml(strJ);
        bn4.b bVarM = cVar.m();
        cn4.a aVar = bVarM != null ? (cn4.a) bVarM.getCustom(bVarM.f17155e + 64) : null;
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "startEcsGiftLogic, ecsGiftAppMsgInfo is null", null);
            return;
        }
        boolean z16 = msg.J0() == 1;
        int subType = aVar.getSubType();
        if (subType != 1 && subType != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "startEcsGiftLogic, open with jumpInfo", null);
            if (aVar.A() == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "startEcsGiftLogic, giftAppMsg jumpInfo is null", null);
                return;
            }
            if (context != null) {
                bv4.m mVarC = bv4.n0.c(np.m.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                np.m mVar = (np.m) mVarC;
                np.a aVar2 = new np.a(context);
                cn4.d dVarA = aVar.A();
                kotlin.jvm.internal.o.d(dVarA);
                x5 x5Var = new x5();
                x5Var.f246008d = dVarA.m();
                boolean[] zArr = x5Var.f246018q;
                zArr[1] = true;
                cn4.h hVarP = dVarA.p();
                if (!x8.K0(hVarP != null ? hVarP.getAppId() : null)) {
                    u5 u5Var = new u5();
                    cn4.h hVarP2 = dVarA.p();
                    u5Var.f244891d = hVarP2 != null ? hVarP2.getAppId() : null;
                    boolean[] zArr2 = u5Var.f244904t;
                    zArr2[1] = true;
                    cn4.h hVarP3 = dVarA.p();
                    u5Var.f244892e = hVarP3 != null ? hVarP3.k() : null;
                    zArr2[2] = true;
                    cn4.h hVarP4 = dVarA.p();
                    u5Var.f244893f = hVarP4 != null ? hVarP4.getPath() : null;
                    zArr2[3] = true;
                    cn4.h hVarP5 = dVarA.p();
                    u5Var.e(hVarP5 != null ? hVarP5.getScene() : 1157);
                    cn4.h hVarP6 = dVarA.p();
                    u5Var.f(hVarP6 != null ? hVarP6.m() : null);
                    cn4.h hVarP7 = dVarA.p();
                    u5Var.f244896i = hVarP7 != null ? hVarP7.o() : 0;
                    zArr2[6] = true;
                    x5Var.f246009e = u5Var;
                    zArr[2] = true;
                }
                cn4.g gVarO = dVarA.o();
                if (!x8.K0(gVarO != null ? gVarO.getAppId() : null)) {
                    s5 s5Var = new s5();
                    cn4.g gVarO2 = dVarA.o();
                    s5Var.f244160d = gVarO2 != null ? gVarO2.getAppId() : null;
                    boolean[] zArr3 = s5Var.f244164h;
                    zArr3[1] = true;
                    cn4.g gVarO3 = dVarA.o();
                    s5Var.f244161e = gVarO3 != null ? gVarO3.getPath() : null;
                    zArr3[2] = true;
                    cn4.g gVarO4 = dVarA.o();
                    s5Var.f244162f = gVarO4 != null ? gVarO4.m() : null;
                    zArr3[3] = true;
                    cn4.g gVarO5 = dVarA.o();
                    s5Var.f244163g = gVarO5 != null ? gVarO5.k() : null;
                    zArr3[4] = true;
                    x5Var.f246010f = s5Var;
                    zArr[3] = true;
                }
                cn4.f fVarK = dVarA.k();
                if (!x8.K0(fVarK != null ? fVarK.getUrl() : null)) {
                    r5 r5Var = new r5();
                    cn4.f fVarK2 = dVarA.k();
                    r5Var.f243903d = fVarK2 != null ? fVarK2.getUrl() : null;
                    r5Var.f243906g[1] = true;
                    x5Var.f246011g = r5Var;
                    zArr[4] = true;
                }
                np.m.Zg(mVar, aVar2, x5Var, null, 4, null);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "hy: no context retrieved!", null);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "startEcsGiftLogic, subtype is " + subType, null);
        if (aVar.u().size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "startEcsGiftLogic, gift msg list is empty", null);
            return;
        }
        Object obj = aVar.u().get(0);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        cn4.b bVar = (cn4.b) obj;
        nx.p pVar = nx.p.f314980a;
        String strG0 = msg.G0();
        if (strG0 == null) {
            strG0 = "";
        }
        String strB = pVar.b(strG0);
        String strY0 = msg.Y0();
        if (strY0 == null) {
            strY0 = "";
        }
        String strB2 = pVar.b(strY0);
        boolean zA4 = d3.A4(msg.V0());
        int iAa = zA4 ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(msg.V0()) : 1;
        wx.e eVarX0 = wx.d.f417803a.a().x0(aVar.w());
        String strK2 = aVar.k();
        if ((strK2.length() == 0) && (strK2 = eVarX0.field_appMsgSign) == null) {
            strK2 = "";
        }
        boolean z17 = eVarX0.field_hasMsgClicked;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("wishContent", aVar.G());
        linkedHashMap.put("orderId", bVar.o());
        linkedHashMap.put("giftMsgId", aVar.w());
        linkedHashMap.put("isGiver", Boolean.valueOf(z16));
        linkedHashMap.put("giftStatus", Long.valueOf(bVar.m()));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("imgUrl", bVar.r());
        linkedHashMap2.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, bVar.t());
        linkedHashMap2.put("saleParamsText", bVar.s());
        linkedHashMap.put("skuCard", linkedHashMap2);
        linkedHashMap.put("isBoxUnWrapped", Integer.valueOf(z17 ? 1 : 0));
        linkedHashMap.put("isGroupChatroom", Boolean.valueOf(zA4));
        linkedHashMap.put("appMsgSign", strK2);
        String strV0 = msg.V0();
        if (strV0 == null) {
            strV0 = "";
        }
        linkedHashMap.put("chatroomId", strV0);
        linkedHashMap.put("groupMemberCnt", Integer.valueOf(iAa));
        linkedHashMap.put("giftTakeMethod", Integer.valueOf(aVar.E()));
        linkedHashMap.put("detailStatusWording", bVar.k());
        linkedHashMap.put("presentCntWording", bVar.p());
        linkedHashMap.put("exclusiveRecUserName", aVar.C());
        cn4.c cVarS = aVar.s();
        if (cVarS == null || (strO = cVarS.o()) == null) {
            strO = "";
        }
        linkedHashMap.put("giftMsgCover", strO);
        if (cVarS == null || (strM = cVarS.m()) == null) {
            strM = "";
        }
        linkedHashMap.put("giftBoxOuterCover", strM);
        if (cVarS == null || (strK = cVarS.k()) == null) {
            strK = "";
        }
        linkedHashMap.put("giftBoxInnerCover", strK);
        if (cVarS == null || (strP = cVarS.p()) == null) {
            strP = "";
        }
        linkedHashMap.put("giftNormalCover", strP);
        linkedHashMap.put("fromProductSet", Integer.valueOf(aVar.r()));
        LinkedList linkedListD = aVar.D();
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedListD, 10));
        Iterator it = linkedListD.iterator();
        while (it.hasNext()) {
            arrayList.add(((cn4.j) it.next()).k());
        }
        linkedHashMap.put("skuImgUrlLists", arrayList);
        linkedHashMap.put("drawTimeWording", aVar.o());
        linkedHashMap.put("lotteryMethod", Integer.valueOf(aVar.B()));
        LinkedList linkedListT = aVar.t();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedListT, 10));
        Iterator it5 = linkedListT.iterator();
        while (it5.hasNext()) {
            arrayList2.add(Byte.valueOf((byte) ((Number) it5.next()).intValue()));
        }
        linkedHashMap.put("giftLabels", ph5.n0.L0(arrayList2));
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (zA4) {
            String strJ2 = msg.j();
            if (strJ2 == null) {
                strJ2 = "";
            }
            Map mapC = da.c(strJ2, "msg", null);
            if (mapC == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftUtil", "getAppMsgFromUserName fail, value is null", null);
                str = null;
            } else {
                str = (String) mapC.get(".msg.fromusername");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftUtil", "getAppMsgFromUserName, fromUserName:" + str, null);
            }
            if (str != null) {
                String strB3 = pVar.b(str);
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(str);
                String strD = q0VarQ0 != null ? q0VarQ0.d() : null;
                if (strD == null) {
                    strD = "";
                }
                linkedHashMap.put("giverNickName", strB3);
                linkedHashMap.put("giverHeadImgUrl", strD);
            }
            i16 = 1;
            linkedHashMap.put("sendType", 1);
            linkedHashMap.put("presentStyleType", 1);
            linkedHashMap.put("isReceiveGiftDisable", Integer.valueOf(aVar.m()));
            String strY02 = msg.Y0();
            if (strY02 == null) {
                strY02 = "";
            }
            linkedHashMap.put("recipientUserName", strY02);
        } else {
            i16 = 1;
            String strG02 = msg.G0();
            if (strG02 == null) {
                strG02 = "";
            }
            linkedHashMap.put("giverUserName", strG02);
            linkedHashMap.put("giverNickName", strB);
            String strY03 = msg.Y0();
            if (strY03 == null) {
                strY03 = "";
            }
            linkedHashMap.put("recipientUserName", strY03);
            linkedHashMap.put("recipientNickName", strB2);
            linkedHashMap.put("sendType", 0);
            linkedHashMap.put("presentStyleType", 0);
        }
        Ra(context, z16, zA4, aVar.w(), bVar.m(), linkedHashMap, null);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("ecs_gift_msg", "view_clk", ph5.c1.j(new oh5.l("type", Integer.valueOf(zA4 ? 2 : i16)), new oh5.l("group_member_uv", Integer.valueOf(iAa)), new oh5.l("chatroom_id", msg.V0()), new oh5.l("gift_msg_id", aVar.w()), new oh5.l("order_id", bVar.o()), new oh5.l("gift_status", Long.valueOf(bVar.m())), new oh5.l("is_sender", Integer.valueOf(msg.J0())), new oh5.l("take_method", Integer.valueOf(aVar.E()))), 12, false);
    }

    public boolean fa(i8 oldMsg, i8 newMsg) {
        kotlin.jvm.internal.o.g(oldMsg, "oldMsg");
        kotlin.jvm.internal.o.g(newMsg, "newMsg");
        if (oldMsg.getType() == -2113929167 || oldMsg.getType() == -2130706383) {
            if (newMsg.getType() == -2113929167 || newMsg.getType() == -2130706383) {
                qn4.c cVar = new qn4.c();
                String strJ = oldMsg.j();
                if (strJ == null) {
                    strJ = "";
                }
                cVar.fromXml(strJ);
                bn4.b bVarM = cVar.m();
                cn4.a aVar = bVarM != null ? (cn4.a) bVarM.getCustom(bVarM.f17155e + 64) : null;
                if (aVar == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "canEcsGiftMsgUpdate, oldEcsGiftAppMsgInfo is null", null);
                    return false;
                }
                qn4.c cVar2 = new qn4.c();
                String strJ2 = newMsg.j();
                cVar2.fromXml(strJ2 != null ? strJ2 : "");
                bn4.b bVarM2 = cVar2.m();
                cn4.a aVar2 = bVarM2 != null ? (cn4.a) bVarM2.getCustom(bVarM2.f17155e + 64) : null;
                if (aVar2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "canEcsGiftMsgUpdate, newEcsGiftAppMsgInfo is null", null);
                    return false;
                }
                String strW = aVar2.w();
                String strW2 = aVar.w();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "canEcsGiftMsgUpdate, oldGiftMsgId:" + strW2 + ", newGiftMsgId:" + strW, null);
                if (!kotlin.jvm.internal.o.b(strW, strW2)) {
                    ((nx.x0) ((ox.h2) bv4.n0.c(ox.h2.class))).aa("EcsGiftMsgUpdateError", 2, null);
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "canEcsGiftMsgUpdate, msg id is not equal", null);
                    return false;
                }
                if (aVar2.u().isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "canEcsGiftMsgUpdate, new gift msg list is empty", null);
                    return false;
                }
                Object obj = aVar2.u().get(0);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                cn4.b bVar = (cn4.b) obj;
                long jM = bVar.m();
                long jW = bVar.w();
                if (aVar.u().isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "canEcsGiftMsgUpdate, old gift msg list is empty", null);
                    return false;
                }
                Object obj2 = aVar.u().get(0);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                cn4.b bVar2 = (cn4.b) obj2;
                long jM2 = bVar2.m();
                long jW2 = bVar2.w();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "canEcsGiftMsgUpdate, oldGiftMsgStatus:" + jM2 + ", oldGiftMsgStatusVersion:" + jW2 + ", newGiftMsgStatus:" + jM + ", newGiftMsgStatusVersion:" + jW, null);
                return kotlin.jvm.internal.o.b(strW2, strW) && jW >= jW2;
            }
        }
        ((nx.x0) ((ox.h2) bv4.n0.c(ox.h2.class))).aa("EcsGiftMsgUpdateError", 1, null);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "canEcsGiftMsgUpdate, msg is not ecs gift msg", null);
        return false;
    }

    public final boolean ga(String str) {
        if (!ya()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "canHandleConversationDigest, toggle close, not show red digest", null);
            return false;
        }
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "handleConvDigestOnEcsGiftInvalid, talker is null", null);
            return false;
        }
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "canHandleConversationDigest, acc not ready", null);
            return false;
        }
        String str2 = ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f60611c;
        if (str2 == null) {
            str2 = "";
        }
        if (kotlin.jvm.internal.o.b(str2, str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "canHandleConversationDigest, is in current conv", null);
            return false;
        }
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().p(str) != null) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "canHandleConversationDigest, conv is null", null);
        return false;
    }

    public void ma(String talker) {
        kotlin.jvm.internal.o.g(talker, "talker");
        try {
            if (talker.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "clearEcsGiftRedLabel, talker is empty", null);
                return;
            }
            p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().p(talker);
            if (p3VarP == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "clearEcsGiftRedLabel, conv is empty", null);
                return;
            }
            if (p3VarP.g2(4096)) {
                p3VarP.h2(4096);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "clearEcsGiftRedLabel, convRet:" + ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().a0(p3VarP, talker, true, true), null);
            }
            ((rd5.t0) rd5.t0.f344539d).h(new v(talker), "MicroMsg.EcsGiftMsgService");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.EcsGiftMsgService", e16, "clearEcsGiftRedLabel error", new Object[0]);
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(this.f376633n);
    }

    public final void sa(String str) {
        if (str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "downloadEcsGiftImage, empty url", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "downloadEcsGiftImage, start preload img:".concat(str), null);
        String strValueOf = String.valueOf((String) ((oh5.n) ((d1) ((ox.x1) bv4.n0.c(ox.x1.class))).f376532d).getValue());
        vu0.a aVarB = vu0.a.b();
        wu0.f fVar = new wu0.f();
        fVar.f417286g = strValueOf;
        fVar.f417281b = true;
        aVarB.d(str, fVar.a(), new w(str));
    }

    public boolean ya() {
        StringBuilder sb6 = new StringBuilder("shouldShowEcsGiftRedDigest: ");
        oh5.g gVar = this.f376632m;
        sb6.append(((Number) ((oh5.n) gVar).getValue()).intValue());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", sb6.toString(), null);
        return ((Number) ((oh5.n) gVar).getValue()).intValue() > 0;
    }
}
