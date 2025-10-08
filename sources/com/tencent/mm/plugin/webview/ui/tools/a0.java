package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e0 f173825d;

    public a0(e0 e0Var) {
        this.f173825d = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f173825d;
        OpenFileChooserUI openFileChooserUI = e0Var.f174049f;
        tw4.e1.D(openFileChooserUI, openFileChooserUI.getString(R.string.l6f), e0Var.f174049f.getString(R.string.yv), e0Var.f174049f.getString(R.string.vj), false, new z(this));
    }
}
