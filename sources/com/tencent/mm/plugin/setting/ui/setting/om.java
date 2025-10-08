package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class om implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTrustFriendUI f151885d;

    public om(SettingsTrustFriendUI settingsTrustFriendUI) {
        this.f151885d = settingsTrustFriendUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        SettingsTrustFriendUI settingsTrustFriendUI = this.f151885d;
        if (!settingsTrustFriendUI.f151327m || motionEvent.getAction() != 1 || settingsTrustFriendUI.f151323f.pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY()) != -1) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        settingsTrustFriendUI.f151327m = false;
        settingsTrustFriendUI.f151324g.notifyDataSetChanged();
        ie0.a.i(true, this, "com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
