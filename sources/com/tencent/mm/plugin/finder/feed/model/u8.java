package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class u8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v8 f102521d;

    /* renamed from: e */
    public final /* synthetic */ IResponse f102522e;

    /* renamed from: f */
    public final /* synthetic */ boolean f102523f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102524g;

    /* renamed from: h */
    public final /* synthetic */ s65.q3 f102525h;

    /* renamed from: i */
    public final /* synthetic */ FinderTimelineFeedLoader f102526i;

    /* renamed from: m */
    public final /* synthetic */ di5.l f102527m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(v8 v8Var, IResponse iResponse, boolean z16, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderTimelineFeedLoader finderTimelineFeedLoader, di5.l lVar) {
        super(0);
        this.f102521d = v8Var;
        this.f102522e = iResponse;
        this.f102523f = z16;
        this.f102524g = b1Var;
        this.f102525h = q3Var;
        this.f102526i = finderTimelineFeedLoader;
        this.f102527m = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        v8 v8Var = this.f102521d;
        v8Var.getClass();
        IResponse iResponse = this.f102522e;
        List incrementList = iResponse.getIncrementList();
        if (incrementList != null && (!incrementList.isEmpty())) {
            boolean z16 = false;
            sf2.j5 j5Var = (sf2.j5) incrementList.get(0);
            if (this.f102523f) {
                FinderTimelineFeedLoader finderTimelineFeedLoader = v8Var.f102536b;
                h32.c0 c0Var = finderTimelineFeedLoader.f101779f;
                if (c0Var != null && j5Var.getItemId() == c0Var.f258711d) {
                    z16 = true;
                }
                if (!z16) {
                    if (!finderTimelineFeedLoader.getDataList().isEmpty()) {
                        finderTimelineFeedLoader.getDataList().clear();
                        finderTimelineFeedLoader.getDispatcher().a();
                    }
                    h32.c0 c0Var2 = finderTimelineFeedLoader.f101779f;
                    long j16 = c0Var2 != null ? c0Var2.f258711d : 0L;
                    com.tencent.mm.sdk.platformtools.m2.j(finderTimelineFeedLoader.getF116508d(), "finder stream no return share feed feedId=" + j16, null);
                    ah0.z.a(np2.b.f313277b, "ShareFeedNoReturnError", false, null, null, false, false, new r8(j16), 60, null);
                }
            }
        }
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102524g;
        s65.q3 q3Var = this.f102525h;
        v8Var.convertOpToReason(b1Var, q3Var);
        this.f102526i.getDispatcher().g(q3Var);
        di5.l lVar = this.f102527m;
        if (lVar != null) {
            lVar.invoke(iResponse);
        }
        return oh5.f0.f319900a;
    }
}
