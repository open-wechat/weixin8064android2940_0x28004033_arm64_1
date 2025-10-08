package fj1;

import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.LinkedList;
import java.util.Set;
import nt0.b2;
import nt0.h7;
import nt0.n8;
import nt0.s9;
import nt0.w1;
import r53.i3;
import rg0.j1;
import tq4.lf;

@cv4.b(dependencies = {u1.class})
/* loaded from: classes7.dex */
public class s0 extends bv4.w {

    /* renamed from: d */
    public final com.tencent.mm.app.e0 f229682d = new com.tencent.mm.app.e0();

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        String str;
        super.onAccountInitialized(context);
        n8 n8VarD = n8.d();
        boolean z16 = j1.b().f345548f.f345561a;
        n8VarD.getClass();
        if (z16) {
            m2.j("MicroMsg.MMCore", "[doAccountPostReset] updated is true", null);
            nt0.e eVar = n8VarD.f314347a;
            ((o3) eVar.r()).k("readerapp");
            eVar.q().w(256, Boolean.TRUE);
            m2.j("MicroMsg.MMCore", "[doAccountPostReset] begin to updated HardCodeUpdate", null);
            Set set = b2.f314095a;
            LinkedList<d3> linkedList = new LinkedList();
            o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
            o3VarFa.getClass();
            StringBuilder sb6 = new StringBuilder("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact  where (type & 1!=0) and type & 32=0   AND ");
            ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
            sb6.append(o3.f183661m);
            sb6.append(" AND ");
            sb6.append(o3.f183660l);
            u2 u2Var = d3.F2;
            sb6.append(" order by case when verifyFlag & 8 != 0 then 0 else 1 end , showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ");
            Cursor cursorA = ((xu4.a0) o3VarFa.f183662d).a(sb6.toString(), null, 0);
            if (cursorA.getCount() == 0) {
                cursorA.close();
            } else {
                cursorA.moveToFirst();
                do {
                    d3 d3Var = new d3();
                    d3Var.convertFrom(cursorA);
                    linkedList.add(d3Var);
                } while (cursorA.moveToNext());
                cursorA.close();
                linkedList.size();
            }
            m2.j("MicroMsg.HardCodeUpdateTask", "[updateHelperIndexFor50] size:%s", Integer.valueOf(linkedList.size()));
            for (d3 d3Var2 : linkedList) {
                if (d3Var2 != null && ((int) d3Var2.f61774x2) != 0 && d3Var2.c1() == 32) {
                    d3Var2.Y1(d3Var2.h2());
                    ((o3) n8.b().r()).o0(d3Var2.h1(), d3Var2);
                }
            }
            for (String str2 : b2.f314110p) {
                d3 d3VarN = ((o3) eVar.r()).n(str2, true);
                if (d3VarN != null && (((int) d3VarN.f61774x2) != 0 || d3VarN.u2())) {
                    d3VarN.V2();
                    ((o3) eVar.r()).o0(str2, d3VarN);
                }
            }
            o3 o3Var = (o3) eVar.r();
            o3Var.getClass();
            u2 u2Var2 = d3.F2;
            Cursor cursorA2 = ((xu4.a0) o3Var.f183662d).a("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact  where " + o3.f183661m + " and verifyFlag & 8 !=0 ", null, 0);
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(cursorA2 == null ? 0 : cursorA2.getCount());
            m2.j("MicroMsg.HardCodeUpdateTask", "[unstarAllBizContactFor50] size:%s", objArr);
            if (cursorA2.moveToFirst()) {
                do {
                    d3 d3Var3 = new d3();
                    d3Var3.convertFrom(cursorA2);
                    d3Var3.setType(d3Var3.getType() & (-65));
                    ((o3) eVar.r()).o0(d3Var3.h1(), d3Var3);
                } while (cursorA2.moveToNext());
            }
            cursorA2.close();
            s9.I("ver" + lf.f366626g);
            h7 h7Var = new h7();
            if (z16) {
                h7.a(((u1) ((i3) j1.s(i3.class))).fa().n("filehelper", true));
                String strS = w1.s();
                if (!x8.K0(strS)) {
                    d3 d3VarN2 = ((u1) ((i3) j1.s(i3.class))).fa().n(strS, true);
                    if (((int) d3VarN2.f61774x2) == 0) {
                        d3VarN2.c2(strS);
                        d3VarN2.Q2();
                        ((u1) ((i3) j1.s(i3.class))).fa().h0(d3VarN2);
                    } else if (!d3VarN2.u2()) {
                        d3VarN2.Q2();
                        ((u1) ((i3) j1.s(i3.class))).fa().o0(strS, d3VarN2);
                    }
                }
                h7Var.b(z16, "qqmail", false);
                h7Var.b(z16, "floatbottle", false);
                h7Var.b(z16, "shakeapp", false);
                h7Var.b(z16, "lbsapp", false);
                h7Var.b(z16, "medianote", false);
                h7Var.b(z16, "newsapp", true);
                ((u1) ((i3) j1.s(i3.class))).ga().k("blogapp");
                ((u1) ((i3) j1.s(i3.class))).Ka().R0("blogapp");
                ((u1) ((i3) j1.s(i3.class))).fa().k("blogapp");
                h7Var.b(z16, "facebookapp", true);
                h7Var.b(z16, "qqfriend", false);
                h7Var.b(z16, "masssendapp", true);
                h7Var.b(z16, "feedsapp", true);
                ((u1) ((i3) j1.s(i3.class))).ga().k("tmessage");
                ((u1) ((i3) j1.s(i3.class))).fa().k("tmessage");
                d3 d3VarN3 = ((u1) ((i3) j1.s(i3.class))).fa().n("voip", true);
                d3 d3VarN4 = ((u1) ((i3) j1.s(i3.class))).fa().n("voipapp", true);
                if (d3VarN4 == null) {
                    d3VarN4 = new d3();
                }
                if (d3VarN3 != null && ((int) d3VarN3.f61774x2) != 0) {
                    ((u1) ((i3) j1.s(i3.class))).fa().k("voip");
                }
                if (((int) d3VarN4.f61774x2) == 0) {
                    d3VarN4.c2("voipapp");
                    d3VarN4.Q2();
                    h7.c(d3VarN4);
                    d3VarN4.W2(4);
                    d3VarN4.V2();
                    ((u1) ((i3) j1.s(i3.class))).fa().i0(d3VarN4);
                } else if (z16) {
                    d3VarN4.V2();
                    ((u1) ((i3) j1.s(i3.class))).fa().o0("voipapp", d3VarN4);
                }
                d3 d3VarN5 = ((u1) ((i3) j1.s(i3.class))).fa().n("officialaccounts", true);
                if (d3VarN5 == null) {
                    d3VarN5 = new d3();
                }
                m2.j("MicroMsg.HardCodeHelper", "hardcodeOfficialAccounts:update[%B], contactID[%d]", Boolean.valueOf(z16), Integer.valueOf((int) d3VarN5.f61774x2));
                if (((int) d3VarN5.f61774x2) == 0) {
                    d3VarN5.c2("officialaccounts");
                    d3VarN5.s3();
                    h7.c(d3VarN5);
                    d3VarN5.W2(3);
                    ((u1) ((i3) j1.s(i3.class))).fa().i0(d3VarN5);
                } else if (z16) {
                    m2.j("MicroMsg.HardCodeHelper", "do update hardcode official accounts", null);
                    d3VarN5.s3();
                    ((u1) ((i3) j1.s(i3.class))).fa().o0("officialaccounts", d3VarN5);
                }
                d3 d3VarN6 = ((u1) ((i3) j1.s(i3.class))).fa().n("service_officialaccounts", true);
                if (d3VarN6 == null) {
                    d3VarN6 = new d3();
                }
                m2.j("MicroMsg.HardCodeHelper", "hardcodeOfficialAccounts:update[%B], contactID[%d]", Boolean.valueOf(z16), Integer.valueOf((int) d3VarN6.f61774x2));
                if (((int) d3VarN6.f61774x2) == 0) {
                    d3VarN6.c2("service_officialaccounts");
                    d3VarN6.s3();
                    h7.c(d3VarN6);
                    d3VarN6.W2(3);
                    ((u1) ((i3) j1.s(i3.class))).fa().i0(d3VarN6);
                } else if (z16) {
                    m2.j("MicroMsg.HardCodeHelper", "do update hardcode official accounts", null);
                    d3VarN6.s3();
                    ((u1) ((i3) j1.s(i3.class))).fa().o0("service_officialaccounts", d3VarN6);
                }
                d3 d3VarN7 = ((u1) ((i3) j1.s(i3.class))).fa().n("voipaudio", true);
                d3 d3VarN8 = ((u1) ((i3) j1.s(i3.class))).fa().n("voicevoipapp", true);
                if (d3VarN8 == null) {
                    d3VarN8 = new d3();
                }
                if (d3VarN7 != null && ((int) d3VarN7.f61774x2) != 0) {
                    ((u1) ((i3) j1.s(i3.class))).fa().k("voipaudio");
                }
                if (((int) d3VarN8.f61774x2) == 0) {
                    d3VarN8.c2("voicevoipapp");
                    d3VarN8.Q2();
                    h7.c(d3VarN8);
                    d3VarN8.W2(4);
                    d3VarN8.V2();
                    ((u1) ((i3) j1.s(i3.class))).fa().i0(d3VarN8);
                } else if (z16) {
                    d3VarN8.V2();
                    ((u1) ((i3) j1.s(i3.class))).fa().o0("voicevoipapp", d3VarN8);
                }
                h7Var.b(z16, "voiceinputapp", false);
                h7Var.b(z16, "linkedinplugin", false);
                d3 d3VarN9 = ((u1) ((i3) j1.s(i3.class))).fa().n("notifymessage", true);
                if (d3VarN9 == null) {
                    d3VarN9 = new d3();
                }
                m2.j("MicroMsg.HardCodeHelper", "hardcodeOfficialAccounts:update[%B], contactID[%d]", Boolean.valueOf(z16), Integer.valueOf((int) d3VarN9.f61774x2));
                if (((int) d3VarN9.f61774x2) == 0) {
                    d3VarN9.c2("notifymessage");
                    d3VarN9.s3();
                    h7.c(d3VarN9);
                    d3VarN9.W2(3);
                    ((u1) ((i3) j1.s(i3.class))).fa().i0(d3VarN9);
                    str = "do update hardcode official accounts";
                } else {
                    str = "do update hardcode official accounts";
                    if (z16) {
                        m2.j("MicroMsg.HardCodeHelper", str, null);
                        d3VarN9.s3();
                        ((u1) ((i3) j1.s(i3.class))).fa().o0("notifymessage", d3VarN9);
                    }
                }
                d3 d3VarN10 = ((u1) ((i3) j1.s(i3.class))).fa().n("appbrandcustomerservicemsg", true);
                if (d3VarN10 == null) {
                    d3VarN10 = new d3();
                }
                m2.j("MicroMsg.HardCodeHelper", "hardcodeAppBrandServiceMessage:update[%B], contactID[%d]", Boolean.valueOf(z16), Integer.valueOf((int) d3VarN10.f61774x2));
                if (((int) d3VarN10.f61774x2) == 0) {
                    d3VarN10.c2("appbrandcustomerservicemsg");
                    d3VarN10.s3();
                    h7.c(d3VarN10);
                    d3VarN10.l3(0);
                    d3VarN10.W2(3);
                    ((u1) ((i3) j1.s(i3.class))).fa().i0(d3VarN10);
                } else if (z16) {
                    m2.j("MicroMsg.HardCodeHelper", "do update app brand service message accunt", null);
                    d3VarN10.s3();
                    ((u1) ((i3) j1.s(i3.class))).fa().o0("appbrandcustomerservicemsg", d3VarN10);
                }
                d3 d3VarN11 = ((u1) ((i3) j1.s(i3.class))).fa().n("appbrand_notify_message", true);
                if (d3VarN11 == null) {
                    d3VarN11 = new d3();
                }
                m2.j("MicroMsg.HardCodeHelper", "hardcodeAppBrandNotifyMessage:update[%B], contactID[%d]", Boolean.valueOf(z16), Integer.valueOf((int) d3VarN11.f61774x2));
                if (((int) d3VarN11.f61774x2) == 0) {
                    d3VarN11.c2("appbrand_notify_message");
                    d3VarN11.s3();
                    h7.c(d3VarN11);
                    d3VarN11.W2(3);
                    ((u1) ((i3) j1.s(i3.class))).fa().i0(d3VarN11);
                } else if (z16) {
                    m2.j("MicroMsg.HardCodeHelper", "do update app brand service message accunt", null);
                    d3VarN11.s3();
                    ((u1) ((i3) j1.s(i3.class))).fa().o0("appbrand_notify_message", d3VarN11);
                }
                h7Var.b(z16, "downloaderapp", true);
                d3 d3VarN12 = ((u1) ((i3) j1.s(i3.class))).fa().n("BrandEcsTemplateMsg@fakeuser", true);
                if (d3VarN12 == null) {
                    d3VarN12 = new d3();
                }
                m2.j("MicroMsg.HardCodeHelper", "hardcodeBrandECSMessageHelper:update[%B], contactID[%d]", Boolean.valueOf(z16), Integer.valueOf((int) d3VarN12.f61774x2));
                if (((int) d3VarN12.f61774x2) == 0) {
                    d3VarN12.c2("BrandEcsTemplateMsg@fakeuser");
                    d3VarN12.s3();
                    h7.c(d3VarN12);
                    d3VarN12.W2(3);
                    ((u1) ((i3) j1.s(i3.class))).fa().i0(d3VarN12);
                } else if (z16) {
                    m2.j("MicroMsg.HardCodeHelper", str, null);
                    d3VarN12.s3();
                    ((u1) ((i3) j1.s(i3.class))).fa().o0("BrandEcsTemplateMsg@fakeuser", d3VarN12);
                }
                d3 d3VarN13 = ((u1) ((i3) j1.s(i3.class))).fa().n("opencustomerservicemsg", true);
                if (d3VarN13 == null) {
                    d3VarN13 = new d3();
                }
                m2.j("MicroMsg.HardCodeHelper", "hardcodeOpenImKefuService:update[%B], contactID[%d]", Boolean.valueOf(z16), Integer.valueOf((int) d3VarN13.f61774x2));
                if (((int) d3VarN13.f61774x2) == 0) {
                    d3VarN13.c2("opencustomerservicemsg");
                    d3VarN13.s3();
                    h7.c(d3VarN13);
                    d3VarN13.W2(3);
                    ((u1) ((i3) j1.s(i3.class))).fa().i0(d3VarN13);
                } else if (z16) {
                    m2.j("MicroMsg.HardCodeHelper", "do update openImKefuService accunt", null);
                    d3VarN13.s3();
                    ((u1) ((i3) j1.s(i3.class))).fa().o0("opencustomerservicemsg", d3VarN13);
                }
                if (z16) {
                    ((u1) ((i3) j1.s(i3.class))).ga().k("Weixin");
                    ((u1) ((i3) j1.s(i3.class))).fa().k("Weixin");
                }
            }
        } else {
            h7.a(((u1) ((i3) j1.s(i3.class))).fa().n("filehelper", true));
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_media_fade_switch, 1);
        ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.d0.clicfg_media_fade_thumb_scale, 0.75f);
        iw1.e0 e0Var2 = (iw1.e0) bv4.n0.c(iw1.e0.class);
        iw1.d0 d0Var = iw1.d0.clicfg_media_fade_image_preview_scale;
        float fMa = ((oy1.e) e0Var2).ma(d0Var, 0.4f);
        float fMa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(d0Var, 0.4f);
        s9.f314455c = iSa;
        s9.f314456d = fMa;
        s9.f314457e = fMa2;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        n8.d();
        j1.i().f345520h.x(new r0(this, context));
    }
}
