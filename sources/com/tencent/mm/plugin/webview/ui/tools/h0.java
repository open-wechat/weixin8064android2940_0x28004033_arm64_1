package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class h0 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ OpenFileChooserUI f174748d;

    public h0(OpenFileChooserUI openFileChooserUI) {
        this.f174748d = openFileChooserUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.f(1, this.f174748d.getString(R.string.l6h));
    }
}
