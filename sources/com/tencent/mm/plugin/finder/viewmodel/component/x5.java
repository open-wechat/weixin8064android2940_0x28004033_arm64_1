package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class x5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f128255e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(c75.s0 s0Var, long j16) {
        super(0);
        this.f128254d = s0Var;
        this.f128255e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        xm2.o9 videoView = ((FinderVideoLayout) this.f128254d.n(R.id.e_k)).getVideoView();
        if (videoView != null) {
            videoView.w(this.f128255e / 1000.0f, true, 3);
        }
        return oh5.f0.f319900a;
    }
}
