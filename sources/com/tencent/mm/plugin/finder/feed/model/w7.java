package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class w7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x7 f102556d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102557e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102558f;

    /* renamed from: g */
    public final /* synthetic */ FinderRingtoneTimelineLoader f102559g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f102560h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f102561i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(x7 x7Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderRingtoneTimelineLoader finderRingtoneTimelineLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102556d = x7Var;
        this.f102557e = b1Var;
        this.f102558f = q3Var;
        this.f102559g = finderRingtoneTimelineLoader;
        this.f102560h = lVar;
        this.f102561i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        x7 x7Var = this.f102556d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102557e;
        s65.q3 q3Var = this.f102558f;
        x7Var.convertOpToReason(b1Var, q3Var);
        this.f102559g.getDispatcher().g(q3Var);
        di5.l lVar = this.f102560h;
        if (lVar != null) {
            lVar.invoke(this.f102561i);
        }
        return oh5.f0.f319900a;
    }
}
