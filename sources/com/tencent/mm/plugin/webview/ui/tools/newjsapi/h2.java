package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public final class h2 implements com.tencent.mm.ui.v9 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f176084d;

    /* renamed from: e */
    public final /* synthetic */ gj4.y2 f176085e;

    public h2(gj4.j jVar, gj4.y2 y2Var) {
        this.f176084d = jVar;
        this.f176085e = y2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        j2.f176138d.e(this.f176084d, this.f176085e, i16, i17, intent);
    }
}
