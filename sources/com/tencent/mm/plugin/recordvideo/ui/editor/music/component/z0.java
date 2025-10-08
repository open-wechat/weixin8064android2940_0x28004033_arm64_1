package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes12.dex */
public final class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f147024d;

    public z0(a1 a1Var) {
        this.f147024d = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1 a1Var = this.f147024d;
        InputMethodManager inputMethodManager = (InputMethodManager) a1Var.f146916g.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(a1Var.f146904p, 0);
        }
    }
}
