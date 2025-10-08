package com.tencent.mm.plugin.component.editor;

import android.widget.PopupWindow;

/* loaded from: classes13.dex */
public class c1 implements Runnable {
    public c1(EditorUI editorUI) {
    }

    @Override // java.lang.Runnable
    public void run() {
        PopupWindow popupWindow = wp1.s.h().f394215r;
        wp1.s.h().x(popupWindow != null && popupWindow.isShowing());
        PopupWindow popupWindow2 = wp1.s.h().f394218u;
        wp1.s.h().z(popupWindow2 != null && popupWindow2.isShowing());
    }
}
