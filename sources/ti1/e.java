package ti1;

import android.content.ContentValues;
import android.text.TextUtils;
import bu0.x2;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.events.ChatroomMemberInviteerUpdatedEvent;
import com.tencent.mm.autogen.events.GetNewContactEvent;
import com.tencent.mm.plugin.sns.storage.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.h3;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import com.tencent.mm.storage.y2;
import dl.g2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import nt0.b2;
import nt0.n8;
import nt0.s1;
import nt0.w1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r53.b3;
import wq4.cw4;
import wq4.dw4;
import wq4.ew;
import wq4.fw;
import wq4.fy5;
import wq4.i70;
import wq4.j80;
import wq4.rd4;
import wq4.uc4;
import wq4.xc4;
import yt.u2;

/* loaded from: classes7.dex */
public class e implements b3, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public static int f364687d = -1;

    public static boolean a(d3 d3Var, uc4 uc4Var, boolean z16) {
        JSONObject jSONObject;
        rz0.a aVarG;
        JSONArray jSONArray = null;
        if (d3Var == null || x8.K0(d3Var.h1())) {
            m2.e("MicroMsg.BigBallContactAssemblerImpl", "dkinit dealModContactExtInfo failed invalid contact", null);
            return false;
        }
        String username = d3Var.h1();
        String strQ0 = d3Var.Q0();
        if (d3Var.v2()) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.da().m(username, true);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.da().m(username, false);
            ((wf1.p) ((rt.b0) bv4.n0.c(rt.b0.class))).Ta(username);
            com.tencent.mm.modelavatar.b1.ma().t0(username);
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "isDeleteContact, so delete avatar file.", null);
        } else {
            com.tencent.mm.modelavatar.q0 q0VarE = com.tencent.mm.modelavatar.g.e(username, uc4Var, d3Var);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.ma().x0(q0VarE);
        }
        fy5 fy5Var = uc4Var.R;
        if (!d3Var.h1().endsWith("@chatroom") && fy5Var != null) {
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "SnsFlag modcontact " + fy5Var.f399500d + " " + uc4Var.f411507d, null);
            StringBuilder sb6 = new StringBuilder("SnsBg modcontact ");
            sb6.append(fy5Var.f399501e);
            m2.j("MicroMsg.BigBallContactAssemblerImpl", sb6.toString(), null);
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "SnsBgId modcontact " + fy5Var.f399502f, null);
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "SnsBgId modcontact " + fy5Var.f399503g, null);
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "SnsBgId modcontact " + fy5Var.f399504h, null);
            if (cw3.q0.c() != null) {
                ((z1) cw3.q0.c()).i2(d3Var.h1(), fy5Var);
            }
        }
        if (d3Var.u2()) {
            com.tencent.mm.plugin.profile.w0.e(username, strQ0);
        }
        if (d3Var.u2() && ((d3Var.getSource() == 10 || d3Var.getSource() == 13) && (aVarG = nz0.k.aa().g(d3Var.Q0())) != null && !x8.K0(aVarG.f350866u))) {
            aVarG.f350853h = d3Var.h1();
            nz0.k.aa().i(aVarG.f350866u, aVarG);
        }
        d(uc4Var, username, d3Var, z16);
        if (d3.G3(username)) {
            i70 i70Var = uc4Var.W;
            if (i70Var == null) {
                m2.e("MicroMsg.BigBallContactAssemblerImpl", "[-] cmdMC.CustomizedInfo is null, user:%s", username);
            } else if (TextUtils.isEmpty(i70Var.f401387e)) {
                m2.e("MicroMsg.BigBallContactAssemblerImpl", "[-] cmdMC.CustomizedInfo.ExternalInfo is null, user:%s", username);
            } else {
                try {
                    m2.j("MicroMsg.BigBallContactAssemblerImpl", "chatbot config: %s", uc4Var.W.f401387e);
                    JSONObject jSONObject2 = new JSONObject(uc4Var.W.f401387e);
                    bw.j jVar = (bw.j) ((bw.g1) bv4.n0.c(bw.g1.class));
                    jVar.getClass();
                    kotlin.jvm.internal.o.g(username, "username");
                    dw.a aVarSa = jVar.sa();
                    aVarSa.getClass();
                    dw.d dVar = new dw.d(aVarSa, username, null);
                    ContentValues contentValues = dVar.f216548b;
                    contentValues.put("menu", jSONObject2.toString());
                    try {
                        jSONObject = jSONObject2.getJSONObject("profile_info");
                    } catch (Throwable th6) {
                        m2.n("MicroMsg.BigBallContactAssemblerImpl", th6, "[-] exception thrown.", new Object[0]);
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        try {
                            jSONArray = jSONObject.getJSONArray("profile_info_detail");
                        } catch (Throwable th7) {
                            m2.n("MicroMsg.BigBallContactAssemblerImpl", th7, "[-] exception thrown.", new Object[0]);
                        }
                        if (jSONArray != null) {
                            contentValues.put("profileInfoDetail", jSONArray.toString());
                        }
                        String strOptString = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_APPID);
                        if (strOptString != null) {
                            m2.j("MicroMsg.BigBallContactAssemblerImpl", "get appid { %s } for username:%s", strOptString, username);
                            contentValues.put("openIMId", strOptString);
                        }
                        String strOptString2 = jSONObject.optString("desc_id");
                        if (strOptString2 != null) {
                            m2.j("MicroMsg.BigBallContactAssemblerImpl", "get openIMDescId { %s } for username:%s", strOptString2, username);
                            contentValues.put("openIMDescId", strOptString2);
                        }
                        String strOptString3 = jSONObject.optString("custom_info");
                        if (strOptString3 != null) {
                            m2.j("MicroMsg.BigBallContactAssemblerImpl", "get openIMCustomInfo { %s } for username:%s", strOptString3, username);
                            contentValues.put("openIMCustomInfo", strOptString3);
                        }
                    }
                    Object objOpt = jSONObject2.opt("toolbar_flag");
                    if (objOpt != null) {
                        contentValues.put("toolbarFlag", Long.valueOf(x8.F1(objOpt.toString(), 0L)));
                    }
                    if (!dVar.a()) {
                        m2.e("MicroMsg.BigBallContactAssemblerImpl", "[-] fail to do actual update logic, username:%s", username);
                    }
                } catch (JSONException e16) {
                    m2.n("MicroMsg.BigBallContactAssemblerImpl", e16, "saveChatBotInfo error, user:%s", username);
                }
            }
        }
        return true;
    }

    public static void b(d3 d3Var) {
        if (d3Var == null || !bu0.z.g(d3Var.h1())) {
            return;
        }
        u2 u2Var = (u2) bv4.n0.c(u2.class);
        String strH1 = d3Var.h1();
        ((xt.o) u2Var).getClass();
        if (bu0.z.f(strH1)) {
            return;
        }
        p3 p3VarP = ((q3) n8.b().s()).p(d3Var.h1());
        vj.o oVarG1 = x2.Ka().g1(d3Var.h1());
        if (bu0.z.h(oVarG1.field_username) && p3VarP == null) {
            p3 p3Var = new p3(oVarG1.field_username);
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "Enterprise belong %s, userName: %s", oVarG1.G0(), oVarG1.field_username);
            String strG0 = oVarG1.G0();
            if (strG0 == null) {
                strG0 = "";
            }
            p3Var.W1(strG0);
            p3Var.i2();
            ((q3) n8.b().s()).I(p3Var);
        }
    }

    public static boolean c(String str) {
        if (x8.K0(str)) {
            return false;
        }
        Matcher matcher = com.tencent.mm.pluginsdk.ui.span.z.f180864o.matcher(str);
        return matcher.find() && x8.D0(str, matcher.group(0));
    }

    public static void d(uc4 uc4Var, String str, d3 d3Var, boolean z16) throws JSONException {
        JSONObject jSONObject;
        String strS = w1.s();
        if (strS == null || strS.equals(str)) {
            return;
        }
        vj.o oVarG1 = x2.Ka().g1(str);
        oVarG1.field_username = str;
        oVarG1.field_brandList = uc4Var.V;
        i70 i70Var = uc4Var.W;
        if (i70Var != null) {
            oVarG1.field_brandFlag = i70Var.f401386d;
            oVarG1.field_brandInfo = i70Var.f401388f;
            oVarG1.field_brandIconURL = i70Var.f401389g;
            if (z16) {
                if ("gh_f0a92aa7146c".equals(str) && !x8.K0(i70Var.f401387e)) {
                    m2.j("MicroMsg.BigBallContactAssemblerImpl", "is WXPAY_COLLECTION\uff0cuse wxpay menu data", null);
                    String string = i70Var.f401387e;
                    rg0.j1.i();
                    String str2 = (String) rg0.j1.u().d().m(y2.USERINFO_WX_PAY_REVEIVE_PLUGIN_MENU_STRING_SYNC, null);
                    if (!x8.K0(str2) && !x8.K0(string)) {
                        try {
                            jSONObject = new JSONObject(string);
                        } catch (Exception e16) {
                            m2.e("MicroMsg.BigBallContactAssemblerImpl", "create Json object from extInfo error. %s.", e16);
                            jSONObject = new JSONObject();
                        }
                        try {
                            jSONObject.put("MMBizMenu", str2);
                        } catch (JSONException e17) {
                            m2.e("MicroMsg.BigBallContactAssemblerImpl", "updateExtInfoAttrs MMBizMenu failed\uff1avalue(%s), exception : %s.", str2, e17);
                        }
                        string = jSONObject.toString();
                    }
                    i70Var.f401387e = string;
                }
                String str3 = i70Var.f401387e;
                oVarG1.field_extInfo = str3;
                m2.j("MicroMsg.BigBallContactAssemblerImpl", "update extInfo=%s", str3);
                oVarG1.field_attrSyncVersion = null;
                oVarG1.field_incrementUpdateTime = 0L;
                m2.j("MicroMsg.BigBallContactAssemblerImpl", "Reset biz(%s) Attribute syncVersion and incUpdateTime.", str);
            }
            if (!x8.K0(oVarG1.field_extInfo)) {
                oVarG1.K0(true);
            }
        }
        if (oVarG1.K0(false) != null && oVarG1.K0(false).i() == 3 && oVarG1.K0(false).d() != null && !x8.K0(oVarG1.G0())) {
            oVarG1.field_enterpriseFather = oVarG1.G0();
            String username = d3Var.h1();
            String enterpriseFather = oVarG1.field_enterpriseFather;
            kotlin.jvm.internal.o.g(username, "username");
            kotlin.jvm.internal.o.g(enterpriseFather, "enterpriseFather");
            mh0.g gVar = mh0.g.f304931a;
            mh0.a aVarF = gVar.f(username);
            gVar.j(username, new mh0.a(aVarF != null ? aVarF.f304920a : 0, aVarF != null ? aVarF.f304921b : 0, aVarF != null ? aVarF.f304922c : 0, aVarF != null ? aVarF.f304923d : 0, enterpriseFather));
        }
        if (!x2.Ka().replace(oVarG1)) {
            x2.Ka().insert(oVarG1);
        }
        d3Var.G2(oVarG1.field_type);
    }

    public static boolean e(d3 d3Var, v9 v9Var) {
        if (!x8.K0(v9Var.field_conDescription)) {
            d3Var.e3(v9Var.field_conDescription);
        }
        if (d3.u4(d3Var.h1()) || !d3Var.u2()) {
            return false;
        }
        if (!x8.K0(v9Var.field_conDescription)) {
            xc4 xc4Var = new xc4();
            xc4Var.f414205d = d3Var.h1();
            xc4Var.f414206e = v9Var.field_conDescription;
            ((lv0.b0) n8.b().x()).f(new s53.h0(54, xc4Var));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v32, types: [ti1.e$$a] */
    @Override // r53.b3
    public void R(final d3 d3Var, d3 d3Var2, uc4 uc4Var, byte[] bArr, boolean z16) throws JSONException {
        String string;
        LinkedList linkedList;
        boolean zE;
        rz0.a aVarG;
        ew ewVar;
        Object[] objArr;
        String[] strArrSplit;
        String str;
        v9 v9VarG0;
        rz0.a aVarG2;
        int length;
        String[] strArr;
        LinkedList linkedList2;
        String strH1 = d3Var.h1();
        String strQ0 = d3Var.Q0();
        if (d3Var2 != null) {
            String str2 = d3Var2.f248412s1;
            boolean z17 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = uc4Var.f411536x1;
            if (str3 == null) {
                str3 = "";
            }
            str2.equals(str3);
        }
        if (x8.M0(bArr)) {
            a(d3Var, uc4Var, true);
        } else if (d3.C3(d3Var.l1())) {
            d(uc4Var, strH1, d3Var, true);
        }
        int i16 = 0;
        boolean z18 = (d3Var2 == null || d3Var2.u2() || !d3Var.u2()) ? false : true;
        if (z18 && d3.u4(strH1)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(931, 22);
        }
        if (z18) {
            com.tencent.mm.plugin.profile.j1 j1Var = com.tencent.mm.plugin.profile.j1.f144791a;
            ArrayList arrayList = new ArrayList(j1Var.d(strH1));
            if (arrayList.isEmpty()) {
                arrayList = new ArrayList(j1Var.d(strQ0));
            }
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "assemble() user: %s, encryptUser: %s, remarkImagePathList: %s", strH1, strQ0, com.tencent.mm.contact.b.b(arrayList));
            GetNewContactEvent getNewContactEvent = new GetNewContactEvent();
            getNewContactEvent.f51752g.f213032a = d3Var.h1();
            getNewContactEvent.f51752g.f213033b = com.tencent.mm.contact.b.b(arrayList);
            getNewContactEvent.e();
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = d3Var.h1();
        dw4 dw4Var = uc4Var.f411541z1;
        objArr2[1] = dw4Var == null ? "" : Integer.valueOf(x8.q1(Integer.valueOf(dw4Var.f397710e.size())));
        objArr2[2] = Integer.valueOf(f364687d);
        m2.j("MicroMsg.BigBallContactAssemblerImpl", "username:%s PhoneNumList size:%s mergePhoneSw:%s", objArr2);
        if (f364687d == -1) {
            f364687d = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_mod_contact_merge_switch, 0);
        }
        if (f364687d == 1) {
            StringBuffer stringBuffer = new StringBuffer();
            dw4 dw4Var2 = uc4Var.f411541z1;
            if (dw4Var2 != null && (linkedList2 = dw4Var2.f397710e) != null) {
                Iterator it = linkedList2.iterator();
                while (it.hasNext()) {
                    String str4 = ((cw4) it.next()).f396837d;
                    if (str4 != null) {
                        stringBuffer.append(str4);
                        stringBuffer.append("\uff0c");
                    }
                }
            }
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "username:%s, phoneList %s", d3Var.h1(), stringBuffer.toString());
            if (d3Var2 != null) {
                str = d3Var2.f248423x1;
                strArrSplit = com.tencent.mm.contact.a.c(d3Var2, str);
            } else {
                strArrSplit = null;
                str = null;
            }
            if ((str == null || str.equals("")) && (v9VarG0 = ((x9) n8.b().C()).G0(strQ0)) != null && (str = v9VarG0.field_conPhone) != null) {
                strArrSplit = str.split(",");
            }
            Object[] objArr3 = new Object[2];
            objArr3[0] = d3Var.h1();
            boolean z19 = x8.f182599a;
            objArr3[1] = str != null ? str : "";
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "username:%s, oldPhoneList %s", objArr3);
            if (strArrSplit != null && strArrSplit.length > 0) {
                String string2 = stringBuffer.toString();
                String[] strArrSplit2 = string2 != null ? string2.split("\uff0c") : null;
                int length2 = strArrSplit.length;
                int i17 = 0;
                boolean z26 = false;
                boolean z27 = false;
                while (i17 < length2) {
                    String str5 = strArrSplit[i17];
                    if (strArrSplit2 == null || strArrSplit2.length <= 0) {
                        strArr = strArrSplit;
                    } else {
                        int length3 = strArrSplit2.length;
                        while (true) {
                            strArr = strArrSplit;
                            if (i16 >= length3) {
                                break;
                            }
                            if (x8.D0(str5, strArrSplit2[i16])) {
                                z27 = false;
                                break;
                            } else {
                                i16++;
                                strArrSplit = strArr;
                                z27 = true;
                            }
                        }
                        if (z27 && c(str5)) {
                            stringBuffer.append(str5);
                            stringBuffer.append("\uff0c");
                            z26 = true;
                        }
                    }
                    i17++;
                    strArrSplit = strArr;
                    i16 = 0;
                }
                if (z26) {
                    rd4 rd4Var = new rd4();
                    rd4Var.f408975d = d3Var.h1();
                    dw4 dw4Var3 = new dw4();
                    String string3 = stringBuffer.toString();
                    String[] strArrSplit3 = string3 != null ? string3.split("\uff0c") : null;
                    if (strArrSplit3 != null && strArrSplit3.length > 0) {
                        dw4Var3.f397709d = strArrSplit3.length;
                        dw4Var3.f397710e = new LinkedList();
                        for (String str6 : strArrSplit3) {
                            cw4 cw4Var = new cw4();
                            cw4Var.f396837d = str6;
                            dw4Var3.f397710e.add(cw4Var);
                        }
                        rd4Var.f408976e = dw4Var3;
                        ((lv0.b0) n8.b().x()).f(new s53.h0(60, rd4Var));
                    }
                }
                if (z18 && 15 == uc4Var.G && !x8.K0(d3Var.h1()) && (aVarG2 = nz0.k.aa().g(d3Var.h1())) != null) {
                    String string4 = stringBuffer.toString();
                    String[] strArrSplit4 = string4 != null ? string4.split("\uff0c") : null;
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    Object[] objArr4 = new Object[4];
                    objArr4[0] = d3Var.h1();
                    objArr4[1] = 3;
                    objArr4[2] = Integer.valueOf(!x8.K0(aVarG2.e()) ? 1 : 0);
                    if (strArrSplit4 == null) {
                        length = 0;
                    } else {
                        length = 5;
                        if (strArrSplit4.length < 5) {
                            length = strArrSplit4.length;
                        }
                    }
                    objArr4[3] = Integer.valueOf(length);
                    g0Var.c(12040, objArr4);
                }
            }
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "username:%s, phoneList %s", d3Var.h1(), stringBuffer.toString());
            string = stringBuffer.toString();
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            dw4 dw4Var4 = uc4Var.f411541z1;
            if (dw4Var4 != null && (linkedList = dw4Var4.f397710e) != null) {
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    String str7 = ((cw4) it5.next()).f396837d;
                    if (str7 != null) {
                        stringBuffer2.append(str7);
                        stringBuffer2.append("\uff0c");
                    }
                }
            }
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "username:%s, phoneList %s", d3Var.h1(), stringBuffer2.toString());
            string = stringBuffer2.toString();
        }
        if (string == null) {
            string = "";
        }
        m2.j("MicroMsg.BigBallContactAssemblerImpl", string, null);
        d3Var.b3(string);
        if (!d3.E4(strH1) && (ewVar = uc4Var.f411529u1) != null) {
            Map map = s1.f314448a;
            if (x8.K0(strH1)) {
                m2.e("MicroMsg.ChatroomMembersLogic", "[updateChatroomInviteer] username is null!", null);
            } else if (d3.E4(strH1)) {
                m2.e("MicroMsg.ChatroomMembersLogic", "[updateChatroomInviteer] username is not personal! :%s", strH1);
            } else {
                String strG = yy0.j1.g(ewVar.f398552g);
                if (!x8.K0(strG)) {
                    m2.j("MicroMsg.ChatroomMembersLogic", "[updateChatroomInviteer] chatroomId:%s size:%s", strG, Integer.valueOf(ewVar.f398550e.size()));
                    e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(strG);
                    if (e2VarG0 != null && ewVar.f398550e.size() > 0 && e2VarG0.J0().contains(((fw) ewVar.f398550e.get(0)).f399434d)) {
                        String str8 = ((fw) ewVar.f398550e.get(0)).f399434d;
                        mn.b bVarE0 = e2VarG0.E0(str8);
                        if (bVarE0 != null) {
                            m2.j("MicroMsg.ChatroomMembersLogic", "oldMember contains:%s displayName:%s", str8, bVarE0.f305930e);
                            bVarE0.f305932g = ((fw) ewVar.f398550e.get(0)).f399440m;
                            s1.L(e2VarG0);
                        } else {
                            m2.e("MicroMsg.ChatroomMembersLogic", "talker:%s oldMemberData is null!", str8);
                        }
                    } else if (e2VarG0 == null || ewVar.f398550e.size() <= 0) {
                        if (ewVar.f398550e.size() <= 0) {
                            objArr = null;
                            m2.e("MicroMsg.ChatroomMembersLogic", "[updateChatroomInviteer] memberData.ChatRoomMember.size() <= 0", null);
                        } else {
                            objArr = null;
                        }
                        if (e2VarG0 != null) {
                            m2.e("MicroMsg.ChatroomMembersLogic", "[updateChatroomInviteer] oldMember is null!", objArr);
                        }
                    } else {
                        ChatroomMemberInviteerUpdatedEvent chatroomMemberInviteerUpdatedEvent = new ChatroomMemberInviteerUpdatedEvent();
                        String str9 = ((fw) ewVar.f398550e.get(0)).f399434d;
                        g2 g2Var = chatroomMemberInviteerUpdatedEvent.f51388g;
                        g2Var.f212895a = str9;
                        g2Var.f212896b = ((fw) ewVar.f398550e.get(0)).f399440m;
                        ((com.tencent.mm.sdk.platformtools.u2) s1.f314450c).put(strG + "#" + g2Var.f212895a, g2Var.f212896b);
                        chatroomMemberInviteerUpdatedEvent.e();
                    }
                }
            }
        }
        v9 v9VarG02 = ((x9) n8.b().C()).G0(d3Var.h1());
        m2.j("MicroMsg.BigBallContactAssemblerImpl", "dealWithRemark(): stranger:%s, username: %s", v9VarG02, d3Var.h1());
        if (v9VarG02 == null || x8.K0(v9VarG02.field_encryptUsername)) {
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "try get stranger again", null);
            if (!x8.K0(strQ0)) {
                v9VarG02 = ((x9) n8.b().C()).G0(strQ0);
            }
        }
        if (x8.K0(d3Var.F0())) {
            if (v9VarG02 == null || x8.K0(v9VarG02.field_encryptUsername)) {
                zE = false;
            } else {
                m2.j("MicroMsg.BigBallContactAssemblerImpl", "mod stranger remark : " + v9VarG02.field_encryptUsername, null);
                d3Var.y1(v9VarG02.field_conRemark);
                d3Var.A1(yy0.k.a(v9VarG02.field_conRemark));
                d3Var.C1(yy0.k.b(v9VarG02.field_conRemark));
                zE = e(d3Var, v9VarG02);
            }
            int source = d3Var.getSource();
            if (source == 10 || source == 11 || source == 13) {
                if (x8.K0(uc4Var.f411538y0)) {
                    aVarG = !x8.K0(strQ0) ? nz0.k.aa().g(strQ0) : null;
                } else {
                    m2.j("MicroMsg.BigBallContactAssemblerImpl", "MobileHash[%s],MobileFullHash[%s]", uc4Var.f411538y0, uc4Var.f411513l1);
                    rz0.b bVarAa = nz0.k.aa();
                    String str10 = uc4Var.f411538y0;
                    String str11 = uc4Var.f411513l1;
                    rz0.a aVarH = bVarAa.h(str10);
                    aVarG = aVarH == null ? bVarAa.h(str11) : aVarH;
                }
                if (aVarG == null) {
                    m2.j("MicroMsg.BigBallContactAssemblerImpl", "dealWithRemark-> addr == null", null);
                } else {
                    Object[] objArr5 = new Object[3];
                    String strH = aVarG.h();
                    if (strH == null) {
                        strH = "";
                    }
                    objArr5[0] = strH;
                    String strI = aVarG.i();
                    objArr5[1] = strI != null ? strI : "";
                    objArr5[2] = Boolean.valueOf((aVarG.f350862q & 1) == 0);
                    m2.j("MicroMsg.BigBallContactAssemblerImpl", "remarkName RealName[%s], User[%s], needSetRemark[%s]", objArr5);
                }
                if (aVarG != null && !x8.K0(aVarG.h())) {
                    if ((aVarG.f350862q & 1) == 0) {
                        m2.j("MicroMsg.BigBallContactAssemblerImpl", "remarkName RealName[%s], User[%s], remarkChange[%s]", aVarG.h(), aVarG.i(), Boolean.valueOf(zE));
                        aVarG.f350853h = d3Var.h1();
                        aVarG.f350860o = 2;
                        aVarG.f350862q |= 1;
                        if (!zE) {
                            d3Var.y1(aVarG.h());
                            d3Var.A1(yy0.k.a(aVarG.h()));
                            d3Var.C1(yy0.k.b(aVarG.h()));
                            zE = true;
                        }
                        if (d3Var.u2()) {
                            m2.j("MicroMsg.BigBallContactAssemblerImpl", "updateAddrUp RealName[%s], User[%s], remarkChange[%s]", aVarG.h(), aVarG.i(), Boolean.valueOf(zE));
                            nz0.k.aa().i(aVarG.e(), aVarG);
                        }
                    }
                }
            }
        } else {
            m2.j("MicroMsg.BigBallContactAssemblerImpl", "remark is set", null);
            if (v9VarG02 != null && !x8.K0(d3Var.f248410r1) && !d3Var.f248410r1.equals(v9VarG02.field_conDescription)) {
                e(d3Var, v9VarG02);
            }
            zE = false;
        }
        m2.j("MicroMsg.BigBallContactAssemblerImpl", "username:%s needModContact %s encryptUser:%s isNewAddContact:%s", d3Var.h1(), Boolean.valueOf(zE), strQ0, Boolean.valueOf(z18));
        if (zE) {
            b2.a0(d3Var);
        }
        v9 v9VarG03 = ((x9) n8.b().C()).G0(d3Var.Q0());
        String str12 = v9VarG03 != null ? v9VarG03.field_contactLabels : null;
        if (x8.K0(str12) && (v9VarG03 = ((x9) n8.b().C()).G0(d3Var.h1())) != null) {
            str12 = v9VarG03.field_contactLabels;
        }
        if (!x8.K0(str12)) {
            lz2.b bVarA = lz2.a.a();
            String strH12 = d3Var.h1();
            kz2.b bVar = (kz2.b) bVarA;
            synchronized (bVar) {
                m2.j("MicroMsg.Label.ContactLabelManagerImpl", "cpan[saveStrangerLabel] user:%s labels:%s", strH12 + "", str12 + "");
                if (x8.K0(str12)) {
                    m2.s("MicroMsg.Label.ContactLabelManagerImpl", "cpan[saveStrangerLabel] labels is null.", null);
                } else {
                    ArrayList arrayList2 = (ArrayList) bVar.f(str12);
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        m2.s("MicroMsg.Label.ContactLabelManagerImpl", "cpan[saveStrangerLabel] labelList is null.", null);
                    } else {
                        bVar.f294652a = strH12;
                        bVar.f294653b = arrayList2;
                        int size = arrayList2.size();
                        bVar.f294654c = new ArrayList();
                        for (int i18 = 0; i18 < size; i18++) {
                            h3 h3VarJ1 = kz2.r.aa().J1((String) arrayList2.get(i18));
                            if (h3VarJ1 != null && h3VarJ1.field_isTemporary) {
                                bVar.f294654c.add((String) arrayList2.get(i18));
                            }
                        }
                        com.tencent.mm.modelbase.s1 s1VarE = n8.e();
                        com.tencent.mm.modelbase.u0 u0Var = bVar.f294655d;
                        s1VarE.a(g61.c.CTRL_INDEX, u0Var);
                        n8.e().a(638, u0Var);
                        ArrayList arrayList3 = bVar.f294654c;
                        if (arrayList3 == null || arrayList3.isEmpty()) {
                            bVar.l(strH12, arrayList2);
                            bVar.k();
                        } else {
                            m2.j("MicroMsg.Label.ContactLabelManagerImpl", "cpan[saveStrangerLabel]addList:%s", bVar.f294654c.toString());
                            n8.e().g(new nz2.a(bVar.f294654c));
                        }
                    }
                }
            }
            v9VarG03.field_contactLabels = "";
            ((x9) n8.b().C()).replace(v9VarG03);
        }
        if (z18 && d3Var.getSource() == 15) {
            ?? r16 = new Object() { // from class: ti1.e$$a
                public final Object a(Object obj) {
                    v9 v9Var = (v9) obj;
                    if (v9Var != null) {
                        String str13 = v9Var.field_conPhone;
                        d3 d3Var3 = d3Var;
                        String strH13 = d3Var3.h1();
                        Object[] objArr6 = new Object[4];
                        objArr6[0] = d3Var3.h1();
                        objArr6[1] = d3Var3.Q0();
                        objArr6[2] = str13;
                        objArr6[3] = m2.k() ? v9Var.toJSON() : "";
                        m2.j("MicroMsg.BigBallContactAssemblerImpl", "dealStrangerPhone() called uctname:%s uctename:%s stranger conPhone:%s %s", objArr6);
                        if (!TextUtils.isEmpty(str13)) {
                            String[] strArrB = com.tencent.mm.contact.a.b(d3Var3);
                            List<String> listX0 = strArrB != null ? ph5.z.x0(strArrB) : new ArrayList();
                            rz0.a aVarG3 = nz0.k.aa().g(d3Var3.h1());
                            String strF = aVarG3 != null ? aVarG3.f() : "";
                            if (strF != null) {
                                strF = strF.replace(" ", "");
                            }
                            m2.j("MicroMsg.BigBallContactAssemblerImpl", "dealStrangerPhone() attrMobile:%s, conPhone:%s", strF, str13);
                            if (!str13.equals(strF) && !listX0.contains(str13)) {
                                listX0.add(str13);
                                rd4 rd4Var2 = new rd4();
                                rd4Var2.f408975d = d3Var3.h1();
                                dw4 dw4Var5 = new dw4();
                                dw4Var5.f397710e = new LinkedList();
                                ArrayList arrayList4 = new ArrayList();
                                for (String str14 : listX0) {
                                    if (e.c(str14)) {
                                        cw4 cw4Var2 = new cw4();
                                        cw4Var2.f396837d = str14;
                                        dw4Var5.f397710e.add(cw4Var2);
                                        arrayList4.add(str14);
                                    }
                                }
                                dw4Var5.f397709d = arrayList4.size();
                                rd4Var2.f408976e = dw4Var5;
                                ((lv0.b0) n8.b().x()).f(new s53.h0(60, rd4Var2));
                                if (((int) d3Var3.f61774x2) > 0 && d3Var3.u2()) {
                                    String strA = com.tencent.mm.contact.a.a(arrayList4);
                                    m2.j("MicroMsg.BigBallContactAssemblerImpl", "[dealModPhoneNumberList] username:%s %s", strH13, strA);
                                    d3Var3.b3(strA);
                                    com.tencent.mm.contact.a.d(d3Var3);
                                }
                            }
                            return Boolean.TRUE;
                        }
                    }
                    return Boolean.FALSE;
                }
            };
            v9 v9VarG04 = ((x9) n8.b().C()).G0(d3Var.h1());
            if (((Boolean) r16.a(v9VarG04)).booleanValue()) {
                return;
            }
            String strQ02 = d3Var.Q0();
            if (v9VarG04 == null || x8.K0(v9VarG04.field_encryptUsername)) {
                m2.j("MicroMsg.BigBallContactAssemblerImpl", "try get stranger again", null);
                if (x8.K0(strQ02)) {
                    return;
                }
                r16.a(((x9) n8.b().C()).G0(strQ02));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x0b38  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x0b46  */
    /* JADX WARN: Removed duplicated region for block: B:787:0x0b48  */
    /* JADX WARN: Removed duplicated region for block: B:793:0x0b65  */
    /* JADX WARN: Removed duplicated region for block: B:794:0x0b67  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x0b6a  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x036b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.lang.Object[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3, types: [bu0.d2, com.tencent.mm.modelbase.u0, java.lang.Object[], java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    @Override // r53.b3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void X(com.tencent.mm.storage.d3 r37, com.tencent.mm.storage.d3 r38, wq4.uc4 r39, byte[] r40, boolean r41) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3000
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ti1.e.X(com.tencent.mm.storage.d3, com.tencent.mm.storage.d3, wq4.uc4, byte[], boolean):void");
    }

    @Override // r53.b3
    public void j0(d3 d3Var, j80 j80Var) {
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.BigBallContactAssemblerImpl", "onsceneEnd errType:%d,errCode:%d,errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var.getType() == 681 && i16 == 0 && i17 == 0) {
            if (!rg0.j1.b().f345558p) {
                m2.s("MicroMsg.BigBallContactAssemblerImpl", "initialize notify is not done.", null);
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).p(new f(this, n1Var));
        }
    }
}
