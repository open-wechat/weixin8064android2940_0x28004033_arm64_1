package com.tencent.mm.plugin.luckymoney.model;

import wq4.ed3;
import wq4.la5;

/* loaded from: classes10.dex */
public class j2 implements com.tencent.mm.wallet_core.model.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r2 f136720a;

    public j2(r2 r2Var) {
        this.f136720a = r2Var;
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void b(Object obj, int i16, int i17) {
        ed3 ed3Var = (ed3) obj;
        if (ed3Var != null) {
            la5 la5Var = ed3Var.f398111d;
            if (la5Var != null) {
                la5Var.G = ed3Var.f398112e;
            }
            this.f136720a.hb(la5Var, false);
        }
    }
}
