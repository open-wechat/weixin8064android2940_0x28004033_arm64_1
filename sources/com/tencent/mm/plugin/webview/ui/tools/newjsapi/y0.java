package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public final class y0 implements com.tencent.mm.ui.v9 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f176520d;

    /* renamed from: e */
    public final /* synthetic */ gj4.y2 f176521e;

    public y0(gj4.j jVar, gj4.y2 y2Var) {
        this.f176520d = jVar;
        this.f176521e = y2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        a1.f175862d.e(this.f176520d, this.f176521e, i16, i17, intent);
    }
}
