package com.tencent.mm.plugin.component.editor;

import android.view.View;

/* loaded from: classes12.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v0 f91214d;

    public u0(v0 v0Var) {
        this.f91214d = v0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        View currentFocus = this.f91214d.f91219e.getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
            currentFocus.requestFocusFromTouch();
        }
    }
}
