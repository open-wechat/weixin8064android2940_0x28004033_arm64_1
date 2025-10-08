package com.tencent.mm.plugin.wallet_core.id_verify;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.KindaBindCardEvent;
import com.tencent.mm.autogen.events.KindaBindCardVerifyPhoneEvent;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.plugin.wallet.api.JsApiRequestWCPayRealnameVerifyParameter;
import com.tencent.mm.plugin.wallet_core.ui.WalletBankcardIdUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletCardElementUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletCardImportUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletCheckPwdUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletPwdConfirmUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletSetPasswordUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletVerifyCodeUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import dl.ei;
import dl.fi;
import dl.k10;
import wq4.n75;

/* loaded from: classes10.dex */
public class a extends hf4.j {

    /* renamed from: e */
    public int f169296e;

    /* renamed from: f */
    public String f169297f = null;

    /* renamed from: g */
    public String f169298g = null;

    /* renamed from: h */
    public int f169299h = 0;

    /* renamed from: i */
    public int f169300i = -1;

    /* renamed from: j */
    public boolean f169301j = false;

    /* renamed from: k */
    public Intent f169302k = new Intent();

    /* renamed from: l */
    public String f169303l = null;

    /* renamed from: m */
    public boolean f169304m = false;

    /* renamed from: n */
    public r f169305n;

    /* renamed from: o */
    public final IListener f169306o;

    /* renamed from: p */
    public final IListener f169307p;

    public a() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f169306o = new IListener<KindaBindCardEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_core.id_verify.RealNameVerifyProcess$9
            {
                this.__eventId = 572563856;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "KindaBindCardEvent callback", null);
                if (kindaBindCardEvent == null) {
                    return false;
                }
                com.tencent.mm.wallet_core.model.i1.a();
                a aVar = this.f169185d;
                ei eiVar = kindaBindCardEvent.f51801g;
                if (eiVar != null) {
                    if (eiVar.f212703a) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "KindaBindCardEvent bindCard Succ", null);
                        Activity crossActivity = ((mq4.p) bv4.n0.c(mq4.p.class)).getCrossActivity();
                        if (crossActivity != null) {
                            Bundle bundle = aVar.f200444c;
                            bundle.putInt("realname_verify_process_ret", -1);
                            bundle.putString("realname_verify_process_finish_title", eiVar.f212709g);
                            bundle.putString("realname_verify_process_finish_desc", eiVar.f212710h);
                            bundle.putString("realname_verify_process_finish_page", eiVar.f212711i);
                            bundle.putInt("realname_verify_process_finish_err_jump", x8.D1(eiVar.f212712j, 0));
                            bundle.putInt("realname_verify_process_finish_passport_page_style", eiVar.f212714l);
                            bundle.putString("realname_verify_process_finish_confirm_btn_title", eiVar.f212715m);
                            bundle.putString("realname_verify_process_finish_confirm_btn_url", eiVar.f212716n);
                            bundle.putString("realname_verify_process_finish_cancel_btn_title", eiVar.f212717o);
                            bundle.putString("realname_verify_process_finish_bottom_wording", eiVar.f212718p);
                            bundle.putString("realname_verify_process_finish_bottom_url", eiVar.f212719q);
                            bundle.putString("realname_verify_process_finish_bottom_username", eiVar.f212720r);
                            aVar.B(crossActivity, WcPayRealnameVerifySuccessUI.class, aVar.f200444c);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "KindaBindCardEvent bindCard Cancel", null);
                        Activity crossActivity2 = ((mq4.p) bv4.n0.c(mq4.p.class)).getCrossActivity();
                        if (crossActivity2 != null) {
                            aVar.f(crossActivity2, aVar.f200444c);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "activity is null", null);
                        }
                    }
                }
                aVar.f169306o.dead();
                aVar.f169307p.dead();
                return true;
            }
        };
        this.f169307p = new IListener<KindaBindCardVerifyPhoneEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_core.id_verify.RealNameVerifyProcess$10
            {
                this.__eventId = 648959599;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "KindaBindCardVerifyPhoneEvent callback", null);
                fi fiVar = ((KindaBindCardVerifyPhoneEvent) iEvent).f51802g;
                if (fiVar == null) {
                    return false;
                }
                String str = fiVar.f212801a;
                a aVar = this.f169184d;
                aVar.f169303l = str;
                Context context = fiVar.f212802b;
                if (context == null) {
                    context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                }
                aVar.B((Activity) context, WcPayRealnameVerifyCodeUI.class, aVar.f200444c);
                return false;
            }
        };
    }

    @Override // hf4.j, hf4.b, com.tencent.mm.wallet_core.h
    public com.tencent.mm.wallet_core.h A(Activity activity, Bundle bundle) {
        a("start", activity, bundle);
        this.f169301j = false;
        this.f169302k = new Intent();
        if (this.f200444c == null) {
            this.f200444c = new Bundle();
        }
        B(activity, WcPayRealnameProxyUI.class, bundle);
        return this;
    }

    public final void H(final Activity activity, final Bundle bundle) {
        final int i16 = bundle.getInt("realname_verify_process_from_scene", 0);
        int i17 = bundle.getInt("realname_payScene", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "realName entrance scene: %s, payScene: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        pf4.o oVar = new pf4.o(i16, i17);
        oVar.f200547m = true;
        oVar.f200549o = activity;
        oVar.f200548n = false;
        oVar.j().s(new a65.a() { // from class: com.tencent.mm.plugin.wallet_core.id_verify.a$$a
            @Override // a65.a
            public final Object call(Object obj) {
                a aVar = this.f169308a;
                Activity activity2 = activity;
                Bundle bundle2 = bundle;
                int i18 = i16;
                com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
                aVar.getClass();
                if (ff4.h.g(fVar)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RealNameVerifyProcess", "cgi error", null);
                    aVar.B(activity2, WcPayRealnameVerifyMainUI.class, bundle2);
                } else {
                    n75 n75Var = (n75) fVar.f66523d;
                    int i19 = n75Var.f405462f;
                    if ((i19 == 2 || i19 == 3) && n75Var.f405463g != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "realnamerouter handle route info", null);
                        if (((n75) fVar.f66523d).f405463g.f402373d == 17 && com.tencent.mm.sdk.platformtools.a0.c()) {
                            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
                            if (com.tencent.mm.plugin.lite.w.a()) {
                                aVar.f(activity2, bundle2);
                            }
                            rd5.u0 u0Var = rd5.t0.f344539d;
                            d dVar = new d(aVar, activity2, fVar, bundle2);
                            rd5.t0 t0Var = (rd5.t0) u0Var;
                            t0Var.getClass();
                            t0Var.z(dVar, 100L, false);
                        } else if (i18 == 8) {
                            aVar.f169304m = true;
                            com.tencent.mm.plugin.wallet_core.utils.y1.c(activity2, ((n75) fVar.f66523d).f405463g, null);
                            aVar.f(activity2, bundle2);
                        } else {
                            aVar.f(activity2, bundle2);
                            rd5.u0 u0Var2 = rd5.t0.f344539d;
                            e eVar = new e(aVar, activity2, fVar);
                            rd5.t0 t0Var2 = (rd5.t0) u0Var2;
                            t0Var2.getClass();
                            t0Var2.z(eVar, 100L, false);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "normal", null);
                        aVar.B(activity2, WcPayRealnameVerifyMainUI.class, bundle2);
                    }
                }
                return null;
            }
        });
        if (bundle.containsKey("realname_verify_process_from_scene")) {
            bundle.remove("realname_verify_process_from_scene");
        }
    }

    public final boolean I() {
        JsApiRequestWCPayRealnameVerifyParameter jsApiRequestWCPayRealnameVerifyParameter = (JsApiRequestWCPayRealnameVerifyParameter) this.f200444c.getParcelable("JsApiRequestWCPayRealnameVerifyParameter");
        if (jsApiRequestWCPayRealnameVerifyParameter != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "tinyAppParameter: %s", jsApiRequestWCPayRealnameVerifyParameter.toString());
            return jsApiRequestWCPayRealnameVerifyParameter.f167528d.equals("verifySMS");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "tinyAppParameter is null", null);
        return false;
    }

    public final boolean J() {
        JsApiRequestWCPayRealnameVerifyParameter jsApiRequestWCPayRealnameVerifyParameter = (JsApiRequestWCPayRealnameVerifyParameter) this.f200444c.getParcelable("JsApiRequestWCPayRealnameVerifyParameter");
        if (jsApiRequestWCPayRealnameVerifyParameter != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "tinyAppParameter: %s", jsApiRequestWCPayRealnameVerifyParameter.toString());
            return jsApiRequestWCPayRealnameVerifyParameter.f167528d.equals("bindCardHomeUI");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "tinyAppParameter is null", null);
        return false;
    }

    public final void K(Context context, Bundle bundle) {
        if (context instanceof Activity) {
            if (((mq4.p) bv4.n0.c(mq4.p.class)).isUseCaseAlive("addPayCard")) {
                this.f169306o.alive();
                this.f169307p.alive();
                bundle.putInt("key_bind_scene", 12);
                bundle.putBoolean("key_need_bind_response", true);
                bundle.putString("notifyType", "WCPayRealnameVerifyLogic");
                ((mq4.p) bv4.n0.c(mq4.p.class)).notifyAddPaycardUsecase(bundle, "WCPayRealnameVerifyLogicPlatformCallback", new q(this));
                return;
            }
            Activity activity = (Activity) context;
            if (L(activity, bundle)) {
                return;
            }
            if (!((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w() || "rename".equals(this.f200444c.getString("key_realname_scene"))) {
                B(activity, WalletBankcardIdUI.class, bundle);
            } else {
                B(activity, WalletCheckPwdUI.class, bundle);
            }
        }
    }

    public final boolean L(Context context, Bundle bundle) {
        if (!com.tencent.mm.wallet_core.b.a().b()) {
            return false;
        }
        this.f169306o.alive();
        this.f169307p.alive();
        if (bundle != null) {
            com.tencent.mm.wallet_core.model.n1.d(6, bundle.getInt("key_bind_scene"));
            com.tencent.mm.wallet_core.model.i1.b(bundle.getInt("key_bind_scene"));
        } else {
            com.tencent.mm.wallet_core.model.n1.d(6, 0);
            com.tencent.mm.wallet_core.model.i1.b(0);
        }
        bundle.putInt("key_bind_scene", 10);
        if ("rename".equals(this.f200444c.getString("key_realname_scene"))) {
            bundle.putInt("reg_flag", 0);
        }
        ((mq4.p) bv4.n0.c(mq4.p.class)).startBindCardUseCase(context, bundle);
        return true;
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public void c(Activity activity, int i16) {
        a("back", activity, Integer.valueOf(i16));
        com.tencent.mm.wallet_core.model.i1.a();
        if ((activity instanceof SwitchRealnameVerifyModeUI) || (activity instanceof WcPayRealnameVerifyMainUI)) {
            if (i16 == 0) {
                f(activity, this.f200444c);
                return;
            }
            return;
        }
        if ((activity instanceof WalletRealNameVerifyUI) || (activity instanceof WalletBankcardIdUI)) {
            if (this.f169300i != 0) {
                f(activity, this.f200444c);
                return;
            }
            return;
        }
        if (activity instanceof WalletCheckPwdUI) {
            f(activity, this.f200444c);
            return;
        }
        if (activity instanceof WalletPwdConfirmUI) {
            d(activity, WalletSetPasswordUI.class, null, i16);
            return;
        }
        if (activity instanceof WcPayRealnameVerifySuccessUI) {
            d(activity, WcPayRealnameVerifyIdInputUI.class, null, i16);
            return;
        }
        if (!(activity instanceof WcPayRealnameVerifyCodeUI)) {
            if (activity instanceof WcPayRealnameVerifyBindcardEntranceUI) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "back from WcPayRealnameVerifyBindcardEntranceUI", null);
                if (J()) {
                    f(activity, this.f200444c);
                    return;
                } else {
                    d(activity, WcPayRealnameVerifyIdInputUI.class, null, i16);
                    return;
                }
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "back from verifyCodeUI", null);
        if (I()) {
            f(activity, this.f200444c);
        } else if (!(!x8.K0(this.f169303l))) {
            d(activity, WcPayRealnameVerifyBindcardEntranceUI.class, null, i16);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "is kinda bindcard verify phone scene\uff0cfinish activity", null);
            m(activity);
        }
    }

    @Override // hf4.j, com.tencent.mm.wallet_core.h
    public String e() {
        return "realname_verify_process";
    }

    @Override // hf4.j, com.tencent.mm.wallet_core.h
    public void f(Activity activity, Bundle bundle) {
        a("end", activity, bundle);
        com.tencent.mm.wallet_core.model.i1.a();
        if (bundle == null) {
            bundle = this.f200444c;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (this.f169296e == 1) {
            n();
            if (bundle2.getBoolean("intent_bind_end", false)) {
                this.f169299h = -1;
            } else {
                this.f169299h = 0;
            }
        } else if (bundle2.containsKey("realname_verify_process_ret")) {
            this.f169299h = bundle2.getInt("realname_verify_process_ret", -1);
        } else {
            this.f169299h = 0;
        }
        if (bundle2.containsKey("intent_bind_end")) {
            bundle2.remove("intent_bind_end");
        }
        if (bundle2.containsKey("key_is_bind_reg_process")) {
            bundle2.remove("key_is_bind_reg_process");
        }
        bundle2.putInt("realname_verify_process_ret", this.f169299h);
        Intent intent = new Intent();
        intent.putExtras(bundle2);
        if (this.f169299h == -1) {
            co.a.makeText(activity, activity.getString(R.string.hs7), 0).show();
        }
        WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
        int i16 = this.f169299h;
        k10 k10Var = walletGetUserInfoEvent.f52299g;
        if (i16 == -1) {
            k10Var.f213374a = 17;
        } else if (i16 == 0) {
            k10Var.f213374a = 18;
        } else {
            k10Var.f213374a = 0;
        }
        h hVar = new h(this, walletGetUserInfoEvent, intent, activity, bundle2);
        walletGetUserInfoEvent.f181874d = hVar;
        hVar.run();
    }

    @Override // hf4.j, hf4.b, com.tencent.mm.wallet_core.h
    public void o(Activity activity, int i16, Bundle bundle) {
        Object[] objArr;
        boolean zEquals;
        boolean zEquals2;
        Bundle bundle2 = bundle;
        a("forward", activity, "actionCode:" + i16, bundle2);
        int i17 = this.f200444c.getInt("real_name_verify_mode", this.f169296e);
        if (this.f169296e != i17) {
            this.f169296e = i17;
        }
        if (activity instanceof WcPayRealnameProxyUI) {
            if (bundle2 == null) {
                bundle2 = this.f200444c;
            }
            if (bundle2 != null) {
                this.f169296e = bundle2.getInt("real_name_verify_mode", 0);
            } else {
                this.f169296e = 0;
            }
            this.f169300i = this.f169296e;
            bundle2.putBoolean("key_is_realname_verify_process", true);
            this.f169297f = bundle2.getString("realname_verify_process_jump_plugin", "");
            this.f169298g = bundle2.getString("realname_verify_process_jump_activity", "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "mAllowIdVerify is  mAllowIdVerify: %s,mPluginName %s, mActivityName %s ", Boolean.valueOf(bundle2.getInt("realname_verify_process_allow_idverify", 0) == 1), this.f169297f, this.f169298g);
            int i18 = this.f169296e;
            if (i18 == 0) {
                com.tencent.mm.wallet_core.model.i1.b(10);
                B(activity, SwitchRealnameVerifyModeUI.class, bundle2);
                return;
            }
            if (i18 == 1) {
                bundle2.putBoolean("key_need_bind_response", true);
                if (L(activity, bundle2)) {
                    return;
                }
                com.tencent.mm.wallet_core.model.i1.b(10);
                super.A(activity, bundle2);
                return;
            }
            if (i18 == 2) {
                B(activity, WalletRealNameVerifyUI.class, bundle2);
                return;
            }
            if (i18 != 4) {
                return;
            }
            String string = this.f200444c.getString("key_realname_scene");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "realname scene: %s", string);
            if (I()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "direct go to verifySMS", null);
                JsApiRequestWCPayRealnameVerifyParameter jsApiRequestWCPayRealnameVerifyParameter = (JsApiRequestWCPayRealnameVerifyParameter) this.f200444c.getParcelable("JsApiRequestWCPayRealnameVerifyParameter");
                this.f200444c.putString("key_real_name_token", jsApiRequestWCPayRealnameVerifyParameter.f167529e);
                this.f200444c.putString("realname_verify_process_req_key", jsApiRequestWCPayRealnameVerifyParameter.f167529e);
                B(activity, WcPayRealnameVerifyCodeUI.class, bundle2);
                return;
            }
            JsApiRequestWCPayRealnameVerifyParameter jsApiRequestWCPayRealnameVerifyParameter2 = (JsApiRequestWCPayRealnameVerifyParameter) this.f200444c.getParcelable("JsApiRequestWCPayRealnameVerifyParameter");
            if (jsApiRequestWCPayRealnameVerifyParameter2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "tinyAppParameter: %s", jsApiRequestWCPayRealnameVerifyParameter2.toString());
                zEquals = jsApiRequestWCPayRealnameVerifyParameter2.f167528d.equals("home");
                objArr = null;
            } else {
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "tinyAppParameter is null", null);
                zEquals = false;
            }
            if (zEquals) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "direct go to realname home", objArr);
                H(activity, bundle2);
                return;
            }
            if (J()) {
                JsApiRequestWCPayRealnameVerifyParameter jsApiRequestWCPayRealnameVerifyParameter3 = (JsApiRequestWCPayRealnameVerifyParameter) this.f200444c.getParcelable("JsApiRequestWCPayRealnameVerifyParameter");
                bundle2.putString("usertoken", jsApiRequestWCPayRealnameVerifyParameter3.f167529e);
                bundle2.putBoolean("realname_is_minor_bindcard", true);
                bundle2.putBoolean("should_block_usecase_stop_when_add_card_success", true);
                String str = jsApiRequestWCPayRealnameVerifyParameter3.f167529e;
                bundle2.putString("key_real_name_token", str);
                bundle2.putString("realname_verify_process_req_key", str);
                B(activity, WcPayRealnameVerifyBindcardEntranceUI.class, bundle2);
                return;
            }
            JsApiRequestWCPayRealnameVerifyParameter jsApiRequestWCPayRealnameVerifyParameter4 = (JsApiRequestWCPayRealnameVerifyParameter) this.f200444c.getParcelable("JsApiRequestWCPayRealnameVerifyParameter");
            if (jsApiRequestWCPayRealnameVerifyParameter4 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "tinyAppParameter: %s", jsApiRequestWCPayRealnameVerifyParameter4.toString());
                zEquals2 = jsApiRequestWCPayRealnameVerifyParameter4.f167528d.equals("fillCardInfoUI");
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "tinyAppParameter is null", null);
                zEquals2 = false;
            }
            if (zEquals2) {
                bundle2.putString("usertoken", ((JsApiRequestWCPayRealnameVerifyParameter) this.f200444c.getParcelable("JsApiRequestWCPayRealnameVerifyParameter")).f167529e);
                bundle2.putBoolean("realname_is_minor_bindcard", true);
                bundle2.putBoolean("should_block_usecase_stop_when_add_card_success", true);
                K(activity, bundle2);
                return;
            }
            if ("rename".equals(string)) {
                B(activity, WcPayRealnameVerifyIdInputUI.class, bundle2);
                return;
            } else if (bundle2.getBoolean("directGotoInputUI")) {
                B(activity, WcPayRealnameVerifyIdInputUI.class, bundle2);
                return;
            } else {
                H(activity, bundle2);
                return;
            }
        }
        int i19 = this.f169296e;
        if (i19 == 2) {
            if (activity instanceof WalletRealNameVerifyUI) {
                B(activity, WalletSetPasswordUI.class, bundle2);
                return;
            }
            if (!(activity instanceof WalletSetPasswordUI)) {
                if (!(activity instanceof WalletPwdConfirmUI) && (activity instanceof SwitchRealnameVerifyModeUI)) {
                    B(activity, WalletRealNameVerifyUI.class, bundle2);
                    this.f169296e = 2;
                    return;
                }
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "Abtest need Sm2Encrypt 1", null);
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("isNeedSm2Encrypt", true);
            bundle2.putInt("Sm2EncryptType", 5);
            B(activity, WalletPwdConfirmUI.class, bundle2);
            return;
        }
        if (i19 == 1) {
            if (activity instanceof SwitchRealnameVerifyModeUI) {
                if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w()) {
                    B(activity, WalletCheckPwdUI.class, bundle2);
                    return;
                } else {
                    B(activity, WalletBankcardIdUI.class, bundle2);
                    return;
                }
            }
            if (activity instanceof WalletCheckPwdUI) {
                B(activity, WalletBankcardIdUI.class, bundle2);
                return;
            } else {
                super.o(activity, i16, bundle);
                return;
            }
        }
        if (i19 != 4) {
            if (!(activity instanceof WalletRealNameVerifyUI)) {
                super.o(activity, i16, bundle);
                return;
            } else {
                B(activity, WalletBankcardIdUI.class, bundle2);
                this.f169296e = 1;
                return;
            }
        }
        if (activity instanceof WcPayRealnameVerifyMainUI) {
            B(activity, WcPayRealnameVerifyIdInputUI.class, bundle2);
            return;
        }
        if (activity instanceof WcPayRealnameVerifyIdInputUI) {
            if (bundle2.getBoolean("realname_verify_process_need_bind_card", false)) {
                bundle2.putBoolean("should_block_usecase_stop_when_add_card_success", true);
                K(activity, bundle2);
                return;
            }
            boolean z16 = this.f200444c.getBoolean("realname_verify_process_show_bindcard_page", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "show bind page: %s", Boolean.valueOf(z16));
            if (!z16) {
                B(activity, WalletSetPasswordUI.class, bundle2);
                return;
            } else {
                bundle2.putBoolean("should_block_usecase_stop_when_add_card_success", true);
                B(activity, WcPayRealnameVerifyBindcardEntranceUI.class, bundle2);
                return;
            }
        }
        if (activity instanceof WcPayRealnameVerifyBindcardEntranceUI) {
            if (bundle2.getBoolean("realname_verify_process_do_bind", false)) {
                bundle2.putBoolean("should_block_usecase_stop_when_add_card_success", true);
                K(activity, bundle2);
                return;
            } else if (this.f200444c.getBoolean("realname_verify_process_verify_sms_without_bindcard", false)) {
                B(activity, WcPayRealnameVerifyCodeUI.class, bundle2);
                return;
            } else {
                B(activity, WalletSetPasswordUI.class, bundle2);
                return;
            }
        }
        if (activity instanceof WcPayRealnameVerifyCodeUI) {
            if (x8.K0(this.f169303l)) {
                B(activity, WalletSetPasswordUI.class, bundle2);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "notify bind card", null);
            this.f169303l = null;
            Bundle bundle3 = new Bundle();
            bundle3.putString("notifyType", "RealNameAfterVerifyPhoneSucc");
            ((mq4.p) bv4.n0.c(mq4.p.class)).notifyAddPaycardUsecase(bundle3, "", new c(this));
            return;
        }
        if (activity instanceof WalletSetPasswordUI) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "Abtest need Sm2Encrypt 2", null);
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("isNeedSm2Encrypt", true);
            bundle2.putInt("Sm2EncryptType", 5);
            B(activity, WalletPwdConfirmUI.class, bundle2);
            return;
        }
        if (activity instanceof WalletPwdConfirmUI) {
            B(activity, WcPayRealnameVerifySuccessUI.class, bundle2);
            return;
        }
        if (!(activity instanceof WalletVerifyCodeUI)) {
            super.o(activity, i16, bundle);
            return;
        }
        String string2 = this.f200444c.getString("key_resetpwd");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "resetpwd: %s", string2);
        if ("resetpwd".equals(string2)) {
            B(activity, WalletSetPasswordUI.class, bundle2);
        } else {
            super.o(activity, i16, bundle);
        }
    }

    @Override // hf4.j, com.tencent.mm.wallet_core.h
    public w95.g p(MMActivity mMActivity, w95.b0 b0Var) {
        if (!(mMActivity instanceof WalletPwdConfirmUI)) {
            return mMActivity instanceof WalletRealNameVerifyUI ? new l(this, mMActivity, b0Var) : ((mMActivity instanceof WalletCardElementUI) || (mMActivity instanceof WalletCardImportUI)) ? new o(this, mMActivity, b0Var) : mMActivity instanceof WalletVerifyCodeUI ? new p(this, mMActivity, b0Var) : mMActivity instanceof WcPayRealnameVerifyCodeUI ? new u(this, mMActivity, b0Var) : super.p(mMActivity, b0Var);
        }
        int i16 = this.f169296e;
        return (i16 == 2 || i16 == 4) ? new k(this, mMActivity, b0Var) : super.p(mMActivity, b0Var);
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public int q(MMActivity mMActivity, int i16) {
        return R.string.kne;
    }
}
