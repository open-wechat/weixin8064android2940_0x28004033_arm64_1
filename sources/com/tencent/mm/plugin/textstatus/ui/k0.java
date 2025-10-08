package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class k0 implements s44.m0 {

    /* renamed from: a */
    public final /* synthetic */ m0 f164101a;

    public k0(m0 m0Var) {
        this.f164101a = m0Var;
    }

    @Override // s44.m0
    public void a(int i16, Object obj) {
        s44.m0 m0Var;
        m0 m0Var2 = this.f164101a;
        if (i16 == 2) {
            s44.m0 m0Var3 = m0Var2.K;
            if (m0Var3 != null) {
                m0Var3.a(2, obj);
                return;
            }
            return;
        }
        if (i16 == 4) {
            y45.r rVar = m0Var2.I;
            if (rVar != null) {
                rVar.b();
                return;
            }
            return;
        }
        if (i16 != 5) {
            if (i16 == 6 && (m0Var = m0Var2.K) != null) {
                m0Var.a(6, obj);
                return;
            }
            return;
        }
        y45.r rVar2 = m0Var2.I;
        if (rVar2 != null) {
            rVar2.a();
        }
    }
}
