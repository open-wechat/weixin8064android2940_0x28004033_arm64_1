package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.app.k2;

/* loaded from: classes6.dex */
public final class y extends k2 {

    /* renamed from: d */
    public boolean f177759d;

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        ah0.v.T(10000L, new w(this));
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        ah0.v.V(new x(this));
    }
}
