package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import java.util.HashMap;
import wq4.gb5;
import wq4.hb5;

/* loaded from: classes9.dex */
public class ud implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb5 f69868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RegAffiliateAccountUI f69869e;

    public ud(RegAffiliateAccountUI regAffiliateAccountUI, gb5 gb5Var) {
        this.f69869e = regAffiliateAccountUI;
        this.f69868d = gb5Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        RegAffiliateAccountUI regAffiliateAccountUI = this.f69869e;
        regAffiliateAccountUI.f69249o.dismiss();
        if (i16 == 0 && i17 == 0) {
            hb5 hb5Var = (hb5) oVar.f66621b.f66604a;
            int i18 = regAffiliateAccountUI.f69250p;
            if (i18 == 0 || i18 == 1) {
                nt0.wb wbVar = nt0.wb.f314525c;
                wbVar.b(nt0.w1.s(), hb5Var.f400715d);
                wbVar.h(nt0.w1.s(), nt0.w1.r());
                HashMap map = new HashMap();
                map.put("login_weixin_username", hb5Var.f400715d);
                map.put("login_user_name", hb5Var.f400715d);
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                String strF = com.tencent.mm.modelavatar.b1.da().f(hb5Var.f400715d, false, false);
                com.tencent.mm.vfs.w6.x(vj0.b.j() + "temp.avatar", strF);
                map.put("last_avatar_path", strF);
                map.put("last_logout_no_pwd_ticket", hb5Var.f400716e);
                map.put("last_login_nick_name", this.f69868d.f399756d);
                map.put("last_login_uin", new rj.v(hb5Var.f400717f).toString());
                wbVar.h(hb5Var.f400715d, map);
            }
            Intent intent = new Intent();
            intent.putExtra("SWITCH_TO_USERNAME", hb5Var.f400715d);
            intent.putExtra("Contact_Finder_Buffer", yy0.j1.e(hb5Var.f400718g, new byte[0]));
            regAffiliateAccountUI.setResult(-1, intent);
            regAffiliateAccountUI.finish();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23530, regAffiliateAccountUI.f69252r, vn.w0.k(), 0, 3, 1006, 10602, null, Integer.valueOf(regAffiliateAccountUI.f69250p));
        } else {
            tl.a aVarB = tl.a.b(str);
            if (aVarB != null) {
                aVarB.c(regAffiliateAccountUI.getContext(), null, null);
            }
        }
        return 0;
    }
}
