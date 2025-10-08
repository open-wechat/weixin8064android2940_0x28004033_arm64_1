package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public final class u2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v2 f86426d;

    /* renamed from: e */
    public final /* synthetic */ Integer f86427e;

    public u2(v2 v2Var, Integer num) {
        this.f86426d = v2Var;
        this.f86427e = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        v2 v2Var = this.f86426d;
        a3 a3Var = v2Var.f86435q;
        if (a3Var == null || (num = this.f86427e) == null) {
            return;
        }
        int iIntValue = num.intValue();
        com.tencent.mm.sdk.platformtools.m2.j(v2Var.f86433o, "updateStyle, maxLength: " + iIntValue, null);
        u1 u1VarG = u1.g(a3Var);
        u1VarG.f1004f = 0;
        u1VarG.f1003e = iIntValue;
        u1VarG.f999a = false;
        u1VarG.f1005g = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_1;
        u1VarG.d(null);
    }
}
