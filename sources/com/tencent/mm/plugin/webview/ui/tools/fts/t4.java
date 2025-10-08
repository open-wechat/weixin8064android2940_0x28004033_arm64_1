package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;

/* loaded from: classes3.dex */
public class t4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f174616d;

    /* renamed from: e */
    public final /* synthetic */ a5 f174617e;

    public t4(a5 a5Var, View view) {
        this.f174617e = a5Var;
        this.f174616d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f174617e.f174320c = this.f174616d.getMeasuredHeight();
    }
}
