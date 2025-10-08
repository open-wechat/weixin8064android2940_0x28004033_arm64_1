package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.widget.PopupWindow;

/* loaded from: classes13.dex */
public class k0 implements Runnable {
    public k0(NoteEditorUI noteEditorUI) {
    }

    @Override // java.lang.Runnable
    public void run() {
        PopupWindow popupWindow = ul4.u.h().f374121r;
        ul4.u.h().A(popupWindow != null && popupWindow.isShowing());
        PopupWindow popupWindow2 = ul4.u.h().f374124u;
        ul4.u.h().C(popupWindow2 != null && popupWindow2.isShowing());
    }
}
