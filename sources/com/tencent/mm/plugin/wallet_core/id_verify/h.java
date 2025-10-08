package com.tencent.mm.plugin.wallet_core.id_verify;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.events.KindaBindCardEvent;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ei;

/* loaded from: classes10.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletGetUserInfoEvent f169361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f169362e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f169363f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f169364g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f169365h;

    public h(a aVar, WalletGetUserInfoEvent walletGetUserInfoEvent, Intent intent, Activity activity, Bundle bundle) {
        this.f169365h = aVar;
        this.f169361d = walletGetUserInfoEvent;
        this.f169362e = intent;
        this.f169363f = activity;
        this.f169364g = bundle;
    }

    @Override // java.lang.Runnable
    public void run() throws ClassNotFoundException {
        r rVar;
        boolean z16;
        Class<?> cls;
        boolean z17;
        this.f169361d.f181874d = null;
        a aVar = this.f169365h;
        aVar.getClass();
        boolean zK0 = x8.K0(aVar.f169297f);
        Bundle bundle = this.f169364g;
        Activity activity = this.f169363f;
        Intent intent = this.f169362e;
        if (zK0 || x8.K0(aVar.f169298g)) {
            aVar.l(activity, aVar.f169299h, bundle);
            int i16 = aVar.f169299h;
            if (i16 == -1 || i16 == 0) {
                WalletRealNameResultNotifyEvent walletRealNameResultNotifyEvent = new WalletRealNameResultNotifyEvent();
                walletRealNameResultNotifyEvent.f52314g.f214693a = aVar.f169299h;
                walletRealNameResultNotifyEvent.e();
                boolean z18 = intent.getExtras().getBoolean("is_from_new_cashier");
                int i17 = aVar.f169299h;
                if (i17 == -1) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("notifyType", "WCPayRealnameVerifyLogic");
                    bundle2.putBoolean("stopUseCase", true);
                    ((mq4.p) bv4.n0.c(mq4.p.class)).notifyAddPaycardUsecase(bundle2, "", new g(this));
                } else if (i17 == 0 && z18 && !aVar.f169304m && (rVar = aVar.f169305n) != null) {
                    rVar.run(activity);
                }
                if (aVar.f169301j) {
                    KindaBindCardEvent kindaBindCardEvent = new KindaBindCardEvent();
                    int intExtra = aVar.f169302k.getIntExtra("retcode", -1);
                    ei eiVar = kindaBindCardEvent.f51801g;
                    if (intExtra != 1) {
                        if (aVar.f169302k.getIntExtra("retcode", -1) == -1) {
                            z16 = false;
                            eiVar.f212703a = false;
                        }
                        eiVar.f212704b = bundle.getBoolean("key_need_bind_response", z16);
                        eiVar.f212713k = Boolean.TRUE;
                        kindaBindCardEvent.e();
                        return;
                    }
                    eiVar.f212703a = true;
                    eiVar.f212705c = aVar.f169302k.getStringExtra("bind_serial");
                    eiVar.f212706d = aVar.f169302k.getStringExtra("password");
                    eiVar.f212707e = aVar.f169302k.getStringExtra("bank_type");
                    eiVar.f212708f = aVar.f169302k.getStringExtra("mobile_no");
                    eiVar.f212709g = aVar.f169302k.getStringExtra("realname_title");
                    eiVar.f212710h = aVar.f169302k.getStringExtra("realname_desc");
                    eiVar.f212711i = aVar.f169302k.getStringExtra("realname_btn_title");
                    eiVar.f212712j = aVar.f169302k.getStringExtra("realname_err_jump_page");
                    eiVar.f212714l = aVar.f169302k.getIntExtra("passport_page_style", 0);
                    eiVar.f212715m = aVar.f169302k.getStringExtra("confirm_btn_title");
                    eiVar.f212716n = aVar.f169302k.getStringExtra("confirm_btn_url");
                    eiVar.f212717o = aVar.f169302k.getStringExtra("cancel_btn_title");
                    eiVar.f212718p = aVar.f169302k.getStringExtra("bottom_wording");
                    eiVar.f212719q = aVar.f169302k.getStringExtra("bottom_url");
                    eiVar.f212720r = aVar.f169302k.getStringExtra("bottom_username");
                    z16 = false;
                    eiVar.f212704b = bundle.getBoolean("key_need_bind_response", z16);
                    eiVar.f212713k = Boolean.TRUE;
                    kindaBindCardEvent.e();
                    return;
                }
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "real name verify process end,jump to " + aVar.f169297f + aVar.f169298g, null);
        boolean z19 = aVar.f200444c.getBoolean("process_finish_stay_orgpage", true);
        intent.putExtra("key_process_is_end", true);
        intent.putExtra("key_process_is_stay", z19);
        intent.putExtra("key_should_contain_activity_when_on_new_intent", true);
        boolean z26 = intent.getExtras().getBoolean("is_from_new_cashier");
        try {
            cls = Class.forName(intent.getExtras().getString("start_activity_class", ""));
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (z26) {
            if (cls == null) {
                a aVar2 = this.f169365h;
                aVar2.k(this.f169363f, aVar2.f169297f, aVar2.f169298g, aVar2.f169299h, this.f169362e, z19);
            } else {
                a aVar3 = this.f169365h;
                aVar3.h(this.f169363f, cls, aVar3.f169299h, this.f169362e, z19);
            }
            r rVar2 = aVar.f169305n;
            if (rVar2 != null) {
                rVar2.run(activity);
                return;
            }
            return;
        }
        a aVar4 = this.f169365h;
        aVar4.k(this.f169363f, aVar4.f169297f, aVar4.f169298g, aVar4.f169299h, this.f169362e, z19);
        int i18 = aVar.f169299h;
        if (i18 == -1 || i18 == 0) {
            WalletRealNameResultNotifyEvent walletRealNameResultNotifyEvent2 = new WalletRealNameResultNotifyEvent();
            walletRealNameResultNotifyEvent2.f52314g.f214693a = aVar.f169299h;
            walletRealNameResultNotifyEvent2.e();
            if (aVar.f169299h == -1) {
                Bundle bundle3 = new Bundle();
                bundle3.putString("notifyType", "WCPayRealnameVerifyLogic");
                bundle3.putBoolean("stopUseCase", true);
                ((mq4.p) bv4.n0.c(mq4.p.class)).notifyAddPaycardUsecase(bundle3, "", new f(this));
            }
            ((mq4.p) bv4.n0.c(mq4.p.class)).notifyWalletPageRefresh();
            if (aVar.f169301j) {
                KindaBindCardEvent kindaBindCardEvent2 = new KindaBindCardEvent();
                int intExtra2 = aVar.f169302k.getIntExtra("retcode", -1);
                ei eiVar2 = kindaBindCardEvent2.f51801g;
                if (intExtra2 != 1) {
                    if (aVar.f169302k.getIntExtra("retcode", -1) == -1) {
                        z17 = false;
                        eiVar2.f212703a = false;
                    }
                    eiVar2.f212704b = bundle.getBoolean("key_need_bind_response", z17);
                    eiVar2.f212713k = Boolean.TRUE;
                    kindaBindCardEvent2.e();
                }
                eiVar2.f212703a = true;
                eiVar2.f212705c = aVar.f169302k.getStringExtra("bind_serial");
                eiVar2.f212706d = aVar.f169302k.getStringExtra("password");
                eiVar2.f212707e = aVar.f169302k.getStringExtra("bank_type");
                eiVar2.f212708f = aVar.f169302k.getStringExtra("mobile_no");
                eiVar2.f212709g = aVar.f169302k.getStringExtra("realname_title");
                eiVar2.f212710h = aVar.f169302k.getStringExtra("realname_desc");
                eiVar2.f212711i = aVar.f169302k.getStringExtra("realname_btn_title");
                eiVar2.f212712j = aVar.f169302k.getStringExtra("realname_err_jump_page");
                eiVar2.f212714l = aVar.f169302k.getIntExtra("passport_page_style", 0);
                eiVar2.f212715m = aVar.f169302k.getStringExtra("confirm_btn_title");
                eiVar2.f212716n = aVar.f169302k.getStringExtra("confirm_btn_url");
                eiVar2.f212717o = aVar.f169302k.getStringExtra("cancel_btn_title");
                eiVar2.f212718p = aVar.f169302k.getStringExtra("bottom_wording");
                eiVar2.f212719q = aVar.f169302k.getStringExtra("bottom_url");
                eiVar2.f212720r = aVar.f169302k.getStringExtra("bottom_username");
                z17 = false;
                eiVar2.f212704b = bundle.getBoolean("key_need_bind_response", z17);
                eiVar2.f212713k = Boolean.TRUE;
                kindaBindCardEvent2.e();
            }
        }
    }
}
