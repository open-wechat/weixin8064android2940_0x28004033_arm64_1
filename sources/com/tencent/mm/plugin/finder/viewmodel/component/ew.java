package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class ew extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileDrawerUIC f126263d;

    /* renamed from: e */
    public final /* synthetic */ long f126264e;

    /* renamed from: f */
    public final /* synthetic */ int f126265f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew(FinderProfileDrawerUIC finderProfileDrawerUIC, long j16, int i16) {
        super(1);
        this.f126263d = finderProfileDrawerUIC;
        this.f126264e = j16;
        this.f126265f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f126263d.F3(this.f126264e, this.f126265f - 1, null);
        return oh5.f0.f319900a;
    }
}
