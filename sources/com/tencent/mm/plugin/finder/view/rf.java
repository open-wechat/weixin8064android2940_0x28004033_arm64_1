package com.tencent.mm.plugin.finder.view;

import android.content.Context;

/* loaded from: classes2.dex */
public final class rf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPostOriginView f124927d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf(FinderPostOriginView finderPostOriginView) {
        super(0);
        this.f124927d = finderPostOriginView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderPostOriginView finderPostOriginView = this.f124927d;
        Context context = finderPostOriginView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new q52.u0(context, finderPostOriginView.getMediaType(), finderPostOriginView.getFeedId(), null, false, 3, 24, null);
    }
}
