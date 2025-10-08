package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ce extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121317d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(FinderSelectCoverUI finderSelectCoverUI) {
        super(0);
        this.f121317d = finderSelectCoverUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(this.f121317d.getContext().getResources().getDimension(R.dimen.f36532dd));
    }
}
