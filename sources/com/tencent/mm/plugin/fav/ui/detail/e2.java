package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.ui.tools.i3;

/* loaded from: classes3.dex */
public class e2 implements i3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f2 f95123a;

    public e2(f2 f2Var) {
        this.f95123a = f2Var;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        FavVideoView favVideoView = this.f95123a.f95128d.f95079p;
        if (favVideoView != null) {
            favVideoView.f();
        }
    }
}
