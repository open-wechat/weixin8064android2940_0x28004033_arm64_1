package com.tencent.mm.plugin.game.ui;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class i3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameDropdownView f132980d;

    public i3(GameDropdownView gameDropdownView) {
        this.f132980d = gameDropdownView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameDropdownView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameDropdownView gameDropdownView = this.f132980d;
        if (gameDropdownView.f132338e.getContentView() == null || !(gameDropdownView.f132338e.getContentView() instanceof ViewGroup)) {
            gameDropdownView.f132338e.dismiss();
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameDropdownView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            gameDropdownView.setCurrentSelection(((ViewGroup) gameDropdownView.f132338e.getContentView()).indexOfChild(view));
            gameDropdownView.f132338e.dismiss();
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameDropdownView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
