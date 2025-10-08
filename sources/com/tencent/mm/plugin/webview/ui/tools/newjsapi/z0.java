package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public final class z0 implements com.tencent.mm.ui.qc {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f176538d;

    /* renamed from: e */
    public final /* synthetic */ gj4.y2 f176539e;

    public z0(gj4.j jVar, gj4.y2 y2Var) {
        this.f176538d = jVar;
        this.f176539e = y2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        a1.f175862d.e(this.f176538d, this.f176539e, i16, i17, intent);
    }
}
