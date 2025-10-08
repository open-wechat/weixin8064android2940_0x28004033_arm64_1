package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.qc;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public final class e implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v9 f174955d;

    public e(v9 v9Var) {
        this.f174955d = v9Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        this.f174955d.mmOnActivityResult(i16, i17, intent);
    }
}
