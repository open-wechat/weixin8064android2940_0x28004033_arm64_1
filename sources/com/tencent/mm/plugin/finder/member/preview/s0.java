package com.tencent.mm.plugin.finder.member.preview;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.b1;
import s65.q3;

/* loaded from: classes2.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t0 f114352d;

    /* renamed from: e */
    public final /* synthetic */ b1 f114353e;

    /* renamed from: f */
    public final /* synthetic */ q3 f114354f;

    /* renamed from: g */
    public final /* synthetic */ FinderPreviewFeedListLoader f114355g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f114356h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f114357i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t0 t0Var, b1 b1Var, q3 q3Var, FinderPreviewFeedListLoader finderPreviewFeedListLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f114352d = t0Var;
        this.f114353e = b1Var;
        this.f114354f = q3Var;
        this.f114355g = finderPreviewFeedListLoader;
        this.f114356h = lVar;
        this.f114357i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        t0 t0Var = this.f114352d;
        b1 b1Var = this.f114353e;
        q3 q3Var = this.f114354f;
        t0Var.convertOpToReason(b1Var, q3Var);
        this.f114355g.getDispatcher().g(q3Var);
        di5.l lVar = this.f114356h;
        if (lVar != null) {
            lVar.invoke(this.f114357i);
        }
        return oh5.f0.f319900a;
    }
}
