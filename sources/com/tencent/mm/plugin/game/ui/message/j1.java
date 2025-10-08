package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class j1 implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: d */
    public final int f133127d;

    /* renamed from: e */
    public final i1 f133128e;

    public j1(int i16, i1 i1Var) {
        this.f133127d = i16;
        this.f133128e = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.tencent.mm.plugin.game.model.r0 r0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/message/OnMsgClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag() instanceof h1)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/message/OnMsgClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        h1 h1Var = (h1) view.getTag();
        if (h1Var.f133114a == null || (r0Var = h1Var.f133115b) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/message/OnMsgClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Context context = view.getContext();
        com.tencent.mm.plugin.game.model.e1 e1Var = h1Var.f133114a;
        int iA = com.tencent.mm.plugin.game.model.g1.a(context, e1Var, r0Var, e1Var.field_appId, this.f133127d);
        HashMap map = new HashMap();
        map.put("tab", "2");
        map.put("isnew", h1Var.f133117d ? "1" : "2");
        map.put("fold", String.valueOf(e1Var.field_hasMergedCount));
        map.put("ext_data", e1Var.N2);
        com.tencent.mm.game.report.l.d(a3.f181960a, 13, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, h1Var.f133116c, iA, 0, e1Var.field_appId, this.f133127d, e1Var.L2, e1Var.field_gameMsgId, e1Var.M2, com.tencent.mm.game.report.l.b(map));
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/message/OnMsgClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/message/OnMsgClickListener", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (!(view.getTag() instanceof h1)) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/game/ui/message/OnMsgClickListener", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        h1 h1Var = (h1) view.getTag();
        if (h1Var.f133114a == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/game/ui/message/OnMsgClickListener", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        o55.r rVar = new o55.r(view.getContext(), view);
        rVar.f316747u = new d1(this, h1Var);
        rVar.f316750x = new g1(this, h1Var, view);
        rVar.m();
        ie0.a.i(true, this, "com/tencent/mm/plugin/game/ui/message/OnMsgClickListener", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
