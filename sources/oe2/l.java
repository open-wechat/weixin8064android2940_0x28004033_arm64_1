package oe2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader;

/* loaded from: classes2.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f318983d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f318984e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f318985f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f318986g;

    /* renamed from: h */
    public final /* synthetic */ IResponse f318987h;

    /* renamed from: i */
    public final /* synthetic */ FinderAtFeedLoader f318988i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, di5.l lVar, IResponse iResponse, FinderAtFeedLoader finderAtFeedLoader) {
        super(0);
        this.f318983d = mVar;
        this.f318984e = b1Var;
        this.f318985f = q3Var;
        this.f318986g = lVar;
        this.f318987h = iResponse;
        this.f318988i = finderAtFeedLoader;
    }

    @Override // di5.a
    public Object invoke() {
        m mVar = this.f318983d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f318984e;
        s65.q3 q3Var = this.f318985f;
        mVar.convertOpToReason(b1Var, q3Var);
        di5.l lVar = this.f318986g;
        if (lVar != null) {
            lVar.invoke(this.f318987h);
        }
        this.f318988i.getDispatcher().g(q3Var);
        return oh5.f0.f319900a;
    }
}
