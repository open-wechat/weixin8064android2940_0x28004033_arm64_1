package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class oe extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121887d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe(FinderSelectCoverUI finderSelectCoverUI) {
        super(0);
        this.f121887d = finderSelectCoverUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(this.f121887d.getContext().getResources().getDimension(R.dimen.f36535df));
    }
}
