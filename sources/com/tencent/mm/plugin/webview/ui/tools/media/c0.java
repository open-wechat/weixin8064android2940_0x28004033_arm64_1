package com.tencent.mm.plugin.webview.ui.tools.media;

import android.view.ViewGroup;
import com.tencent.mm.ui.tools.i3;

/* loaded from: classes3.dex */
public final class c0 implements i3 {

    /* renamed from: a */
    public final /* synthetic */ MPVideoPlayFullScreenView f175700a;

    /* renamed from: b */
    public final /* synthetic */ i3 f175701b;

    /* renamed from: c */
    public final /* synthetic */ ViewGroup.LayoutParams f175702c;

    public c0(MPVideoPlayFullScreenView mPVideoPlayFullScreenView, i3 i3Var, ViewGroup.LayoutParams layoutParams) {
        this.f175700a = mPVideoPlayFullScreenView;
        this.f175701b = i3Var;
        this.f175702c = layoutParams;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        i3 i3Var = this.f175701b;
        if (i3Var != null) {
            i3Var.onAnimationEnd();
        }
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175700a;
        mPVideoPlayFullScreenView.f175649e.post(new b0(mPVideoPlayFullScreenView, this.f175702c));
        mPVideoPlayFullScreenView.T = false;
        mPVideoPlayFullScreenView.n();
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        this.f175700a.T = true;
        i3 i3Var = this.f175701b;
        if (i3Var != null) {
            i3Var.onAnimationStart();
        }
    }
}
