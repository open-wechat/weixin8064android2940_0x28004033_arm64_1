package com.tencent.mm.plugin.game.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class t2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameDetailUI2 f133309d;

    public t2(GameDetailUI2 gameDetailUI2) {
        this.f133309d = gameDetailUI2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameDetailUI2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameDetailUI2 gameDetailUI2 = this.f133309d;
        if (gameDetailUI2.f132322o) {
            gameDetailUI2.f132320m.setMaxLines(3);
            gameDetailUI2.f132321n.setText(gameDetailUI2.getResources().getText(R.string.flo));
            gameDetailUI2.f132322o = false;
        } else {
            gameDetailUI2.f132320m.setMaxLines(100);
            gameDetailUI2.f132321n.setText(gameDetailUI2.getResources().getText(R.string.flp));
            gameDetailUI2.f132322o = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameDetailUI2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
