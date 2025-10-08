package k13;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.plugin.luckymoney.model.r2;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.wcdb.core.Table;
import java.net.URLDecoder;
import java.util.Map;
import nt0.ac;
import pb0.a3;
import rd5.t0;
import rf4.k1;
import yy0.j1;

/* loaded from: classes10.dex */
public class b0 implements ac {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // nt0.ac
    public void D0(p0 p0Var) throws NumberFormatException {
        String str;
        i8 i8VarCh;
        i8 i8VarCh2;
        j13.m mVarMa = j13.m.ma();
        mVarMa.getClass();
        Map mapC = da.c(j1.g(p0Var.f66635a.f395287h), "sysmsg", null);
        if (mapC == null) {
            m2.e("MicroMsg.SubCoreLuckyMoney", "[onRecieveMsgOfPayMsgListener] Resolve msg error", null);
            return;
        }
        String str2 = (String) mapC.get(".sysmsg.paymsg.PayMsgType");
        m2.j("MicroMsg.SubCoreLuckyMoney", " [onRecieveMsgOfPayMsgListener] sender\uff1aget new xml from server, payMsgType : %s", str2);
        if (!String.valueOf(14).equals(str2)) {
            if (String.valueOf(47).equals(str2)) {
                String str3 = (String) mapC.get(".sysmsg.paymsg.OrderId");
                boolean z16 = x8.f182599a;
                str = str3 != null ? str3 : "";
                k1 k1VarX0 = ((a3) n0.c(a3.class)).Ba().x0(str);
                if (k1VarX0 == null) {
                    m2.s("MicroMsg.SubCoreLuckyMoney", "can't find sendid: %s", str);
                    return;
                }
                k1VarX0.field_hbStatus = 5;
                ((a3) n0.c(a3.class)).Ba().replace(k1VarX0);
                mVarMa.Ia(k1VarX0.field_sender);
                return;
            }
            return;
        }
        String strDecode = URLDecoder.decode((String) mapC.get(".sysmsg.paymsg.appmsgcontent"));
        if (TextUtils.isEmpty(strDecode)) {
            m2.e("MicroMsg.SubCoreLuckyMoney", "msgxml illegal", null);
            return;
        }
        Map mapC2 = da.c(strDecode, "msg", null);
        if (mapC2 == null) {
            m2.e("MicroMsg.SubCoreLuckyMoney", "Resolve appmsgxml error", null);
            return;
        }
        String str4 = (String) mapC2.get(".msg.appmsg.wcpayinfo.paymsgid");
        if (x8.K0(str4)) {
            m2.e("MicroMsg.SubCoreLuckyMoney", "paymsgid is null", null);
            return;
        }
        String str5 = (String) mapC.get(".sysmsg.paymsg.tousername");
        if (x8.K0(strDecode) || x8.K0(str5)) {
            m2.e("MicroMsg.SubCoreLuckyMoney", "onRecieveMsg get a illegal msg,which content or toUserName is null", null);
            return;
        }
        String str6 = (String) mapC.get(".sysmsg.paymsg.msgsvrid");
        long j16 = 0;
        if (x8.K0(str6)) {
            m2.e("MicroMsg.SubCoreLuckyMoney", "luckymoney msgSvrId is illegal", null);
        } else {
            long j17 = Long.parseLong(str6);
            if (j17 <= 0) {
                m2.e("MicroMsg.SubCoreLuckyMoney", "luckymoney msgSvrId is illegal", null);
            }
            j16 = j17;
        }
        m2.j("MicroMsg.SubCoreLuckyMoney", "[onRecieveMsgOfPayMsgListener] paymsgid : %s", str4);
        if (mVarMa.ya().a(str4)) {
            m2.j("MicroMsg.SubCoreLuckyMoney", "[onRecieveMsgOfPayMsgListener] need insert newxml msg for luckymoney", null);
            if (!z4.C(strDecode, str5, 1)) {
                m2.e("MicroMsg.SubCoreLuckyMoney", "[onRecieveMsgOfPayMsgListener] LuckyMoneyUtil.sendLocalMsg fail!", null);
                mVarMa.ya().b(str4);
                g0.INSTANCE.c(31063, str4, 1, 3);
                return;
            } else {
                k1 k1VarX02 = ((a3) n0.c(a3.class)).Ba().x0(str4);
                if (k1VarX02 == null || (i8VarCh2 = sn0.g0.ch("talker-ignore", k1VarX02.field_msgLocalId)) == null) {
                    return;
                }
                i8VarCh2.v1(j16);
                sn0.g0.U0.s(i8VarCh2.V0(), i8VarCh2.getMsgId(), i8VarCh2);
                return;
            }
        }
        m2.j("MicroMsg.SubCoreLuckyMoney", "[onRecieveMsgOfPayMsgListener] has insert a local msg for luckymoney, do check coverinfo update", null);
        if (((r2) ((i13.f) n0.c(i13.f.class))).sa()) {
            m2.j("MicroMsg.SubCoreLuckyMoney", "[doSaveFullCoverInfoDetail] pay_msg_id\uff1a%s", str4);
            String str7 = (String) mapC2.get(".msg.appmsg.wcpayinfo.coverinfo");
            str = str7 != null ? str7 : "";
            if (((r2) ((i13.f) n0.c(i13.f.class))).da(str) == null) {
                m2.e("MicroMsg.SubCoreLuckyMoney", "[doSaveFullCoverInfoDetail] coverInfoBase64 is not available", null);
            } else {
                try {
                    Table table = t13.d.f360233a;
                    if (((da5.v) t13.d.f360233a.getFirstObject(da5.k.f209667c.eq(str4))) == null) {
                        da5.v vVar = new da5.v();
                        vVar.f209744a = str4;
                        vVar.f209745b = str;
                        ((t0) t0.f344539d).g(new j13.l(mVarMa, vVar));
                    } else {
                        m2.e("MicroMsg.SubCoreLuckyMoney", "[doSaveFullCoverInfoDetail] save data failed\uff1a haved existed", null);
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.SubCoreLuckyMoney", "[doSaveFullCoverInfoDetail] db action failed \uff1a %s ", e16.getMessage());
                }
            }
        }
        k1 k1VarX03 = ((a3) n0.c(a3.class)).Ba().x0(str4);
        if (k1VarX03 == null || (i8VarCh = sn0.g0.ch("talker-ignore", k1VarX03.field_msgLocalId)) == null) {
            return;
        }
        i8VarCh.v1(j16);
        sn0.g0.U0.s(i8VarCh.V0(), i8VarCh.getMsgId(), i8VarCh);
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
        j13.m.ma().getClass();
    }
}
