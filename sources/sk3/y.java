package sk3;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.remittance.model.t1;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import iw1.e0;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Map;
import nt0.ac;
import nt0.g9;
import nt0.w1;
import r53.i3;
import sn0.g0;
import wq4.b4;
import yy0.j1;

/* loaded from: classes10.dex */
public class y implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) throws NumberFormatException, UnsupportedEncodingException {
        String strH;
        yk3.c cVarX0;
        yk3.a aVarX0;
        long j16;
        rk3.p pVarDa = rk3.p.da();
        pVarDa.getClass();
        m2.j("MicroMsg.SubCoreRemittance", "hy: received AddMsg", null);
        b4 b4Var = p0Var.f66635a;
        if (b4Var == null) {
            m2.e("MicroMsg.SubCoreRemittance", "recieve a null msg", null);
            return;
        }
        String strG = j1.g(b4Var.f395287h);
        if (x8.K0(strG)) {
            m2.e("MicroMsg.SubCoreRemittance", "msg illegal,content is null", null);
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC == null) {
            m2.e("MicroMsg.SubCoreRemittance", "Resolve msg error", null);
            return;
        }
        String str = (String) mapC.get(".sysmsg.paymsg.PayMsgType");
        boolean zContains = false;
        if (String.valueOf(15).equals(str)) {
            String strDecode = URLDecoder.decode((String) mapC.get(".sysmsg.paymsg.appmsgcontent"));
            if (TextUtils.isEmpty(strDecode)) {
                m2.e("MicroMsg.SubCoreRemittance", "appmsgcontent is null", null);
                return;
            }
            Map mapC2 = da.c(strDecode, "msg", null);
            if (mapC2 == null) {
                m2.e("MicroMsg.SubCoreRemittance", "Resolve appmsgcontent error", null);
                return;
            }
            String str2 = (String) mapC2.get(".msg.appmsg.wcpayinfo.transferid");
            if (x8.K0(str2)) {
                m2.e("MicroMsg.SubCoreRemittance", "paymsgid is null", null);
                return;
            }
            String str3 = (String) mapC.get(".sysmsg.paymsg.msgsvrid");
            if (x8.K0(str3)) {
                m2.e("MicroMsg.SubCoreRemittance", "remittance msgSvrId is illegal", null);
                j16 = 0;
            } else {
                j16 = Long.parseLong(str3);
                if (j16 <= 0) {
                    m2.e("MicroMsg.SubCoreRemittance", "remittance msgSvrId is illegal", null);
                }
            }
            t1 t1VarGa = pVarDa.ga();
            synchronized (t1VarGa.f147714a) {
                if (!x8.K0(str2)) {
                    zContains = ((ArrayList) t1VarGa.b()).contains(str2);
                }
            }
            if (zContains) {
                pVarDa.Ca(str2, j16);
                m2.e("MicroMsg.SubCoreRemittance", "it is a duplicate msg", null);
                return;
            }
            String str4 = (String) mapC.get(".sysmsg.paymsg.tousername");
            if (x8.K0(strDecode) || x8.K0(str4)) {
                m2.e("MicroMsg.SubCoreRemittance", "onRecieveMsg get a illegal msg,which content or toUserName is null", null);
                return;
            }
            pVarDa.ga().c(str2, strDecode, str4, (String) mapC.get("msg.appmsg.wcpayinfo.receiver_username"));
            if (j16 > 0) {
                pVarDa.Ca(str2, j16);
                return;
            }
            return;
        }
        if (String.valueOf(22).equals(str)) {
            String str5 = (String) mapC.get(".sysmsg.paymsg.tousername");
            String str6 = (String) mapC.get(".sysmsg.paymsg.fromusername");
            try {
                String strDecode2 = URLDecoder.decode((String) mapC.get(".sysmsg.paymsg.appmsgcontent"), rv.f32703b);
                if (x8.K0(strDecode2)) {
                    m2.e("MicroMsg.SubCoreRemittance", "appmsgcontent is null", null);
                    return;
                }
                Map mapC3 = da.c(strDecode2, "msg", null);
                if (mapC3 == null) {
                    m2.e("MicroMsg.SubCoreRemittance", "Resolve appmsgcontent error", null);
                    return;
                }
                String str7 = (String) mapC3.get(".msg.appmsg.wcpayinfo.transferid");
                int iO = x8.O((String) mapC3.get(".msg.appmsg.wcpayinfo.paysubtype"), -1);
                String str8 = (String) mapC3.get(".msg.appmsg.wcpayinfo.receiver_name");
                m2.j("MicroMsg.SubCoreRemittance", "receive delay transfer newxml, fromusername: %s, tousername: %s, transferId: %s, paysubtype: %d", str6, str5, str7, Integer.valueOf(iO));
                try {
                    aVarX0 = rk3.p.da().fa().x0(str7);
                } catch (Exception e16) {
                    m2.n("MicroMsg.SubCoreRemittance", e16, "", new Object[0]);
                    aVarX0 = null;
                }
                if (aVarX0 == null) {
                    m2.j("MicroMsg.SubCoreRemittance", "empty record", null);
                    return;
                }
                i8 i8VarCh = g0.ch("talker-ignore", aVarX0.field_msgId);
                if (i8VarCh == null || i8VarCh.getMsgId() <= 0) {
                    m2.j("MicroMsg.SubCoreRemittance", "has delete msg", null);
                    rk3.p.da().fa().delete(aVarX0, new String[0]);
                    return;
                }
                m2.j("MicroMsg.SubCoreRemittance", "update msg: %s", Long.valueOf(i8VarCh.getMsgId()));
                i8VarCh.g1(strDecode2);
                ((u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(i8VarCh.getMsgId(), i8VarCh, true);
                yk3.c cVarX02 = pVarDa.ma().x0(str7);
                if (cVarX02 != null) {
                    cVarX02.field_receiveStatus = iO;
                    pVarDa.ma().replace(cVarX02);
                } else if (!i8VarCh.V0().equals(w1.s())) {
                    yk3.c cVar = new yk3.c();
                    cVar.field_locaMsgId = i8VarCh.getMsgId();
                    cVar.field_transferId = str7;
                    cVar.field_receiveStatus = iO;
                    cVar.field_isSend = false;
                    cVar.field_talker = i8VarCh.V0();
                    cVar.field_receiverName = str8;
                    cVar.field_receiveTime = i8VarCh.getCreateTime();
                    pVarDa.ma().replace(cVar);
                }
                pVarDa.Ba(i8VarCh.V0(), i8VarCh, null);
                return;
            } catch (UnsupportedEncodingException e17) {
                m2.n("MicroMsg.SubCoreRemittance", e17, "", new Object[0]);
                return;
            }
        }
        if (String.valueOf(25).equals(str)) {
            m2.j("MicroMsg.SubCoreRemittance", "parse transfer outtime msg", null);
            String str9 = (String) mapC.get(".sysmsg.paymsg.transferid");
            if (str9 == null) {
                str9 = "";
            }
            String str10 = (String) mapC.get(".sysmsg.paymsg.fromusername");
            if (str10 == null) {
                str10 = "";
            }
            yk3.c cVarG0 = pVarDa.ma().G0(str9);
            if (cVarG0 != null) {
                int i16 = cVarG0.field_receiveStatus;
                if (i16 == -1 || i16 == 1 || i16 == 21 || i16 == 7 || i16 == 27 || i16 == 0 || i16 == 20) {
                    cVarG0.field_receiveStatus = 2;
                    pVarDa.ma().replace(cVarG0);
                    pVarDa.Ba(str10, null, cVarG0);
                    i8 i8VarCh2 = g0.ch(cVarG0.field_talker, cVarG0.field_locaMsgId);
                    if (i8VarCh2 == null || i8VarCh2.getMsgId() <= 0 || (i8VarCh2.F & 4) == 4 || i8VarCh2.getType() == 10000 || i8VarCh2.getType() == 268445456) {
                        m2.j("MicroMsg.SubCoreRemittance", " msg is delete or revoked", null);
                        return;
                    }
                    String str11 = (String) mapC.get(".sysmsg.paymsg.content");
                    if (str11 == null) {
                        str11 = "";
                    }
                    if (x8.K0(str11)) {
                        return;
                    }
                    i8 i8Var = new i8();
                    i8Var.p1(0);
                    i8Var.G1(str10);
                    i8Var.g1(str11);
                    i8Var.h1(g9.m(str10, b4Var.f395291o));
                    i8Var.setType(10000);
                    ((u1) ((i3) rg0.j1.s(i3.class))).Ka().Ka(i8Var);
                    return;
                }
                return;
            }
            return;
        }
        if (String.valueOf(33).equals(str)) {
            int iO2 = x8.O((String) mapC.get(".sysmsg.paymsg.opentransferbankcard"), 0);
            r2 r2VarD = rg0.j1.u().d();
            r2VarD.x(y2.USERINFO_WALLET_BANK_REMIT_OPEN_INT_SYNC, Integer.valueOf(iO2));
            y2 y2Var = y2.USERINFO_WALLET_BANK_REMIT_HAS_SHOWN_RED_DOT_INT_SYNC;
            int iIntValue = ((Integer) r2VarD.m(y2Var, 0)).intValue();
            m2.j("MicroMsg.SubCoreRemittance", "receive open bank remit: %s, %s", Integer.valueOf(iO2), Integer.valueOf(iIntValue));
            if (iIntValue == 0) {
                ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_BANK_REMIT_STRING_SYNC, true);
                r2VarD.x(y2Var, 1);
                rg0.j1.u().d().x(y2.USERINFO_PAY_OR_RECV_HAS_SHOW_RED_DOT_BOOLEAN_SYNC, Boolean.FALSE);
                return;
            }
            return;
        }
        if (!String.valueOf(45).equals(str)) {
            if (String.valueOf(46).equals(str)) {
                String str12 = (String) mapC.get(".sysmsg.paymsg.pos_id");
                if (str12 == null) {
                    str12 = "";
                }
                String str13 = (String) mapC.get(".sysmsg.paymsg.version");
                if (str13 == null) {
                    str13 = "";
                }
                String str14 = (String) mapC.get(".sysmsg.paymsg.url");
                if (str14 == null) {
                    str14 = "";
                }
                String str15 = (String) mapC.get(".sysmsg.paymsg.md5");
                if (str15 == null) {
                    str15 = "";
                }
                m2.j("MicroMsg.SubCoreRemittance", "parse voice update msg\uff0cpos_id\uff1a%s,version \uff1a%s, resourceUrl:%s, md5:%s", str12, str13, str14, str15);
                if (x8.K0(str12) || x8.K0(str13)) {
                    m2.j("MicroMsg.SubCoreRemittance", "pos_id is null || version is null", null);
                    return;
                }
                if (x8.D0(str12, "0")) {
                    com.tencent.mm.plugin.collect.model.voice.m.d();
                    strH = com.tencent.mm.plugin.collect.model.voice.m.h("0-1");
                } else {
                    com.tencent.mm.plugin.collect.model.voice.m.d();
                    strH = com.tencent.mm.plugin.collect.model.voice.m.h(str12);
                }
                if (x8.K0(strH)) {
                    m2.j("MicroMsg.SubCoreRemittance", "need insert new config", null);
                    com.tencent.mm.plugin.collect.model.voice.m.d();
                    com.tencent.mm.plugin.collect.model.voice.m.c(str12, str14, str13, str15);
                    return;
                }
                double d16 = Double.parseDouble(str13);
                double d17 = Double.parseDouble(strH);
                m2.j("MicroMsg.SubCoreRemittance", "voice resource file - version\uff1a %s \uff0cversionLocal:%s", str13, strH);
                if (d16 <= d17) {
                    m2.j("MicroMsg.SubCoreRemittance", "version < versionLocal,do not update voice resource", null);
                    return;
                } else {
                    if (x8.K0(str14)) {
                        m2.j("MicroMsg.SubCoreRemittance", "resourceUrl is null", null);
                        return;
                    }
                    m2.j("MicroMsg.SubCoreRemittance", "need update voice resource config", null);
                    com.tencent.mm.plugin.collect.model.voice.m.d();
                    com.tencent.mm.plugin.collect.model.voice.m.c(str12, str14, str13, str15);
                    return;
                }
            }
            return;
        }
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_remittance_remind_msg_switch, 1) == 0) {
            m2.j("MicroMsg.SubCoreRemittance", "needOpenSwitch is close ", null);
            return;
        }
        String str16 = (String) mapC.get(".sysmsg.paymsg.transferid");
        if (str16 == null) {
            str16 = "";
        }
        String str17 = (String) mapC.get(".sysmsg.paymsg.fromusername");
        if (str17 == null) {
            str17 = "";
        }
        String str18 = (String) mapC.get(".sysmsg.paymsg.content");
        if (str18 == null) {
            str18 = "";
        }
        String str19 = (String) mapC.get(".sysmsg.paymsg.transfer_msg_type");
        if (str19 == null) {
            str19 = "";
        }
        int iO3 = x8.O((String) mapC.get(".sysmsg.paymsg.trans_status"), 0);
        long jU = x8.U((String) mapC.get(".sysmsg.paymsg.trans_timestamp"), 0L);
        m2.j("MicroMsg.SubCoreRemittance", "parse transfer remind receive msg\uff1atransferid\uff1a%s,msgType \uff1a%s status:%s", str16, str19, Integer.valueOf(iO3));
        if (iO3 > 0 && (cVarX0 = pVarDa.ma().x0(str16)) != null) {
            if (iO3 == 2001) {
                cVarX0.field_receiveStatus = 3;
                if (jU < 10000000000L) {
                    jU *= 1000;
                }
                cVarX0.field_receiveTime = jU;
            } else if (iO3 == 2002) {
                cVarX0.field_receiveStatus = 4;
            }
            pVarDa.ma().replace(cVarX0);
        }
        yk3.c cVarG02 = pVarDa.ma().G0(str16);
        if (cVarG02 == null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20467, "transfer_to_change", "dont show message", "", "", "", "", 2, str16, str19);
            m2.j("MicroMsg.SubCoreRemittance", "remittanceRecord is null, dont insert remind msg", null);
            return;
        }
        i8 i8VarCh3 = g0.ch(cVarG02.field_talker, cVarG02.field_locaMsgId);
        if (i8VarCh3 == null || i8VarCh3.getMsgId() <= 0 || (i8VarCh3.F & 4) == 4 || i8VarCh3.getType() == 10000 || i8VarCh3.getType() == 268445456) {
            m2.j("MicroMsg.SubCoreRemittance", " msg has delete\uff0cdont insert remind msg", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20467, "transfer_to_change", "dont show message", "", "", "", "", 2, str16, str19);
            return;
        }
        m2.j("MicroMsg.SubCoreRemittance", "insert new remind msg", null);
        i8 i8Var2 = new i8();
        i8Var2.p1(0);
        i8Var2.G1(str17);
        i8Var2.g1(str18);
        i8Var2.h1(g9.m(str17, b4Var.f395291o));
        i8Var2.setType(10000);
        ((u1) ((i3) rg0.j1.s(i3.class))).Ka().Ka(i8Var2);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20467, "transfer_to_change", "show message", "", "", "", "", 1, str16, str19);
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
        rk3.p.da().getClass();
    }
}
