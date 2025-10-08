package com.tencent.mm.plugin.webview.ui.tools;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class f implements View.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ CreateAvatarUI f174106d;

    public f(CreateAvatarUI createAvatarUI) {
        this.f174106d = createAvatarUI;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/CreateAvatarUI$4", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        if (i16 == 4) {
            CreateAvatarUI createAvatarUI = this.f174106d;
            createAvatarUI.f173533e = (InputMethodManager) createAvatarUI.getSystemService("input_method");
            InputMethodManager inputMethodManager = createAvatarUI.f173533e;
            if (inputMethodManager != null && inputMethodManager.isActive()) {
                createAvatarUI.f173533e.hideSoftInputFromWindow(createAvatarUI.getCurrentFocus().getWindowToken(), 0);
                createAvatarUI.f173534f.setCursorVisible(false);
                createAvatarUI.getWindow().getDecorView().requestFocus();
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/webview/ui/tools/CreateAvatarUI$4", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
