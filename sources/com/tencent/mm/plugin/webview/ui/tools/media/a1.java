package com.tencent.mm.plugin.webview.ui.tools.media;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes.dex */
public final class a1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f175683d;

    public a1(b1 b1Var) {
        this.f175683d = b1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        this.f175683d.g();
        return true;
    }
}
