package dy2;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OfflineUpdateCardListEvent;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.r1;
import com.tencent.tav.coremedia.TimeUtil;
import dl.dm;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import mq4.p;
import nt0.g9;
import pd3.l;
import r53.i3;
import rg0.j1;
import v55.c1;
import v55.y;
import wq4.hl3;
import wq4.p96;
import wq4.tg5;

/* loaded from: classes4.dex */
public abstract class h {
    public static String a(long j16) {
        return r1.i("" + j16, "100", 2, RoundingMode.HALF_UP).toString();
    }

    public static String b(long j16) {
        return new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS).format(new Date(j16 * 1000));
    }

    public static int c(int i16) {
        if (i16 == 1) {
            return R.raw.honey_pay_father_card_icon;
        }
        if (i16 == 2) {
            return R.raw.honey_pay_mother_card_icon;
        }
        if (i16 == 3) {
            return R.raw.honey_pay_child_card_icon;
        }
        if (i16 == 4) {
            return R.raw.honey_pay_relatives_card_icon;
        }
        return -1;
    }

    public static int d(int i16) {
        return !oj.C() ? R.raw.honey_pay_input_logo : R.raw.honey_pay_input_logo_dm;
    }

    public static void e(int i16, String str) {
        WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
        walletGetUserInfoEvent.f52299g.f213374a = 8;
        walletGetUserInfoEvent.e();
        m2.j("MicroMsg.HoneyPayUtil", "trigger offline event", null);
        OfflineUpdateCardListEvent offlineUpdateCardListEvent = new OfflineUpdateCardListEvent();
        dm dmVar = offlineUpdateCardListEvent.f51904g;
        dmVar.f212611a = i16;
        dmVar.f212612b = str;
        offlineUpdateCardListEvent.e();
        if (i16 != 1 || x8.K0(str)) {
            return;
        }
        if (!l.k()) {
            m2.j("MicroMsg.WalletOfflineUtil", "setOfflineBindSerialForHoneyPayCard but offline is not create, ignore", null);
            return;
        }
        if (l.i()) {
            m2.j("MicroMsg.WalletOfflineUtil", "offline kinda enable, update default card in kinda", null);
            ((p) n0.c(p.class)).updateOfflinePayDefaultCard(str, "QMF");
        } else {
            if (l.f() == 2) {
                new nd3.b(str, "QMF", 0).j();
            } else {
                l.s(str);
            }
        }
    }

    public static void f(String str, String str2, String str3) {
        m2.j("MicroMsg.HoneyPayUtil", "insert sys msg: %s, %s", str, Boolean.valueOf(x8.K0(str2)));
        if (x8.K0(str2) || x8.K0(str)) {
            return;
        }
        String strJ = j(j(str2, str, -1), str3, -1);
        i8 i8Var = new i8();
        i8Var.p1(0);
        i8Var.G1(str);
        i8Var.C1(6);
        i8Var.g1(strJ);
        i8Var.h1(g9.m(str, System.currentTimeMillis() / 1000));
        i8Var.setType(10000);
        i8Var.i1(i8Var.F0() | 8);
        long jKa = ((u1) ((i3) j1.s(i3.class))).Ka().Ka(i8Var);
        m2.j("MicroMsg.HoneyPayUtil", "insert msgId: %s", Long.valueOf(jKa));
        if (jKa <= 0) {
            m2.s("MicroMsg.HoneyPayUtil", "insert sys msg fail!", null);
        }
    }

    public static boolean g() {
        int i16 = c1.f378898a.i(y.RepairerConfig_Pay_HoneyPayCross_Int, 0);
        m2.j("MicroMsg.HoneyPayUtil", "isOpenCrossSwitch: %s, %s", Boolean.TRUE, Integer.valueOf(i16));
        return i16 == 0 || i16 == 1;
    }

    public static void h(MMActivity mMActivity, tg5 tg5Var, String str, int i16, p96 p96Var) {
        LinkedList linkedList;
        if (tg5Var == null || (linkedList = tg5Var.f410744d) == null || linkedList.isEmpty()) {
            return;
        }
        g gVar = new g(mMActivity, tg5Var, str, p96Var, i16);
        if (x8.K0(tg5Var.f410745e)) {
            mMActivity.addIconOptionMenu(0, R.raw.icons_outlined_more, gVar);
        } else {
            mMActivity.addTextOptionMenu(0, tg5Var.f410745e, R.color.aaw, gVar);
        }
    }

    public static void i(MMActivity mMActivity, Bundle bundle, hl3 hl3Var, boolean z16) {
        RealnameGuideHelper realnameGuideHelper = new RealnameGuideHelper();
        realnameGuideHelper.d("" + hl3Var.f400881d, hl3Var.f400882e, hl3Var.f400883f, hl3Var.f400884g, hl3Var.f400885h, 0);
        if (bundle == null) {
            m2.s("MicroMsg.HoneyPayUtil", "bundle is null!", null);
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        bundle2.putString("realname_verify_process_jump_plugin", "honey_pay");
        realnameGuideHelper.b(mMActivity, bundle2, null, new d(z16), false);
        if (z16) {
            g0.INSTANCE.c(15191, 0, 0, 0, 0, 0, 0, 0, 1);
        } else {
            g0.INSTANCE.c(15191, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1);
        }
    }

    public static String j(String str, String str2, int i16) {
        if (i16 >= 0) {
            return str.replace("$" + str2 + "$", r1.K(r1.z(str2), i16));
        }
        return str.replace("$" + str2 + "$", r1.z(str2));
    }

    public static void k(String str, String str2, String str3, String str4) {
        m2.j("MicroMsg.HoneyPayUtil", "update msg: %s, %s", str, Boolean.valueOf(x8.K0(str2)));
        if (x8.K0(str2) || x8.K0(str)) {
            return;
        }
        String strJ = j(str2, str3, 6);
        if (!x8.K0(str4)) {
            strJ = j(strJ, str4, 6);
        }
        b bVar = new b();
        bVar.field_payMsgId = str;
        ((c) ((zx2.f) n0.c(zx2.f.class)).f447891d.a()).get(bVar, new String[0]);
        long j16 = bVar.field_msgId;
        if (j16 > 0) {
            m2.j("MicroMsg.HoneyPayUtil", "find msg: %s", Long.valueOf(j16));
            i8 i8VarCh = sn0.g0.ch("talker-ignore", bVar.field_msgId);
            if (i8VarCh.getMsgId() <= 0) {
                m2.s("MicroMsg.HoneyPayUtil", "can't find msg: %s, may be deleted", Long.valueOf(bVar.field_msgId));
            } else {
                i8VarCh.g1(strJ);
                ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarCh.getMsgId(), i8VarCh, true);
            }
        }
    }
}
