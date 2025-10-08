package com.tencent.mm.plugin.finder.ui.fav;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.b1;
import s65.q3;

/* loaded from: classes2.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f121481d;

    /* renamed from: e */
    public final /* synthetic */ b1 f121482e;

    /* renamed from: f */
    public final /* synthetic */ q3 f121483f;

    /* renamed from: g */
    public final /* synthetic */ FinderGlobalFavLoader f121484g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f121485h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f121486i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, b1 b1Var, q3 q3Var, FinderGlobalFavLoader finderGlobalFavLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f121481d = fVar;
        this.f121482e = b1Var;
        this.f121483f = q3Var;
        this.f121484g = finderGlobalFavLoader;
        this.f121485h = lVar;
        this.f121486i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = this.f121481d;
        b1 b1Var = this.f121482e;
        q3 q3Var = this.f121483f;
        fVar.convertOpToReason(b1Var, q3Var);
        this.f121484g.getDispatcher().g(q3Var);
        di5.l lVar = this.f121485h;
        if (lVar != null) {
            lVar.invoke(this.f121486i);
        }
        return oh5.f0.f319900a;
    }
}
