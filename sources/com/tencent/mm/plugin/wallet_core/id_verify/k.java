package com.tencent.mm.plugin.wallet_core.id_verify;

import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.plugin.wallet_core.id_verify.model.RealNameBundle;
import com.tencent.mm.plugin.wallet_core.model.BindCardOrder;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class k extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f169383c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(a aVar, MMActivity mMActivity, w95.b0 b0Var) {
        super(mMActivity, b0Var);
        this.f169383c = aVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        rf4.z0 z0Var = (rf4.z0) objArr[0];
        a aVar = this.f169383c;
        String string = aVar.f200444c.getString("key_real_name_token");
        String string2 = aVar.f200444c.getString("realname_verify_process_face_token");
        String string3 = aVar.f200444c.getString("key_realname_sessionid");
        boolean z16 = aVar.f200444c.getBoolean("key_marketing_switch_closed", false);
        RealNameBundle realNameBundle = (RealNameBundle) aVar.f200444c.getParcelable("realname_verify_process_bundle");
        if (z0Var == null || x8.K0(z0Var.f345194b)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RealNameVerifyProcess", "get pwd error", null);
        } else {
            boolean zContainsKey = aVar.f200444c.containsKey("kreq_token");
            w95.b0 b0Var = this.f390011b;
            if (zContainsKey) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "bindcard verify", null);
                b0Var.a(new if4.b(z0Var, aVar.f200444c.getInt("entry_scene", -1), string3, realNameBundle), true);
            } else {
                b0Var.a(new pf4.f(1, z0Var.f345194b, string, string2, aVar.f200444c.getInt("entry_scene", -1), string3, realNameBundle, z16), true);
            }
        }
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16 = n1Var instanceof pf4.f;
        w95.b0 b0Var = this.f390011b;
        MMActivity mMActivity = this.f390010a;
        a aVar = this.f169383c;
        if (z16) {
            if (i16 == 0 && i17 == 0) {
                pf4.f fVar = (pf4.f) n1Var;
                if (fVar.f326929g == 0) {
                    aVar.f200444c.putInt("realname_verify_process_ret", -1);
                }
                aVar.f200444c.putString("realname_verify_process_finish_title", fVar.f326926d);
                aVar.f200444c.putString("realname_verify_process_finish_desc", fVar.f326927e);
                aVar.f200444c.putString("realname_verify_process_finish_page", fVar.f326928f);
                aVar.f200444c.putInt("realname_verify_process_finish_err_jump", fVar.f326929g);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "real name reg succ ,update user info", null);
                ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().B();
                WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
                walletGetUserInfoEvent.f52299g.f213374a = 16;
                walletGetUserInfoEvent.f181874d = new i(this);
                walletGetUserInfoEvent.e();
                aVar.F(b0Var);
                if (aVar.f169296e == 2) {
                    aVar.f(mMActivity, aVar.f200444c);
                    return true;
                }
                aVar.o(mMActivity, 0, aVar.f200444c);
                return true;
            }
        } else {
            if (!(n1Var instanceof if4.b)) {
                return n1Var instanceof pf4.l;
            }
            if (i16 == 0 && i17 == 0) {
                if4.b bVar = (if4.b) n1Var;
                if (bVar.f269786h == 0) {
                    aVar.f200444c.putInt("realname_verify_process_ret", -1);
                }
                aVar.f200444c.putString("realname_verify_process_finish_title", bVar.f269783e);
                aVar.f200444c.putString("realname_verify_process_finish_desc", bVar.f269784f);
                aVar.f200444c.putString("realname_verify_process_finish_page", bVar.f269785g);
                aVar.f200444c.putInt("realname_verify_process_finish_err_jump", bVar.f269786h);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "bind card verify succ ,update user info", null);
                BindCardOrder bindCardOrder = bVar.f269782d;
                if (bindCardOrder != null) {
                    aVar.f200444c.putParcelable("key_bindcard_value_result", bindCardOrder);
                }
                ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().B();
                WalletGetUserInfoEvent walletGetUserInfoEvent2 = new WalletGetUserInfoEvent();
                walletGetUserInfoEvent2.f52299g.f213374a = 16;
                walletGetUserInfoEvent2.f181874d = new j(this);
                walletGetUserInfoEvent2.e();
                aVar.F(b0Var);
                if (aVar.f169296e == 2) {
                    aVar.f(mMActivity, aVar.f200444c);
                    return true;
                }
                aVar.o(mMActivity, 0, aVar.f200444c);
                return true;
            }
        }
        return false;
    }
}
