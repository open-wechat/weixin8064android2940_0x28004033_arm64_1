package com.tencent.mm.plugin.game.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h6 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ GameSearchUI f132973d;

    public h6(GameSearchUI gameSearchUI) {
        this.f132973d = gameSearchUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameSearchUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        GameSearchUI gameSearchUI = this.f132973d;
        gameSearchUI.f132541m.clearFocus();
        gameSearchUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/game/ui/GameSearchUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
