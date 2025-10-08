package com.tencent.mm.plugin.finder.live.widget;

import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f111847d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(d0 d0Var) {
        super(0);
        this.f111847d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f111847d.v().findViewById(R.id.av_);
    }
}
