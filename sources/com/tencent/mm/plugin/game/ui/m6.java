package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class m6 implements View.OnClickListener, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f133036d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.game.model.b f133037e = null;

    /* renamed from: f, reason: collision with root package name */
    public DialogInterface.OnClickListener f133038f = null;

    /* renamed from: g, reason: collision with root package name */
    public int f133039g;

    public m6(Context context) {
        this.f133036d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameSubscriptionClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag() instanceof com.tencent.mm.plugin.game.model.b)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameSubscriptionClickListener", "No GameAppInfo", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameSubscriptionClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f133037e = (com.tencent.mm.plugin.game.model.b) view.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameSubscriptionClickListener", "Clicked appid = " + this.f133037e.field_appId, null);
        rg0.j1.d().a(1219, this);
        String strD = com.tencent.mm.sdk.platformtools.k2.d();
        com.tencent.mm.plugin.game.model.b bVar = this.f133037e;
        rg0.j1.d().g(new com.tencent.mm.plugin.game.model.j3(bVar.field_appId, strD, bVar.f131777f2, bVar.f131785n2));
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameSubscriptionClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        l6 l6Var;
        Context context = this.f133036d;
        if (i16 != 0 || i17 != 0 || n1Var.getType() != 1219) {
            com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(context);
            f0Var.d(R.string.fpl);
            f0Var.f(R.string.fpk);
            f0Var.h();
            return;
        }
        rg0.j1.d().s(1219, this);
        com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.plugin.game.model.j3) n1Var).f131912e.f66621b.f66604a;
        vv2.k5 k5Var = fVar == null ? new vv2.k5() : (vv2.k5) fVar;
        Boolean boolValueOf = Boolean.valueOf(k5Var.f386563d);
        String str2 = k5Var.f386564e;
        String str3 = k5Var.f386565f;
        vv2.s sVar = k5Var.f386566g;
        if (sVar != null) {
            l6Var = new l6();
            l6Var.f133019a = sVar.f386747d;
            l6Var.f133020b = sVar.f386748e;
            l6Var.f133021c = sVar.f386749f;
            l6Var.f133022d = sVar.f386750g;
        } else {
            l6Var = null;
        }
        this.f133037e.f131778g2 = boolValueOf.booleanValue();
        if (x8.K0(str2)) {
            return;
        }
        if (l6Var == null) {
            if (x8.K0(str3)) {
                return;
            }
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198315a = str2;
            aVar.f198335s = str3;
            aVar.A = false;
            aVar.f198338v = c05.b.a(context).getString(R.string.fpk);
            aVar.E = this.f133038f;
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            g0Var.show();
            return;
        }
        String str4 = l6Var.f133022d;
        com.tencent.mm.ui.widget.dialog.a aVar2 = new com.tencent.mm.ui.widget.dialog.a();
        aVar2.f198315a = str2;
        aVar2.f198335s = l6Var.f133019a;
        aVar2.A = false;
        aVar2.f198338v = l6Var.f133020b;
        aVar2.E = new k6(this, str4);
        aVar2.Z = true;
        aVar2.f198339w = l6Var.f133021c;
        aVar2.F = this.f133038f;
        com.tencent.mm.ui.widget.dialog.g0 g0Var2 = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
        g0Var2.e(aVar2);
        com.tencent.mm.ui.widget.dialog.a0 a0Var2 = aVar2.f198329m;
        if (a0Var2 != null) {
            a0Var2.a(g0Var2.f198412r);
        }
        g0Var2.show();
    }
}
