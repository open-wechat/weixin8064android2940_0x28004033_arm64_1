package com.tencent.mm.ui.conversation;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class sb implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingCheckUnProcessWalletConvUI f195208d;

    public sb(SettingCheckUnProcessWalletConvUI settingCheckUnProcessWalletConvUI) {
        this.f195208d = settingCheckUnProcessWalletConvUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/SettingCheckUnProcessWalletConvUI$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            SettingCheckUnProcessWalletConvUI settingCheckUnProcessWalletConvUI = this.f195208d;
            settingCheckUnProcessWalletConvUI.hideVKB();
            settingCheckUnProcessWalletConvUI.f194505h[0] = (int) motionEvent.getRawX();
            settingCheckUnProcessWalletConvUI.f194505h[1] = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/conversation/SettingCheckUnProcessWalletConvUI$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
