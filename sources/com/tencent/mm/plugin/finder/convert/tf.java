package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class tf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98909d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf(c75.s0 s0Var) {
        super(0);
        this.f98909d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) this.f98909d.n(R.id.e_k);
        boolean z16 = true;
        if (finderVideoLayout == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FeedFullVideoConvert", "videoLayout is null", null);
        } else if (finderVideoLayout.K()) {
            finderVideoLayout.L(true, true);
        } else {
            finderVideoLayout.N();
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
