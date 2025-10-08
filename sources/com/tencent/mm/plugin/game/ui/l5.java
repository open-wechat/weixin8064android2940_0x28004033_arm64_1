package com.tencent.mm.plugin.game.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class l5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameMessageUI f133018d;

    public l5(GameMessageUI gameMessageUI) {
        this.f133018d = gameMessageUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameMessageUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameMessageUI gameMessageUI = this.f133018d;
        if (!x8.K0(gameMessageUI.f132507s)) {
            com.tencent.mm.game.report.l.c(gameMessageUI.getContext(), 13, com.tencent.mm.plugin.appbrand.jsapi.finder.s.CTRL_INDEX, 1, aw2.f.v(gameMessageUI.getContext(), gameMessageUI.f132507s, null, null), gameMessageUI.f132504p, null);
        }
        gameMessageUI.f132505q = true;
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
