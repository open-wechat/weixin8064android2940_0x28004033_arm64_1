package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class ht extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ lt f101083d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht(lt ltVar) {
        super(0);
        this.f101083d = ltVar;
    }

    @Override // di5.a
    public Object invoke() {
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_COMMENT_INT_SYNC, 0);
        int iR2 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_LIKE_INT_SYNC, 0);
        int iR3 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_LIEK_LIKE_INT_SYNC, 0);
        int iR4 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_RECOMMEND_LIKE_INT_SYNC, 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineLbsPresenter", "refreshMsgNotify commentCnt " + iR + ", likeCnt " + iR2 + " objectLikeLikeCnt " + iR3 + " objectRecommendLikeCnt " + iR4, null);
        lt ltVar = this.f101083d;
        sf2.r rVar = ltVar.f101461q;
        rVar.f355549d = iR + iR2 + iR3 + iR4;
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_AVATAR_STRING_SYNC, "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        rVar.f355553h = (String) objM;
        ah0.v.V(new gt(ltVar));
        return oh5.f0.f319900a;
    }
}
