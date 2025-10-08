package com.tencent.mm.plugin.game.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f133437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameBlockView f133438e;

    public z(GameBlockView gameBlockView, int i16) {
        this.f133438e = gameBlockView;
        this.f133437d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameBlockView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null || !(view.getTag() instanceof String)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBlockView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = (String) view.getTag();
        GameBlockView gameBlockView = this.f133438e;
        com.tencent.mm.game.report.l.c(gameBlockView.getContext(), 10, 1002, 99, aw2.f.v(gameBlockView.getContext(), str, "game_center_mygame_more", null), this.f133437d, null);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBlockView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
