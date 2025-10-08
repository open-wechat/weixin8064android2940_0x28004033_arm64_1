package com.tencent.mm.plugin.luckymoney.model;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes10.dex */
public abstract class p3 {

    /* renamed from: a */
    public static qm4.e f136835a;

    /* renamed from: b */
    public static i f136836b;

    public static void a(Context context, i iVar) {
        com.tencent.mm.ui.widget.dialog.r3 r3VarN = tw4.e1.N(context, null, 3, R.style.i6, context.getString(R.string.ggc), true, true, new e3(iVar));
        if (!(context instanceof MMFragmentActivity)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePreview", "context is not MMFragmentActivity: %s", context.getClass().getName());
            return;
        }
        ma5.g gVarJ = iVar.j();
        gVarJ.m((MMFragmentActivity) context);
        gVarJ.i(new h3(r3VarN, context));
    }

    public static void b() {
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().J2("1@fackuser").getCount();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().R0("1@fackuser");
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().J2("1@fackuser").getCount();
    }

    public static void c(Context context, String str, qm4.e eVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePreview", "do get red packet preview from scan\uff0curl: %s", str);
        f136835a = null;
        i iVar = f136836b;
        if (iVar != null) {
            iVar.e();
            f136836b = null;
        }
        f136835a = eVar;
        i iVar2 = new i(0, str, "");
        f136836b = iVar2;
        a(context, iVar2);
    }

    public static void d() {
        if (((int) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().q("1@fackuser").f61774x2) > 0) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().k("1@fackuser");
        }
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        d3Var.c2("1@fackuser");
        d3Var.U1(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gn8));
        d3Var.Q2();
        d3Var.f61774x2 = -99L;
        d3Var.W2(3);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().r0(d3Var, false);
    }
}
