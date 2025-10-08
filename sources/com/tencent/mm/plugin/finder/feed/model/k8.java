package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.ke2;
import wq4.qo2;
import wq4.rq0;
import wq4.vk2;
import wq4.xo2;
import wq4.yo2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class k8 implements g32.k3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o8 f102248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f102249e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102250f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pj0.r f102251g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineFeedLoader f102252h;

    public k8(o8 o8Var, Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, pj0.r rVar, FinderTimelineFeedLoader finderTimelineFeedLoader) {
        this.f102248d = o8Var;
        this.f102249e = obj;
        this.f102250f = n0Var;
        this.f102251g = rVar;
        this.f102252h = finderTimelineFeedLoader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [wq4.xo2] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [wq4.yo2] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [wq4.qo2] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [wq4.vk2] */
    /* JADX WARN: Type inference failed for: r3v26, types: [wq4.vk2] */
    /* JADX WARN: Type inference failed for: r3v28, types: [wq4.qo2] */
    /* JADX WARN: Type inference failed for: r3v30, types: [wq4.yo2] */
    /* JADX WARN: Type inference failed for: r3v33, types: [wq4.xo2] */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.tencent.mm.plugin.finder.model.BaseFinderFeed] */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.tencent.mm.plugin.finder.model.BaseFinderFeed] */
    @Override // g32.k3
    public void a(e info, int i16) {
        List incrementList;
        sf2.j5 j5Var;
        rq0 rq0Var;
        kotlin.jvm.internal.o.g(info, "info");
        String tag = this.f102248d.getTAG();
        Object obj = this.f102249e;
        p8 p8Var = (p8) obj;
        p8Var.getClass();
        ArrayList arrayList = null;
        arrayList = null;
        com.tencent.mm.sdk.platformtools.m2.j(tag, "[call] onFetchDone... pullType=" + i16 + ", isPreloadMore=false", null);
        boolean z16 = info.f101930h != 0;
        q8 q8Var = new q8(info.f101923a, info.f101924b, info.f101925c, null, 8, null);
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.V9).getValue()).p()).intValue();
        LinkedList linkedList = info.f101927e;
        int i17 = 4;
        if (iIntValue != 0) {
            int i18 = 0;
            for (Object obj2 : linkedList) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                sf2.j5 j5Var2 = (sf2.j5) obj2;
                if ((j5Var2 instanceof BaseFinderFeed) && i18 % 2 == 0) {
                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var2;
                    zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
                    if (object_extend != null) {
                        zd2 object_extend2 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
                        object_extend.set(2, Integer.valueOf((object_extend2 != null ? object_extend2.getInteger(2) : 0) | i17));
                    }
                    zd2 object_extend3 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
                    if (object_extend3 != null) {
                        object_extend3.set(23, new ke2());
                    }
                    zd2 object_extend4 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
                    ke2 ke2Var = object_extend4 != null ? (ke2) object_extend4.getCustom(23) : null;
                    if (ke2Var != null) {
                        ke2Var.set(1, 0);
                    }
                    a20 a20Var2 = a20.f118939a;
                    if (((Number) ((o32.g) ((oh5.n) a20.V9).getValue()).p()).intValue() == 2) {
                        zd2 object_extend5 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
                        ke2 ke2Var2 = object_extend5 != null ? (ke2) object_extend5.getCustom(23) : null;
                        if (ke2Var2 != null) {
                            ke2Var2.set(0, 1);
                        }
                    }
                }
                i18 = i19;
                arrayList = null;
                i17 = 4;
            }
        }
        q8Var.setIncrementList(linkedList);
        q8Var.setPullType(i16);
        q8Var.setHasMore(z16);
        q8Var.setNeedClear(info.f101931i);
        q8Var.f102422a = info.f101935m;
        q8Var.f102423b = arrayList;
        g32.s2 s2Var = info.f101938p;
        p8Var.f102399c = (s2Var == null || (rq0Var = (rq0) s2Var.d().getCustom(4)) == null) ? 0L : rq0Var.getLong(5);
        g32.s2 s2Var2 = info.f101938p;
        p8Var.f102400d = s2Var2 != null ? (xo2) s2Var2.d().getCustom(30) : arrayList;
        q8Var.setRequest(obj);
        g32.s2 s2Var3 = info.f101938p;
        q8Var.f102424c = s2Var3 != null ? (yo2) s2Var3.getCustom(24) : arrayList;
        g32.s2 s2Var4 = info.f101938p;
        q8Var.f102425d = s2Var4 != null ? (qo2) s2Var4.getCustom(26) : arrayList;
        g32.s2 s2Var5 = info.f101938p;
        q8Var.f102426e = s2Var5 != null ? (vk2) s2Var5.getCustom(27) : arrayList;
        q8Var.setLastBuffer(info.f101936n);
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102252h;
        if ((i16 == 0 || i16 == 1) && (incrementList = q8Var.getIncrementList()) != null && (j5Var = (sf2.j5) ph5.n0.X(incrementList)) != null) {
            boolean z17 = j5Var instanceof BaseFinderFeed;
            ?? r76 = arrayList;
            ?? r77 = arrayList;
            if (z17) {
                if (i16 == 0) {
                    if (z17) {
                        r77 = (BaseFinderFeed) j5Var;
                    }
                    if (r77 != 0) {
                        r77.s1(3);
                    }
                } else if (i16 == 1) {
                    if (z17) {
                        r76 = (BaseFinderFeed) j5Var;
                    }
                    if (r76 != 0) {
                        r76.s1(4);
                    }
                }
                di5.p pVar = finderTimelineFeedLoader.f101780g;
                if (pVar != null) {
                    pVar.invoke("onFetchDone", j5Var);
                }
            }
        }
        List incrementList2 = q8Var.getIncrementList();
        if (incrementList2 != null) {
            al2 contextObj = finderTimelineFeedLoader.getContextObj();
            finderTimelineFeedLoader.f(contextObj != null ? contextObj.getInteger(5) : 0, incrementList2);
        }
        this.f102250f.onFetchDone(q8Var);
        this.f102251g.b(pj0.u.f327774f);
    }
}
