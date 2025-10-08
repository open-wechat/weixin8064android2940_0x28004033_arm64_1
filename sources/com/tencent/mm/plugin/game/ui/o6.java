package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class o6 implements View.OnClickListener {

    /* renamed from: d */
    public final Context f133247d;

    /* renamed from: e */
    public int f133248e;

    /* renamed from: f */
    public int f133249f;

    /* renamed from: g */
    public int f133250g;

    public o6(Context context, int i16) {
        this.f133247d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameURLClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameURLClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean z16 = view.getTag() instanceof com.tencent.mm.plugin.game.model.e1;
        Context context = this.f133247d;
        if (z16) {
            com.tencent.mm.plugin.game.model.e1 e1Var = (com.tencent.mm.plugin.game.model.e1) view.getTag();
            if (!x8.L0(e1Var.U1)) {
                ((com.tencent.mm.plugin.game.model.v0) e1Var.U1.get(0)).getClass();
                if (x8.K0(null)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameURLClickListener", "message's jumpurl is null", null);
                } else {
                    com.tencent.mm.game.report.l.d(this.f133247d, 13, this.f133249f, this.f133250g, aw2.f.v(context, null, null, null), 0, e1Var.field_appId, this.f133248e, e1Var.field_msgType, e1Var.field_gameMsgId, e1Var.M2, com.tencent.mm.game.report.l.a(null, null, e1Var.N2, null));
                }
            }
        } else if (view.getTag() instanceof String) {
            String str = (String) view.getTag();
            if (x8.K0(str)) {
                ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameURLClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                com.tencent.mm.game.report.l.c(this.f133247d, 13, this.f133249f, this.f133250g, aw2.f.v(context, str, null, null), this.f133248e, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameURLClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
