package com.tencent.mm.plugin.game.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public class j6 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameSearchUI f132999d;

    public j6(GameSearchUI gameSearchUI) {
        this.f132999d = gameSearchUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameSearchUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        b6 b6Var = (b6) ((d6) adapterView.getAdapter()).f132927f.get(i16);
        if (x8.K0(b6Var.f132625b)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameSearchUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        boolean zK0 = x8.K0(b6Var.f132626c);
        GameSearchUI gameSearchUI = this.f132999d;
        if (zK0) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(b6Var.f132625b);
            Pattern pattern = GameSearchUI.f132535y;
            gameSearchUI.K6(linkedList, 2, true);
            gameSearchUI.L6(1);
        } else {
            int i17 = b6Var.f132628e;
            if (i17 == 1) {
                Bundle bundle = new Bundle();
                bundle.putCharSequence("game_app_id", b6Var.f132626c);
                bundle.putInt("game_report_from_scene", dx0.i.CTRL_INDEX);
                com.tencent.mm.game.report.l.f(gameSearchUI, 14, dx0.i.CTRL_INDEX, i16, aw2.f.o(gameSearchUI, b6Var.f132626c, null, bundle, 0), b6Var.f132626c, gameSearchUI.f132550v, null);
            } else if (i17 != 2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameSearchUI", "unknowed actionType : " + b6Var.f132628e, null);
            } else {
                com.tencent.mm.game.report.l.f(gameSearchUI, 14, dx0.i.CTRL_INDEX, i16, aw2.f.v(gameSearchUI.getContext(), b6Var.f132629f, "game_center_detail", null), b6Var.f132626c, gameSearchUI.f132550v, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameSearchUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
