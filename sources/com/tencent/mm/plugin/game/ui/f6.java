package com.tencent.mm.plugin.game.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class f6 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ GameSearchUI f132948d;

    public f6(GameSearchUI gameSearchUI) {
        this.f132948d = gameSearchUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameSearchUI$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        GameSearchUI gameSearchUI = this.f132948d;
        gameSearchUI.f132540i.clearFocus();
        gameSearchUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/game/ui/GameSearchUI$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
