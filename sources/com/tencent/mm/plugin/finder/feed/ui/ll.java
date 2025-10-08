package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.feed.g10;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class ll extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IResponse f104516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUI f104517e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll(IResponse iResponse, FinderTopicTimelineUI finderTopicTimelineUI) {
        super(0);
        this.f104516d = iResponse;
        this.f104517e = finderTopicTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        if (!this.f104516d.getHasMore()) {
            g10 g10Var = this.f104517e.B;
            if (g10Var == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            g10Var.l().setEnableRefresh(false);
        }
        return oh5.f0.f319900a;
    }
}
