package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.LinkedList;
import wq4.fw2;
import wq4.jc0;
import wq4.pw0;
import wq4.ss0;
import wq4.xe2;
import wq4.zc2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class y1 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final pj0.t f102609d = new pj0.t("FeedShareRelData");

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f102610e;

    public y1(FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader) {
        this.f102610e = finderFeedShareRelativeListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        this.f102609d.e();
    }

    public final void b(BaseFinderFeed baseFinderFeed, FinderObject finderObject) {
        baseFinderFeed.getFeedObject().getFeedObject().setPermissionFlag(finderObject.getPermissionFlag());
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend != null) {
            zd2 object_extend2 = finderObject.getObject_extend();
            object_extend.set(4, object_extend2 != null ? (zc2) object_extend2.getCustom(4) : null);
        }
        FinderObjectDesc objectDesc = baseFinderFeed.getFeedObject().getFeedObject().getObjectDesc();
        if (objectDesc != null) {
            FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
            objectDesc.setEvent(objectDesc2 != null ? objectDesc2.getEvent() : null);
        }
        baseFinderFeed.getFeedObject().getFeedObject().setPosTriggerConfig(finderObject.getPosTriggerConfig());
        zd2 object_extend3 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend3 != null) {
            zd2 object_extend4 = finderObject.getObject_extend();
            object_extend3.set(0, object_extend4 != null ? (ss0) object_extend4.getCustom(0) : null);
        }
        zd2 object_extend5 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend5 != null) {
            zd2 object_extend6 = finderObject.getObject_extend();
            object_extend5.set(22, object_extend6 != null ? object_extend6.getString(22) : null);
        }
        FinderItem feedObject = baseFinderFeed.getFeedObject();
        com.tencent.mm.protobuf.e eVarFromJson = new pw0().fromJson(finderObject.getPosTriggerConfig());
        kotlin.jvm.internal.o.e(eVarFromJson, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderEnhanceTypeList");
        feedObject.setEnhanceTriggerConfig((pw0) eVarFromJson);
        zd2 object_extend7 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend7 != null) {
            zd2 object_extend8 = finderObject.getObject_extend();
            object_extend7.set(43, object_extend8 != null ? (fw2) object_extend8.getCustom(43) : null);
        }
        FinderItem feedObject2 = baseFinderFeed.getFeedObject();
        LinkedList<FinderCommentInfo> likeList = finderObject.getLikeList();
        kotlin.jvm.internal.o.f(likeList, "getLikeList(...)");
        feedObject2.setLikeList(likeList);
        zd2 object_extend9 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend9 != null) {
            zd2 object_extend10 = finderObject.getObject_extend();
            object_extend9.set(51, object_extend10 != null ? (xe2) object_extend10.getCustom(51) : null);
        }
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("isNativeDrama ");
        zd2 object_extend11 = finderObject.getObject_extend();
        sb6.append((object_extend11 != null ? (xe2) object_extend11.getCustom(51) : null) != null);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f102610e;
        finderFeedShareRelativeListLoader.getDispatcher().c(0, 1, new oh5.l(34, null));
        finderFeedShareRelativeListLoader.getDispatcher().c(0, 1, new oh5.l(13, null));
        finderFeedShareRelativeListLoader.getDispatcher().c(0, 1, new oh5.l(36, null));
        finderFeedShareRelativeListLoader.getDispatcher().c(0, 1, new oh5.l(37, null));
        finderFeedShareRelativeListLoader.getDispatcher().c(0, 1, new oh5.l(51, null));
        if (j42.i0.i(finderObject) != 9 && !baseFinderFeed.getFeedObject().isLiveFeed()) {
            finderFeedShareRelativeListLoader.getDispatcher().c(0, 1, new oh5.l(45, null));
        }
        zd2 object_extend12 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        jc0 jc0Var = object_extend12 != null ? (jc0) object_extend12.getCustom(28) : null;
        zd2 object_extend13 = finderObject.getObject_extend();
        if (kotlin.jvm.internal.o.b(jc0Var, object_extend13 != null ? (jc0) object_extend13.getCustom(28) : null) && baseFinderFeed.getFeedObject().getFeedObject().getRecommendReasonType() == finderObject.getRecommendReasonType()) {
            return;
        }
        zd2 object_extend14 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend14 != null) {
            zd2 object_extend15 = finderObject.getObject_extend();
            object_extend14.set(28, object_extend15 != null ? (jc0) object_extend15.getCustom(28) : null);
        }
        baseFinderFeed.getFeedObject().getFeedObject().setRecommendReasonType(finderObject.getRecommendReasonType());
        finderFeedShareRelativeListLoader.getDispatcher().c(0, 1, new oh5.l(46, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse callInit() {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.y1.callInit():com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        super.dead();
        this.f102609d.f();
        bj2.g gVar = this.f102610e.B;
        if (gVar != null) {
            gVar.f16495d.clear();
            kotlinx.coroutines.q2 q2Var = gVar.f16497f;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            gVar.f16497f = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x026d A[LOOP:5: B:103:0x0248->B:114:0x026d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0274 A[EDGE_INSN: B:246:0x0274->B:116:0x0274 BREAK  A[LOOP:5: B:103:0x0248->B:114:0x026d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01de A[LOOP:3: B:79:0x01d8->B:81:0x01de, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x022e  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r28, int r29, java.lang.String r30, com.tencent.mm.modelbase.i r31, com.tencent.mm.protobuf.f r32) {
        /*
            Method dump skipped, instructions count: 1209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.y1.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.i, com.tencent.mm.protobuf.f):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f102609d.b(new pj0.r(new x1(obj, this, this.f102610e, callback, System.currentTimeMillis()), null, 2, null));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f102610e;
        if (finderFeedShareRelativeListLoader.f101573n) {
            return null;
        }
        return new g32.n0(finderFeedShareRelativeListLoader.f101566d, finderFeedShareRelativeListLoader.f101568f, finderFeedShareRelativeListLoader.f101569g, finderFeedShareRelativeListLoader.getLastBuffer(), null, finderFeedShareRelativeListLoader.f101571i, finderFeedShareRelativeListLoader.L, finderFeedShareRelativeListLoader.M, finderFeedShareRelativeListLoader.f101572m, null, finderFeedShareRelativeListLoader.getContextObj(), 0.0f, 0.0f, finderFeedShareRelativeListLoader.f101574o, 0, 2, null, null, null, 0, null, null, null, null, finderFeedShareRelativeListLoader.f101582w, finderFeedShareRelativeListLoader.f101583x, finderFeedShareRelativeListLoader.f101584y, 16734720, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f102610e;
        if (finderFeedShareRelativeListLoader.f101573n) {
            return null;
        }
        return new g32.n0(finderFeedShareRelativeListLoader.f101566d, finderFeedShareRelativeListLoader.f101568f, finderFeedShareRelativeListLoader.f101569g, finderFeedShareRelativeListLoader.getLastBuffer(), null, finderFeedShareRelativeListLoader.f101571i, finderFeedShareRelativeListLoader.L, finderFeedShareRelativeListLoader.M, finderFeedShareRelativeListLoader.f101572m, null, finderFeedShareRelativeListLoader.getContextObj(), 0.0f, 0.0f, finderFeedShareRelativeListLoader.f101574o, 0, 0, finderFeedShareRelativeListLoader.f101577r, finderFeedShareRelativeListLoader.f101578s, null, 0, finderFeedShareRelativeListLoader.f101579t, finderFeedShareRelativeListLoader.f101580u, finderFeedShareRelativeListLoader.f101581v, null, finderFeedShareRelativeListLoader.f101582w, finderFeedShareRelativeListLoader.f101583x, finderFeedShareRelativeListLoader.f101584y, 9198080, null);
    }
}
