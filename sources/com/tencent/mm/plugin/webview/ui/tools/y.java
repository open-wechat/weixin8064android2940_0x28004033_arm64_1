package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f177476d;

    public y(e0 e0Var) {
        this.f177476d = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f177476d;
        OpenFileChooserUI openFileChooserUI = e0Var.f174049f;
        if (openFileChooserUI.f173574f == 7 && openFileChooserUI.f173575g == 2) {
            tw4.e1.D(openFileChooserUI, openFileChooserUI.getString(R.string.l6e), e0Var.f174049f.getString(R.string.f46545yv), e0Var.f174049f.getString(R.string.f46426vj), false, new x(this));
            return;
        }
        co.a.makeText(openFileChooserUI, openFileChooserUI.getString(R.string.k76), 0).show();
        e0Var.f174049f.setResult(1);
        e0Var.f174049f.finish();
    }
}
