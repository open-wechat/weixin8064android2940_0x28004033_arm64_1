package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.nd0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class pl extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f104635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f104636e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUI f104637f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl(boolean z16, long j16, FinderTopicTimelineUI finderTopicTimelineUI) {
        super(1);
        this.f104635d = z16;
        this.f104636e = j16;
        this.f104637f = finderTopicTimelineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        List incrementList;
        sf2.j5 j5Var;
        ss0 ss0Var;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (this.f104635d && it.getPullType() == 0) {
            long j16 = this.f104636e;
            if (j16 != 0 && (incrementList = it.getIncrementList()) != null && (j5Var = (sf2.j5) ph5.n0.X(incrementList)) != null && (j5Var instanceof BaseFinderFeed)) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                if (baseFinderFeed.getFeedObject().getId() == j16) {
                    zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
                    Integer numValueOf = (object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) ? null : Integer.valueOf(ss0Var.getInteger(6));
                    dl2.d0 d0Var = dl2.d0.f214826a;
                    FinderTopicTimelineUI finderTopicTimelineUI = this.f104637f;
                    nd0 nd0VarB = d0Var.b(finderTopicTimelineUI.F);
                    if (numValueOf != null && numValueOf.intValue() != 0 && nd0VarB != null) {
                        ah0.v.V(new ol(nd0VarB, finderTopicTimelineUI, numValueOf));
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
