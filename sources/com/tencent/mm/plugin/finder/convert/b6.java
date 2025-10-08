package com.tencent.mm.plugin.finder.convert;

import android.content.Intent;

/* loaded from: classes2.dex */
public final class b6 implements com.tencent.mm.ui.v9 {

    /* renamed from: d */
    public final /* synthetic */ String f97424d;

    /* renamed from: e */
    public final /* synthetic */ d6 f97425e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f97426f;

    public b6(String str, d6 d6Var, c75.s0 s0Var) {
        this.f97424d = str;
        this.f97425e = d6Var;
        this.f97426f = s0Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 11 && intent != null) {
            int intExtra = intent.getIntExtra("key_output_interact", 2);
            int intExtra2 = intent.getIntExtra("key_interact_scene", 0);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.q0 q0Var = k32.q0.f286042e;
            c75.s0 s0Var = this.f97426f;
            String str = this.f97424d;
            q0Var.w(intExtra, intExtra2, new a6(str, s0Var), str);
        }
        this.f97425e.f97598e.G();
    }
}
