package f64;

import android.content.Context;
import bv4.n0;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.StatusAffDBTecLogStruct;
import com.tencent.mm.autogen.mmdata.rpt.TextStateCardExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.TextStateFriendTopicListStruct;
import com.tencent.mm.autogen.mmdata.rpt.TextStatusCliPostStruct;
import com.tencent.mm.autogen.mmdata.rpt.TextStatusDoNotDisturbStruct;
import com.tencent.mm.autogen.mmdata.rpt.TextStatusHistoryPageV2Struct;
import com.tencent.mm.autogen.mmdata.rpt.TextStatusNotificationCliOpStruct;
import com.tencent.mm.autogen.mmdata.rpt.TextStatusOperateCliLogStruct;
import com.tencent.mm.sdk.platformtools.f2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import e64.o0;
import e64.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.d0;
import qr.c1;
import r44.f0;
import s44.d1;
import s44.z0;
import wk5.i0;

/* loaded from: classes10.dex */
public final class o {

    /* renamed from: a */
    public static final o f226133a = new o();

    public static void f(o oVar, long j16, String str, String str2, long j17, String str3, long j18, int i16, Object obj) {
        String sessionId;
        String actionResult = (i16 & 2) != 0 ? "" : str;
        if ((i16 & 4) != 0) {
            p0 p0VarB = oVar.b();
            sessionId = p0VarB != null ? p0VarB.f219286d : null;
            if (sessionId == null) {
                sessionId = "";
            }
        } else {
            sessionId = str2;
        }
        long j19 = (i16 & 8) != 0 ? 0L : j17;
        String str4 = (i16 & 16) == 0 ? str3 : "";
        long j26 = (i16 & 32) == 0 ? j18 : 0L;
        oVar.getClass();
        kotlin.jvm.internal.o.g(actionResult, "actionResult");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        m2.m("MicroMsg.TextStatus.tsReport", "report22208: action=" + j16 + ", actionResult=" + actionResult + ", btnStyle=" + j19 + ", redDotType=" + j26, new Object[0]);
        TextStatusOperateCliLogStruct textStatusOperateCliLogStruct = new TextStatusOperateCliLogStruct();
        textStatusOperateCliLogStruct.f58302e = j16;
        textStatusOperateCliLogStruct.f58303f = textStatusOperateCliLogStruct.b("ActionResult", i0.s(actionResult, ',', ';', false, 4, null), true);
        textStatusOperateCliLogStruct.f58304g = kc.c();
        textStatusOperateCliLogStruct.f58301d = textStatusOperateCliLogStruct.b("SessionID", sessionId, true);
        textStatusOperateCliLogStruct.f58309l = textStatusOperateCliLogStruct.b("SceneSessionID", ((r) ((z0) n0.c(z0.class))).da(), true);
        textStatusOperateCliLogStruct.f58310m = textStatusOperateCliLogStruct.b("PageID", ((r) ((z0) n0.c(z0.class))).aa(), true);
        textStatusOperateCliLogStruct.f58305h = j19;
        textStatusOperateCliLogStruct.f58306i = textStatusOperateCliLogStruct.b("ToStatusID", str4, true);
        textStatusOperateCliLogStruct.f58307j = j26;
        textStatusOperateCliLogStruct.k();
        f226133a.n(textStatusOperateCliLogStruct);
    }

    public static void g(o oVar, Context context, long j16, String str, b64.f fVar, long j17, long j18, long j19, long j26, Integer num, String str2, long j27, int i16, Object obj) throws JSONException {
        boolean z16;
        String actionResult = (i16 & 4) != 0 ? "" : str;
        b64.f fVarM = (i16 & 8) != 0 ? null : fVar;
        long j28 = (i16 & 16) != 0 ? 0L : j17;
        long j29 = (i16 & 32) != 0 ? 0L : j18;
        long j36 = (i16 & 64) != 0 ? -1L : j19;
        long j37 = (i16 & 128) != 0 ? 0L : j26;
        Integer num2 = (i16 & 256) != 0 ? 0 : num;
        String statusOwnerUserName = (i16 & 512) != 0 ? "" : str2;
        long j38 = (i16 & 1024) != 0 ? 0L : j27;
        oVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(actionResult, "actionResult");
        kotlin.jvm.internal.o.g(statusOwnerUserName, "statusOwnerUserName");
        com.tencent.mm.protobuf.f fVarYa = ((y80.e) ((z80.e) n0.c(z80.e.class))).ya(context, 9, p0.class);
        if (fVarYa == null) {
            m2.e("MicroMsg.TextStatus.tsReport", "report null err :".concat(context.getClass().getSimpleName()), null);
            fVarYa = new p0();
            z16 = false;
        } else {
            z16 = true;
        }
        if (fVarM == null) {
            fVarM = f0.f341985a.M(((p0) fVarYa).f219287e);
        }
        if (fVarM == null && !x8.K0(statusOwnerUserName)) {
            fVarM = f0.f341985a.M(statusOwnerUserName);
        }
        if (fVarM == null) {
            return;
        }
        if (31 <= j16 && j16 < 39) {
            boolean zC = u44.c.f369894a.c();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("has_multi_status_reddot", zC ? 1 : 0);
            actionResult = jSONObject.toString();
            kotlin.jvm.internal.o.f(actionResult, "toString(...)");
        }
        if (j16 == 28 && f0.f341985a.M(tf1.a.a()) == null) {
            actionResult = "";
        }
        TextStateCardExposeStruct textStateCardExposeStruct = new TextStateCardExposeStruct();
        p0 p0Var = (p0) fVarYa;
        textStateCardExposeStruct.f58171d = textStateCardExposeStruct.b("SessionID", p0Var.f219286d, true);
        textStateCardExposeStruct.D = textStateCardExposeStruct.b("SceneSessionID", ((r) ((z0) n0.c(z0.class))).da(), true);
        textStateCardExposeStruct.E = textStateCardExposeStruct.b("PageID", ((r) ((z0) n0.c(z0.class))).aa(), true);
        o0 o0VarX = ja0.i0.x(fVarM, false, 1, null);
        textStateCardExposeStruct.f58172e = textStateCardExposeStruct.b("TopicID", o0VarX.f219263d, true);
        textStateCardExposeStruct.f58170J = o0VarX.f219275s;
        textStateCardExposeStruct.K = textStateCardExposeStruct.b("ClusterID", b64.c.c(o0VarX), true);
        textStateCardExposeStruct.f58173f = textStateCardExposeStruct.b("TextStatusID", fVarM.field_StatusID, true);
        textStateCardExposeStruct.f58175h = textStateCardExposeStruct.b("IconID", fVarM.field_IconID, true);
        String strD = n54.a.d(o0VarX);
        if (strD == null) {
            strD = "";
        }
        textStateCardExposeStruct.f58176i = textStateCardExposeStruct.b("SourceID", strD, true);
        textStateCardExposeStruct.f58177j = textStateCardExposeStruct.b("SourceActivityID", n54.a.a(o0VarX), true);
        String strE = n54.a.e(o0VarX);
        textStateCardExposeStruct.f58178k = textStateCardExposeStruct.b("SourceName", strE != null ? i0.s(strE, ',', ';', false, 4, null) : null, true);
        textStateCardExposeStruct.f58179l = textStateCardExposeStruct.b("SourceExtraInfo", p0Var.f219288f, true);
        textStateCardExposeStruct.f58180m = textStateCardExposeStruct.b("CurrLikeIcon", p0Var.f219289g, true);
        long j39 = j28;
        textStateCardExposeStruct.f58181n = p0Var.f219290h;
        textStateCardExposeStruct.f58182o = p0Var.f219291i;
        textStateCardExposeStruct.f58183p = textStateCardExposeStruct.b("AuthorUsername", p0Var.f219287e, true);
        textStateCardExposeStruct.f58184q = kotlin.jvm.internal.o.b(tf1.a.a(), p0Var.f219287e) ? 1L : 2L;
        textStateCardExposeStruct.f58185r = p0Var.f219292m;
        textStateCardExposeStruct.I = num2 != null ? num2.intValue() : 0L;
        textStateCardExposeStruct.f58186s = p0Var.f219293n > 0 ? 1L : 0L;
        textStateCardExposeStruct.f58187t = j36 != -1 ? j36 : p0Var.f219294o;
        textStateCardExposeStruct.f58188u = j16;
        textStateCardExposeStruct.f58189v = textStateCardExposeStruct.b("ActionResult", i0.s(actionResult, ',', ';', false, 4, null), true);
        if (!z16) {
            textStateCardExposeStruct.f58189v = textStateCardExposeStruct.b("ActionResult", textStateCardExposeStruct.f58189v + "_error", true);
        }
        textStateCardExposeStruct.f58190w = kc.c();
        textStateCardExposeStruct.f58191x = p0Var.f219295p;
        textStateCardExposeStruct.f58192y = textStateCardExposeStruct.b("SourceFeedID", p0Var.f219296q, true);
        textStateCardExposeStruct.f58193z = p0Var.f219297r;
        textStateCardExposeStruct.A = p0Var.f219298s;
        textStateCardExposeStruct.B = p0Var.f219299t;
        textStateCardExposeStruct.C = ((fVarM.F0() & 4) > 0L ? 1 : ((fVarM.F0() & 4) == 0L ? 0 : -1)) != 0 ? 1L : 2L;
        textStateCardExposeStruct.F = j39;
        textStateCardExposeStruct.G = j29;
        textStateCardExposeStruct.H = j37;
        o oVar2 = f226133a;
        textStateCardExposeStruct.L = oVar2.a();
        textStateCardExposeStruct.M = textStateCardExposeStruct.b("CustomTitle", p64.i.a().a(fVarM.field_IconID) ? p64.i.a().m(o0VarX) : "", true);
        textStateCardExposeStruct.O = fVarM.L0() ? 1L : 2L;
        textStateCardExposeStruct.N = fVarM.field_MediaType;
        long j46 = j38;
        if (j46 > 0) {
            textStateCardExposeStruct.f58185r = j46;
        }
        oh5.l lVarD = oVar2.d(fVarM.field_UserName, true);
        textStateCardExposeStruct.P = ((Number) lVarD.f319907d).longValue();
        textStateCardExposeStruct.Q = textStateCardExposeStruct.b("CoExistStatusList", (String) lVarD.f319908e, true);
        textStateCardExposeStruct.k();
        oVar2.n(textStateCardExposeStruct);
        m2.m("MicroMsg.TextStatus.tsReport", "report22216: action=" + textStateCardExposeStruct.f58188u + ", scene=" + textStateCardExposeStruct.f58185r, new Object[0]);
    }

    public static void h(o oVar, long j16, String str, int i16, String str2, String str3, String str4, int i17, long j17, long j18, String str5, Integer num, String str6, String str7, String str8, int i18, Object obj) {
        String sessionId;
        String str9;
        long j19;
        long j26;
        String iconId = (i18 & 2) != 0 ? "" : str;
        int i19 = (i18 & 4) != 0 ? 0 : i16;
        String toUserName = (i18 & 8) != 0 ? "" : str2;
        String uvPerIcon = (i18 & 16) != 0 ? "" : str3;
        if ((i18 & 32) != 0) {
            p0 p0VarB = oVar.b();
            sessionId = p0VarB != null ? p0VarB.f219286d : null;
            if (sessionId == null) {
                sessionId = "";
            }
        } else {
            sessionId = str4;
        }
        int i26 = (i18 & 64) != 0 ? 0 : i17;
        long j27 = (i18 & 128) != 0 ? 0L : j17;
        long j28 = (i18 & 256) != 0 ? 0L : j18;
        String str10 = (i18 & 512) != 0 ? null : str5;
        Integer num2 = (i18 & 1024) != 0 ? null : num;
        String contentList = (i18 & 2048) != 0 ? "" : str6;
        String actionResult = (i18 & 4096) != 0 ? "" : str7;
        String myStatusList = (i18 & 8192) != 0 ? "" : str8;
        oVar.getClass();
        kotlin.jvm.internal.o.g(iconId, "iconId");
        kotlin.jvm.internal.o.g(toUserName, "toUserName");
        kotlin.jvm.internal.o.g(uvPerIcon, "uvPerIcon");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(contentList, "contentList");
        kotlin.jvm.internal.o.g(actionResult, "actionResult");
        kotlin.jvm.internal.o.g(myStatusList, "myStatusList");
        String str11 = myStatusList;
        b64.f fVarM = f0.f341985a.M(tf1.a.a());
        String str12 = fVarM != null ? fVarM.field_IconID : null;
        String str13 = str12 == null ? "" : str12;
        if (wk5.n0.K(iconId) || wk5.n0.K(str13) || !kotlin.jvm.internal.o.b(iconId, str13)) {
            str9 = str10;
            j19 = j28;
            j26 = 0;
        } else {
            str9 = str10;
            j26 = 1;
            j19 = j28;
        }
        TextStateFriendTopicListStruct textStateFriendTopicListStruct = new TextStateFriendTopicListStruct();
        String str14 = contentList;
        textStateFriendTopicListStruct.f58195e = j16;
        textStateFriendTopicListStruct.f58196f = textStateFriendTopicListStruct.b("IconID", iconId, true);
        textStateFriendTopicListStruct.f58198h = i19;
        textStateFriendTopicListStruct.f58197g = textStateFriendTopicListStruct.b("ToUsername", toUserName, true);
        textStateFriendTopicListStruct.f58199i = textStateFriendTopicListStruct.b("UvPerIcon", uvPerIcon, true);
        textStateFriendTopicListStruct.f58200j = i26;
        textStateFriendTopicListStruct.f58202l = j26;
        textStateFriendTopicListStruct.f58204n = j27;
        textStateFriendTopicListStruct.f58194d = textStateFriendTopicListStruct.b("SessionID", sessionId, true);
        textStateFriendTopicListStruct.f58203m = textStateFriendTopicListStruct.b("SceneSessionID", ((r) ((z0) n0.c(z0.class))).da(), true);
        textStateFriendTopicListStruct.f58201k = j19;
        textStateFriendTopicListStruct.f58205o = oVar.a();
        textStateFriendTopicListStruct.f58207q = num2 != null ? num2.intValue() : -1L;
        textStateFriendTopicListStruct.f58206p = textStateFriendTopicListStruct.b("CustomTitle", str9, true);
        textStateFriendTopicListStruct.f58208r = textStateFriendTopicListStruct.b("ContentList", str14, true);
        textStateFriendTopicListStruct.f58209s = textStateFriendTopicListStruct.b("ActionResult", i0.s(actionResult, ',', ';', false, 4, null), true);
        textStateFriendTopicListStruct.f58210t = textStateFriendTopicListStruct.b("MyStatusList", i0.r(str11, ",", ";", false), true);
        textStateFriendTopicListStruct.k();
        f226133a.n(textStateFriendTopicListStruct);
    }

    public static void i(o oVar, long j16, String str, String NotificationSessionID, int i16, String str2, int i17, int i18, int i19, int i26, String str3, String str4, String str5, String str6, String str7, int i27, Object obj) {
        String SessionID;
        String str8;
        String str9 = (i27 & 2) != 0 ? "" : str;
        int i28 = (i27 & 8) != 0 ? 0 : i16;
        if ((i27 & 16) != 0) {
            p0 p0VarB = oVar.b();
            SessionID = p0VarB != null ? p0VarB.f219286d : null;
            if (SessionID == null) {
                SessionID = "";
            }
        } else {
            SessionID = str2;
        }
        int i29 = (i27 & 32) != 0 ? 0 : i17;
        int i36 = (i27 & 64) != 0 ? 0 : i18;
        int i37 = (i27 & 128) != 0 ? 0 : i19;
        int i38 = (i27 & 256) == 0 ? i26 : 0;
        String ToUserSessionID = (i27 & 512) != 0 ? "" : str3;
        String ToUserIconID = (i27 & 1024) != 0 ? "" : str4;
        String ToUserSourceID = (i27 & 2048) != 0 ? "" : str5;
        String ToUserHashTag = (i27 & 4096) != 0 ? "" : str6;
        String ToUserStatusID = (i27 & 8192) != 0 ? "" : str7;
        oVar.getClass();
        kotlin.jvm.internal.o.g(NotificationSessionID, "NotificationSessionID");
        kotlin.jvm.internal.o.g(SessionID, "SessionID");
        kotlin.jvm.internal.o.g(ToUserSessionID, "ToUserSessionID");
        kotlin.jvm.internal.o.g(ToUserIconID, "ToUserIconID");
        kotlin.jvm.internal.o.g(ToUserSourceID, "ToUserSourceID");
        kotlin.jvm.internal.o.g(ToUserHashTag, "ToUserHashTag");
        kotlin.jvm.internal.o.g(ToUserStatusID, "ToUserStatusID");
        String str10 = ToUserStatusID;
        TextStatusNotificationCliOpStruct textStatusNotificationCliOpStruct = new TextStatusNotificationCliOpStruct();
        textStatusNotificationCliOpStruct.f58287f = j16;
        textStatusNotificationCliOpStruct.f58289h = kc.c();
        textStatusNotificationCliOpStruct.f58288g = textStatusNotificationCliOpStruct.b("ActionResult", str9, true);
        textStatusNotificationCliOpStruct.f58286e = textStatusNotificationCliOpStruct.b("NotificationSessionID", NotificationSessionID, true);
        textStatusNotificationCliOpStruct.f58290i = i28;
        textStatusNotificationCliOpStruct.f58285d = textStatusNotificationCliOpStruct.b("SessionID", SessionID, true);
        textStatusNotificationCliOpStruct.f58291j = i29;
        textStatusNotificationCliOpStruct.f58292k = i36;
        textStatusNotificationCliOpStruct.f58293l = i37;
        textStatusNotificationCliOpStruct.f58294m = i38;
        textStatusNotificationCliOpStruct.f58295n = textStatusNotificationCliOpStruct.b("ToUserSessionID", ToUserSessionID, true);
        textStatusNotificationCliOpStruct.f58296o = textStatusNotificationCliOpStruct.b("ToUserIconID", ToUserIconID, true);
        textStatusNotificationCliOpStruct.f58297p = textStatusNotificationCliOpStruct.b("ToUserSourceID", ToUserSourceID, true);
        textStatusNotificationCliOpStruct.f58298q = textStatusNotificationCliOpStruct.b("ToUserHashTag", ToUserHashTag, true);
        textStatusNotificationCliOpStruct.f58299r = textStatusNotificationCliOpStruct.b("ToUserStatusID", str10, true);
        b64.f fVarM = f0.f341985a.M(tf1.a.a());
        textStatusNotificationCliOpStruct.f58300s = textStatusNotificationCliOpStruct.b("MyCurrentStatusID", (fVarM == null || (str8 = fVarM.field_StatusID) == null) ? "" : str8, true);
        textStatusNotificationCliOpStruct.k();
        oVar.n(textStatusNotificationCliOpStruct);
    }

    public static void j(o oVar, long j16, long j17, String SessionID, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            j17 = 0;
        }
        if ((i16 & 4) != 0) {
            p0 p0VarB = oVar.b();
            SessionID = p0VarB != null ? p0VarB.f219286d : null;
            if (SessionID == null) {
                SessionID = "";
            }
        }
        oVar.getClass();
        kotlin.jvm.internal.o.g(SessionID, "SessionID");
        TextStatusHistoryPageV2Struct textStatusHistoryPageV2Struct = new TextStatusHistoryPageV2Struct();
        textStatusHistoryPageV2Struct.f58283f = j16;
        textStatusHistoryPageV2Struct.f58284g = j17;
        textStatusHistoryPageV2Struct.f58281d = textStatusHistoryPageV2Struct.b("SessionID", SessionID, true);
        textStatusHistoryPageV2Struct.f58282e = textStatusHistoryPageV2Struct.b("SceneSessionID", ((r) ((z0) n0.c(z0.class))).da(), true);
        textStatusHistoryPageV2Struct.k();
        oVar.n(textStatusHistoryPageV2Struct);
    }

    public final long a() {
        if (p64.i.a().J()) {
            return 4L;
        }
        if (p64.i.a().x()) {
            return 5L;
        }
        if (p64.i.a().F()) {
            return 3L;
        }
        return (p64.i.a().H() || p64.i.a().D() || p64.i.a().E() || p64.i.a().y() || p64.i.a().w()) ? 2L : 1L;
    }

    public final p0 b() {
        try {
            return (p0) ((so3.r) ((c1) n0.c(c1.class))).aa(9, "TextStatusCardExposed");
        } catch (Throwable unused) {
            return null;
        }
    }

    public final long c() {
        if (p64.i.a().I()) {
            return 2L;
        }
        if (p64.i.a().H()) {
            return 3L;
        }
        if (p64.i.a().F()) {
            return 4L;
        }
        if (p64.i.a().w()) {
            return 5L;
        }
        if (p64.i.a().x()) {
            return 6L;
        }
        return p64.i.a().y() ? 7L : 1L;
    }

    public final oh5.l d(String str, boolean z16) {
        String strA = "";
        if (str == null || wk5.n0.K(str)) {
            return new oh5.l(0L, "");
        }
        List listN = f0.f341985a.H().n(str);
        long size = listN.size();
        if (size > 0 && z16) {
            ArrayList arrayList = new ArrayList(d0.q(listN, 10));
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                arrayList.add(((b64.f) it.next()).field_StatusID);
            }
            strA = f2.a(arrayList, ";");
        }
        return new oh5.l(Long.valueOf(size), strA);
    }

    public final void e(d1 d1Var, long j16) {
        oh5.f0 f0Var;
        if (d1Var != null) {
            TextStatusCliPostStruct textStatusCliPostStruct = new TextStatusCliPostStruct();
            String str = d1Var.f218984h;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            textStatusCliPostStruct.f58229d = textStatusCliPostStruct.b("SessionID", str, true);
            textStatusCliPostStruct.f58231e = textStatusCliPostStruct.b("CliPostID", String.valueOf(d1Var.f218986m), true);
            textStatusCliPostStruct.f58233f = d1Var.f218985i;
            textStatusCliPostStruct.f58235g = d1Var.f218986m;
            textStatusCliPostStruct.f58239i = j16;
            textStatusCliPostStruct.f58241j = kc.c();
            textStatusCliPostStruct.P = d1Var.f218987n;
            textStatusCliPostStruct.Q = d1Var.f218988o;
            textStatusCliPostStruct.R = 0L;
            textStatusCliPostStruct.M = d1Var.f218989p;
            textStatusCliPostStruct.N = d1Var.f218990q;
            textStatusCliPostStruct.O = textStatusCliPostStruct.b("FinalCustomTitle", d1Var.f218991r, true);
            textStatusCliPostStruct.Z = d1Var.f218996w;
            textStatusCliPostStruct.f58240i0 = textStatusCliPostStruct.b("WeRunInfo", d1Var.f218997x, true);
            textStatusCliPostStruct.f58242j0 = textStatusCliPostStruct.b("PaymentInfo", d1Var.f218998y, true);
            textStatusCliPostStruct.f58246l0 = textStatusCliPostStruct.b("PostRecomIconID", p64.i.a().f(), true);
            o oVar = f226133a;
            textStatusCliPostStruct.f58248m0 = oVar.c();
            textStatusCliPostStruct.f58258r0 = d1Var.f218980d.E;
            String str2 = d1Var.D;
            textStatusCliPostStruct.f58262t0 = textStatusCliPostStruct.b("EnterSceneInfo", str2 != null ? i0.s(str2, ',', ';', false, 4, null) : null, true);
            long j17 = d1Var.F;
            textStatusCliPostStruct.f58270x0 = j17;
            if (j16 == 1) {
                textStatusCliPostStruct.f58272y0 = j17 + 1;
            } else {
                textStatusCliPostStruct.f58272y0 = j17;
            }
            textStatusCliPostStruct.k();
            oVar.n(textStatusCliPostStruct);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.TextStatus.tsReport", "postReportByTextStatusDoWhatActivity: param is null", null);
        }
    }

    public final void k(int i16, int i17, String str, String str2, String str3, int i18) {
        TextStatusDoNotDisturbStruct textStatusDoNotDisturbStruct = new TextStatusDoNotDisturbStruct();
        textStatusDoNotDisturbStruct.f58275d = i16;
        textStatusDoNotDisturbStruct.f58276e = i17;
        textStatusDoNotDisturbStruct.f58277f = textStatusDoNotDisturbStruct.b("Chatname", str, true);
        textStatusDoNotDisturbStruct.f58278g = textStatusDoNotDisturbStruct.b("ToUsername", str2, true);
        textStatusDoNotDisturbStruct.f58279h = textStatusDoNotDisturbStruct.b("ToTextstatusID", str3, true);
        textStatusDoNotDisturbStruct.f58280i = i18;
        n(textStatusDoNotDisturbStruct);
    }

    public final void l(long j16, Integer num, Integer num2, String str, Long l16, Long l17, Long l18) {
        StatusAffDBTecLogStruct statusAffDBTecLogStruct = new StatusAffDBTecLogStruct();
        statusAffDBTecLogStruct.f57936d = j16;
        if (num != null) {
            num.intValue();
            statusAffDBTecLogStruct.f57937e = num.intValue();
        }
        if (num2 != null) {
            num2.intValue();
            statusAffDBTecLogStruct.f57938f = num2.intValue();
        }
        if (str != null) {
            statusAffDBTecLogStruct.f57939g = statusAffDBTecLogStruct.b("TaskId", str, true);
        }
        if (l16 != null) {
            l16.longValue();
            statusAffDBTecLogStruct.f57940h = l16.longValue();
        }
        if (l17 != null) {
            l17.longValue();
            statusAffDBTecLogStruct.f57941i = l17.longValue();
        }
        if (l18 != null) {
            l18.longValue();
            statusAffDBTecLogStruct.f57942j = l18.longValue();
        }
        statusAffDBTecLogStruct.k();
    }

    public final void n(ql3.a aVar) {
        String strN = aVar.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        m2.j("MicroMsg.TextStatus.tsReport", "report%s %s", Integer.valueOf(aVar.g()), i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}
