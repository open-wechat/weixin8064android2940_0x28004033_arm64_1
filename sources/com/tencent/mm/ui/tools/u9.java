package com.tencent.mm.ui.tools;

import com.tencent.mm.plugin.gif.MMAnimateView;

/* loaded from: classes3.dex */
public class u9 implements com.tencent.mm.plugin.gif.x {

    /* renamed from: a */
    public final /* synthetic */ MMAnimateView f197450a;

    public u9(w9 w9Var, MMAnimateView mMAnimateView) {
        this.f197450a = mMAnimateView;
    }

    @Override // com.tencent.mm.plugin.gif.x
    public void invalidate() {
        this.f197450a.invalidate();
    }

    @Override // com.tencent.mm.plugin.gif.x
    public void onAnimationEnd() {
    }
}
