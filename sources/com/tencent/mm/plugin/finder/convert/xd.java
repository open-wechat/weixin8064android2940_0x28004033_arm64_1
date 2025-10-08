package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes2.dex */
public final class xd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99247d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(c75.s0 s0Var) {
        super(0);
        this.f99247d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c75.s0 s0Var = this.f99247d;
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd);
        if (finderFullSeekBarLayout != null) {
            finderFullSeekBarLayout.f122776r1 = true;
        }
        FinderFullSeekBarLayout finderFullSeekBarLayout2 = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd);
        if (finderFullSeekBarLayout2 != null) {
            FinderFullSeekBarLayout.M(finderFullSeekBarLayout2, null, false, 3, null);
        }
        FinderFullSeekBarLayout finderFullSeekBarLayout3 = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd);
        if (finderFullSeekBarLayout3 != null) {
            finderFullSeekBarLayout3.f122776r1 = false;
        }
        return oh5.f0.f319900a;
    }
}
