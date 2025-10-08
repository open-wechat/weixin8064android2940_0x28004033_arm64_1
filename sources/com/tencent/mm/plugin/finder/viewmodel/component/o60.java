package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class o60 implements pp2.xa {

    /* renamed from: d */
    public final /* synthetic */ boolean f127259d;

    /* renamed from: e */
    public final /* synthetic */ p60 f127260e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f127261f;

    /* renamed from: g */
    public final /* synthetic */ BaseFinderFeed f127262g;

    public o60(boolean z16, p60 p60Var, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f127259d = z16;
        this.f127260e = p60Var;
        this.f127261f = s0Var;
        this.f127262g = baseFinderFeed;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        boolean z16 = this.f127259d;
        if (integer == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderSubtitleSettingUIC", "modifyFeedSubtitle: isClose = " + z16 + ", success", null);
            return;
        }
        this.f127260e.J3(this.f127261f, this.f127262g, !z16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderSubtitleSettingUIC", "modifyFeedSubtitle: isClose = " + z16 + ", fail", null);
    }
}
