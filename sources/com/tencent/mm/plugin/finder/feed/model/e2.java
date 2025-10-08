package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.AbstractCollection;
import java.util.List;

/* loaded from: classes2.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFloatBallDetailLoader f101948d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IResponse f101949e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f101950f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(FinderFloatBallDetailLoader finderFloatBallDetailLoader, IResponse iResponse, di5.l lVar) {
        super(0);
        this.f101948d = finderFloatBallDetailLoader;
        this.f101949e = iResponse;
        this.f101950f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFloatBallDetailLoader finderFloatBallDetailLoader = this.f101948d;
        int size = finderFloatBallDetailLoader.getDataList().size();
        IResponse iResponse = this.f101949e;
        if (size > 0) {
            List incrementList = iResponse.getIncrementList();
            if (incrementList != null) {
                if (!(incrementList.size() == 1)) {
                    incrementList = null;
                }
                if (incrementList != null) {
                    finderFloatBallDetailLoader.getDataList().set(0, incrementList.get(0));
                    finderFloatBallDetailLoader.getDispatcher().c(0, 1, 1);
                }
            }
        } else {
            AbstractCollection dataList = finderFloatBallDetailLoader.getDataList();
            List incrementList2 = iResponse.getIncrementList();
            kotlin.jvm.internal.o.d(incrementList2);
            dataList.addAll(incrementList2);
            finderFloatBallDetailLoader.getDispatcher().a();
        }
        di5.l lVar = this.f101950f;
        if (lVar != null) {
            lVar.invoke(iResponse);
        }
        return oh5.f0.f319900a;
    }
}
