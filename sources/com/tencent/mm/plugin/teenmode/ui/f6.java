package com.tencent.mm.plugin.teenmode.ui;

import nt0.kc;
import wq4.yk6;

/* loaded from: classes7.dex */
public final class f6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ zt0.a f163092d;

    /* renamed from: e */
    public final /* synthetic */ TeenModePrivatePwdUI f163093e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(zt0.a aVar, TeenModePrivatePwdUI teenModePrivatePwdUI) {
        super(0);
        this.f163092d = aVar;
        this.f163093e = teenModePrivatePwdUI;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        m44.t1 t1Var = (m44.t1) bv4.n0.c(m44.t1.class);
        yk6 yk6Var = (yk6) this.f163092d.f9207f;
        if (yk6Var == null || (str = yk6Var.f415302d) == null) {
            str = ((m44.t1) bv4.n0.c(m44.t1.class)).f302564h;
        }
        t1Var.f302564h = str;
        ((m44.t1) bv4.n0.c(m44.t1.class)).f302565i = 2;
        TeenModePrivatePwdUI teenModePrivatePwdUI = this.f163093e;
        teenModePrivatePwdUI.setResult(-1);
        teenModePrivatePwdUI.N6(-1);
        if (teenModePrivatePwdUI.getIntent().getIntExtra("intent_extra_biz_type", 0) != 0) {
            l44.e0 e0Var = new l44.e0();
            e0Var.field_businessType = teenModePrivatePwdUI.getIntent().getIntExtra("intent_extra_biz_type", Integer.MAX_VALUE);
            e0Var.field_businessKey = teenModePrivatePwdUI.getIntent().getStringExtra("intent_extra_biz_key");
            com.tencent.mm.storage.d3 d3VarHd = ((l44.a0) bv4.n0.c(l44.a0.class)).Hd();
            e0Var.field_guardianUserName = d3VarHd != null ? d3VarHd.h1() : null;
            e0Var.field_wardUserName = nt0.w1.s();
            e0Var.field_time = kc.c();
            n44.j.f308728a.a().replace(e0Var);
            ((l44.a0) bv4.n0.c(l44.a0.class)).o7();
        }
        return oh5.f0.f319900a;
    }
}
