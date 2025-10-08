package com.tencent.mm.plugin.finder.activity.uic;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f96490d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(c1 c1Var) {
        super(0);
        this.f96490d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        float fQ = is4.a.q(this.f96490d.getContext());
        return Integer.valueOf((int) (r0.getResources().getDimensionPixelOffset(R.dimen.f37268ya) - (fQ > 1.0f ? (fQ - 1) * r0.getResources().getDimensionPixelOffset(R.dimen.f36526d7) : 0.0f)));
    }
}
