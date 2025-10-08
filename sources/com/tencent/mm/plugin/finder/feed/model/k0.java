package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.li2;
import wq4.q04;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m0 f102233d;

    /* renamed from: e */
    public final /* synthetic */ h42.a f102234e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(m0 m0Var, h42.a aVar) {
        super(1);
        this.f102233d = m0Var;
        this.f102234e = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        li2 li2Var;
        li2 li2Var2;
        sf2.j5 j5Var = (sf2.j5) obj;
        BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
        if (baseFinderFeed != null) {
            g42.f fVar = (g42.f) this.f102234e;
            m0 m0Var = this.f102233d;
            int i16 = m0Var.f102294o;
            zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
            boolean z16 = (object_extend == null || (li2Var2 = (li2) object_extend.getCustom(3)) == null) ? false : li2Var2.getBoolean(2);
            zd2 object_extend2 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
            int integer = (object_extend2 == null || (li2Var = (li2) object_extend2.getCustom(3)) == null) ? -1 : li2Var.getInteger(3);
            q04 q04Var = fVar.f236018f;
            com.tencent.mm.sdk.platformtools.m2.j(m0Var.f102290h, "[handlePreloadOnProgress] pos:" + i16 + " userPageIsPreload:" + z16 + ", commentWaitTime:" + integer + ", offset:" + fVar.f236020h + " duration:" + (q04Var != null ? q04Var.getInteger(3) : 0), null);
            if (z16) {
                boolean z17 = fVar.f236020h >= integer;
                CopyOnWriteArrayList copyOnWriteArrayList = m0Var.f102298s;
                if (!copyOnWriteArrayList.contains(Long.valueOf(baseFinderFeed.getItemId())) && z17) {
                    m0Var.x0(baseFinderFeed.getFeedObject().getId(), baseFinderFeed.getFeedObject().getObjectNonceId(), m0Var.f102293n, baseFinderFeed.getFeedObject().isOldVersion(), baseFinderFeed.getFeedObject().getUserName(), i16, z.f102622f);
                    copyOnWriteArrayList.add(Long.valueOf(baseFinderFeed.getItemId()));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
