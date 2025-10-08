package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class c7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLbsStreamListUI f104001d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(FinderLbsStreamListUI finderLbsStreamListUI) {
        super(1);
        this.f104001d = finderLbsStreamListUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ah0.v.V(new b7(this.f104001d));
        return oh5.f0.f319900a;
    }
}
