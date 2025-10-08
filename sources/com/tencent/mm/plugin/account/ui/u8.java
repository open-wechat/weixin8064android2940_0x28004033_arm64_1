package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class u8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMLoginVerifyPwdUI f69858d;

    public u8(MMLoginVerifyPwdUI mMLoginVerifyPwdUI) {
        this.f69858d = mMLoginVerifyPwdUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMLoginVerifyPwdUI activity = this.f69858d;
        kotlin.jvm.internal.o.g(activity, "activity");
        k01.g gVar = (k01.g) d05.z.f207384a.a(activity).a(k01.g.class);
        int i16 = MMLoginVerifyPwdUI.f69170u;
        k01.a aVar = new k01.a(activity.S6(), null, null, null, activity.f69176s);
        t8 t8Var = t8.f69835d;
        gVar.getClass();
        gVar.f285343d = aVar;
        gVar.f285345f = t8Var;
        w5 w5Var = aVar.f285331a;
        String str = w5Var.f69912b;
        String str2 = w5Var.f69913c;
        String str3 = aVar.f285332b;
        if (str3 == null) {
            str3 = "";
        }
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(str, str2, str3, 0);
        String str4 = aVar.f285333c;
        if (str4 != null) {
            v0Var.f67290q = str4;
        }
        String str5 = aVar.f285334d;
        if (str5 != null) {
            v0Var.f67291r = str5;
        }
        String str6 = aVar.f285335e;
        if (str6 != null) {
            v0Var.f67292s = str6;
        }
        rg0.j1.d().g(v0Var);
        gVar.f285344e = tw4.e1.P(gVar.getActivity(), gVar.getContext().getString(R.string.yv), gVar.getContext().getString(R.string.gic), true, true, new k01.b(v0Var, gVar));
    }
}
