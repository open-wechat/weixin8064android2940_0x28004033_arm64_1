package com.tencent.mm.plugin.teenmode.ui;

import nt0.kc;

/* loaded from: classes7.dex */
public class l7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TeenModeVerifyPwdUI f163163d;

    public l7(TeenModeVerifyPwdUI teenModeVerifyPwdUI) {
        this.f163163d = teenModeVerifyPwdUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        TeenModeVerifyPwdUI teenModeVerifyPwdUI = this.f163163d;
        teenModeVerifyPwdUI.hideVKB();
        o44.x.f316524a.b(teenModeVerifyPwdUI.getContext(), new di5.a() { // from class: com.tencent.mm.plugin.teenmode.ui.l7$$a
            @Override // di5.a
            public final Object invoke() {
                TeenModeVerifyPwdUI teenModeVerifyPwdUI2 = this.f163164d.f163163d;
                teenModeVerifyPwdUI2.setResult(-1);
                int i16 = TeenModeVerifyPwdUI.f163009q;
                teenModeVerifyPwdUI2.N6(1);
                if (teenModeVerifyPwdUI2.getIntent().getIntExtra("intent_extra_biz_type", 0) != 0) {
                    l44.e0 e0Var = new l44.e0();
                    e0Var.field_businessType = teenModeVerifyPwdUI2.getIntent().getIntExtra("intent_extra_biz_type", Integer.MAX_VALUE);
                    e0Var.field_businessKey = teenModeVerifyPwdUI2.getIntent().getStringExtra("intent_extra_biz_key");
                    com.tencent.mm.storage.d3 d3VarHd = ((l44.a0) bv4.n0.c(l44.a0.class)).Hd();
                    if (d3VarHd != null) {
                        e0Var.field_guardianUserName = d3VarHd.h1();
                    }
                    e0Var.field_wardUserName = nt0.w1.s();
                    e0Var.field_time = kc.c();
                    n44.j.f308728a.a().replace(e0Var);
                    ((l44.a0) bv4.n0.c(l44.a0.class)).o7();
                }
                return oh5.f0.f319900a;
            }
        }, null);
    }
}
